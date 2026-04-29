package pl.edu.pwr.ZTJLab05;

import com.google.auto.service.AutoService;
import ex.api.AnalysisException;
import ex.api.AnalysisService;
import ex.api.DataSet;

import java.util.Arrays;


// K-MEANS

@AutoService(AnalysisService.class)
public class Provider implements AnalysisService {
    private static final int DEFAULT_K = 2;
    private static final int DEFAULT_MAX_ITERATIONS = 100;

    private final Object lock = new Object();

    private int k = DEFAULT_K;
    private int maxIterations = DEFAULT_MAX_ITERATIONS;
    private volatile boolean processing;
    private volatile DataSet result;
    private volatile AnalysisException processingError;

    @Override
    public void setOptions(String[] options) throws AnalysisException {
        if (options == null || options.length == 0) {
            synchronized (lock) {
                k = DEFAULT_K;
                maxIterations = DEFAULT_MAX_ITERATIONS;
            }
            return;
        }

        int parsedK = parsePositiveInt(options[0], "k");
        int parsedMaxIterations = options.length > 1
                ? parsePositiveInt(options[1], "maxIterations")
                : DEFAULT_MAX_ITERATIONS;

        synchronized (lock) {
            k = parsedK;
            maxIterations = parsedMaxIterations;
        }
    }

    @Override
    public String getName() {
        return "K-MEANS";
    }

    @Override
    public void submit(DataSet ds) throws AnalysisException {
        if (ds == null) {
            throw new AnalysisException("Data set cannot be null");
        }

        DataSet input = copyDataSet(ds);
        validateInput(input);

        synchronized (lock) {
            if (processing) {
                throw new AnalysisException("Analysis is already in progress");
            }
            if (input.getData().length < k) {
                throw new AnalysisException("Number of rows must be greater than or equal to k");
            }

            processing = true;
            result = null;
            processingError = null;
        }

        Thread worker = new Thread(() -> runAnalysis(input), "kmeans-provider-worker");
        worker.start();
    }

    private void runAnalysis(DataSet input) {
        try {
            DataSet calculated = cluster(input);
            synchronized (lock) {
                result = calculated;
                processing = false;
            }
        } catch (AnalysisException e) {
            synchronized (lock) {
                processingError = e;
                processing = false;
            }
        } catch (RuntimeException e) {
            synchronized (lock) {
                processingError = new AnalysisException("Unexpected processing error: " + e.getMessage());
                processing = false;
            }
        }

    }

    @Override
    public DataSet retrieve(boolean clear) throws AnalysisException {
        synchronized (lock) {
            if (processing) {
                return null;
            }
            if (processingError != null) {
                AnalysisException error = processingError;
                if (clear) {
                    processingError = null;
                }
                throw error;
            }
            if (result == null) {
                return null;
            }

            DataSet snapshot = copyDataSet(result);
            if (clear) {
                result = null;
            }
            return snapshot;
        }
    }

    private DataSet cluster(DataSet input) throws AnalysisException {
        double[][] values = parseNumericData(input.getData());
        int[] assignments = kMeans(values);

        String[] sourceHeader = input.getHeader();
        String[] resultHeader = Arrays.copyOf(sourceHeader, sourceHeader.length + 1);
        resultHeader[resultHeader.length - 1] = "cluster";

        String[][] sourceData = input.getData();
        String[][] resultData = new String[sourceData.length][resultHeader.length];

        for (int row = 0; row < sourceData.length; row++) {
            System.arraycopy(sourceData[row], 0, resultData[row], 0, sourceData[row].length);
            resultData[row][resultHeader.length - 1] = Integer.toString(assignments[row]);
        }

        DataSet output = new DataSet();
        output.setHeader(resultHeader);
        output.setData(resultData);
        return output;
    }

