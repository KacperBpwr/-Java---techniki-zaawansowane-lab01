package pl.edu.pwr.ZTJLab05;

import ex.api.AnalysisException;
import ex.api.AnalysisService;
import ex.api.DataSet;

import java.util.Arrays;

// K-MEDIAN

public class ProviderSec implements AnalysisService {
    private static final int DEFAULT_K = 2;
    private static final int DEFAULT_MAX_ITERATIONS = 100;

    private final Object lock = new Object();

    private int k = DEFAULT_K;
    private int maxIterations = DEFAULT_MAX_ITERATIONS;
    private boolean processing;
    private DataSet result;
    private AnalysisException processingError;

    @Override
    public void setOptions(String[] options) throws AnalysisException {
        synchronized (lock) {
            k = DEFAULT_K;
            maxIterations = DEFAULT_MAX_ITERATIONS;
        }

        if (options == null || options.length == 0) {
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
        return "K-MEDIANS";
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

        Thread worker = new Thread(() -> runAnalysis(input), "kmedians-provider-worker");
        worker.setDaemon(true);
        worker.start();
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

    private DataSet cluster(DataSet input) throws AnalysisException {
        double[][] values = parseNumericData(input.getData());
        int[] assignments = kMedians(values);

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

    private int[] kMedians(double[][] values) {
        int rowCount = values.length;
        int dimension = values[0].length;

        double[][] medians = new double[k][dimension];
        for (int i = 0; i < k; i++) {
            medians[i] = Arrays.copyOf(values[i], dimension);
        }

        int[] assignments = new int[rowCount];
        Arrays.fill(assignments, -1);

        boolean changed = true;
        int iteration = 0;

        while (changed && iteration < maxIterations) {
            changed = false;

            for (int row = 0; row < rowCount; row++) {
                int nearestCluster = nearestMedian(values[row], medians);
                if (assignments[row] != nearestCluster) {
                    assignments[row] = nearestCluster;
                    changed = true;
                }
            }

            double[][] nextMedians = new double[k][dimension];

            for (int cluster = 0; cluster < k; cluster++) {
                int clusterSize = countAssignedRows(assignments, cluster);
                if (clusterSize == 0) {
                    nextMedians[cluster] = Arrays.copyOf(medians[cluster], dimension);
                    continue;
                }

                for (int col = 0; col < dimension; col++) {
                    double[] clusterColumn = new double[clusterSize];
                    int index = 0;

                    for (int row = 0; row < rowCount; row++) {
                        if (assignments[row] == cluster) {
                            clusterColumn[index] = values[row][col];
                            index++;
                        }
                    }

                    Arrays.sort(clusterColumn);
                    nextMedians[cluster][col] = median(clusterColumn);
                }
            }

            medians = nextMedians;
            iteration++;
        }

        return assignments;
    }

    private int nearestMedian(double[] point, double[][] medians) {
        int nearestCluster = 0;
        double nearestDistance = manhattanDistance(point, medians[0]);

        for (int cluster = 1; cluster < medians.length; cluster++) {
            double distance = manhattanDistance(point, medians[cluster]);
            if (distance < nearestDistance) {
                nearestDistance = distance;
                nearestCluster = cluster;
            }
        }

        return nearestCluster;
    }

    private double manhattanDistance(double[] first, double[] second) {
        double sum = 0.0;
        for (int i = 0; i < first.length; i++) {
            sum += Math.abs(first[i] - second[i]);
        }
        return sum;
    }

    private int countAssignedRows(int[] assignments, int cluster) {
        int count = 0;
        for (int assignment : assignments) {
            if (assignment == cluster) {
                count++;
            }
        }
        return count;
    }

    private double median(double[] sortedValues) {
        int middle = sortedValues.length / 2;
        if (sortedValues.length % 2 == 0) {
            return (sortedValues[middle - 1] + sortedValues[middle]) / 2.0;
        }
        return sortedValues[middle];
    }

    private double[][] parseNumericData(String[][] rawData) throws AnalysisException {
        double[][] parsed = new double[rawData.length][rawData[0].length];

        for (int row = 0; row < rawData.length; row++) {
            for (int col = 0; col < rawData[row].length; col++) {
                String value = rawData[row][col];
                if (value == null || value.isBlank()) {
                    throw new AnalysisException(
                            "Missing value at row " + (row + 1) + ", column " + (col + 1)
                    );
                }

                try {
                    parsed[row][col] = Double.parseDouble(value);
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
        if (data[0] == null || data[0].length != header.length) {
            throw new AnalysisException("Header size must match row width");
        }

        for (String[] row : data) {
            if (row == null || row.length != header.length) {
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
