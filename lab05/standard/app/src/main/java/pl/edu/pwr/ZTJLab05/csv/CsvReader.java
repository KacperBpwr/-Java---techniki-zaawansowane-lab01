package pl.edu.pwr.ZTJLab05.csv;

import ex.api.DataSet;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import java.util.List;


public class CsvReader {

    public static DataSet readCsv(File file) throws IOException {
        DataSet dataSet = new DataSet();
        Path path = file.toPath();

        List<String> lines = Files.readAllLines(path);

        String[] header = lines.getFirst().split(",");
        dataSet.setHeader(header);

        String[][] data = lines.stream()
                .skip(1)
                .map(p -> p.split(","))
                .toArray(String[][]::new);

        dataSet.setData(data);
        return dataSet;
    }
}