    private int[] kMeans(double[][] values) {
        int rowCount = values.length;
        int dimension = values[0].length;

        double[][] centroids = new double[k][dimension];
        for (int i = 0; i < k; i++) {
            centroids[i] = Arrays.copyOf(values[i], dimension);
        }

        int[] assignments = new int[rowCount];
        Arrays.fill(assignments, -1);

        boolean changed = true;
        int iteration = 0;

        while (changed && iteration < maxIterations) {
            changed = false;

            for (int row = 0; row < rowCount; row++) {
                int nearestCluster = nearestCentroid(values[row], centroids);
                if (assignments[row] != nearestCluster) {
                    assignments[row] = nearestCluster;
                    changed = true;
                }
            }

            double[][] nextCentroids = new double[k][dimension];
            int[] clusterSizes = new int[k];

            for (int row = 0; row < rowCount; row++) {
                int cluster = assignments[row];
                clusterSizes[cluster]++;
                for (int col = 0; col < dimension; col++) {
                    nextCentroids[cluster][col] += values[row][col];
                }
            }

            for (int cluster = 0; cluster < k; cluster++) {
                if (clusterSizes[cluster] == 0) {
                    nextCentroids[cluster] = Arrays.copyOf(centroids[cluster], dimension);
                    continue;
                }

                for (int col = 0; col < dimension; col++) {
                    nextCentroids[cluster][col] /= clusterSizes[cluster];
                }
            }

            centroids = nextCentroids;
            iteration++;
        }

        return assignments;
    }

    private int nearestCentroid(double[] point, double[][] centroids) {
        int nearestCluster = 0;
        double nearestDistance = squaredDistance(point, centroids[0]);

        for (int cluster = 1; cluster < centroids.length; cluster++) {
            double distance = squaredDistance(point, centroids[cluster]);
            if (distance < nearestDistance) {
                nearestDistance = distance;
                nearestCluster = cluster;
            }
        }

        return nearestCluster;
    }

    private double squaredDistance(double[] first, double[] second) {
        double sum = 0.0;
        for (int i = 0; i < first.length; i++) {
            double diff = first[i] - second[i];
            sum += diff * diff;
        }
        return sum;
    }

    private double[][] parseNumericData(String[][] rawData) throws AnalysisException {
        double[][] parsed = new double[rawData.length][rawData[0].length];

        for (int row = 0; row < rawData.length; row++) {
            for (int col = 0; col < rawData[row].length; col++) {
                try {
                    parsed[row][col] = Double.parseDouble(rawData[row][col]);
                } catch (NumberFormatException e) {
                    throw new AnalysisException(
                            "All values must be numeric. Invalid value at row " + (row + 1) + ", column " + (col + 1)
                    );
                }
            }
        }

        return parsed;
    }

    private void validateInput(DataSet ds) throws AnalysisException {
        String[] header = ds.getHeader();
        String[][] data = ds.getData();

        if (header == null || data == null) {
            throw new AnalysisException("Data set is incomplete");
        }
        if (header.length == 0) {
            throw new AnalysisException("Header cannot be empty");
        }
        if (data.length == 0) {
            throw new AnalysisException("Data set cannot be empty");
        }
        if (data[0].length != header.length) {
            throw new AnalysisException("Header size must match row width");
        }

        for (int row = 0; row < data.length; row++) {
            if (data[row] == null || data[row].length != header.length) {
                throw new AnalysisException("Every row must have the same number of columns");
            }
        }
    }

    private int parsePositiveInt(String rawValue, String optionName) throws AnalysisException {
        try {
            int parsed = Integer.parseInt(rawValue);
            if (parsed <= 0) {
                throw new AnalysisException(optionName + " must be greater than 0");
            }
            return parsed;
        } catch (NumberFormatException e) {
            throw new AnalysisException("Invalid integer value for option: " + optionName);
        }
    }

    private DataSet copyDataSet(DataSet source) {
        DataSet copy = new DataSet();
        copy.setHeader(source.getHeader());
        copy.setData(source.getData());
        return copy;
    }
}
