package pl.edu.pwr.ZTJLab02.strategy.loader;

import pl.edu.pwr.ZTJLab02.model.records.FileData;
import pl.edu.pwr.ZTJLab02.model.records.Person;
import pl.edu.pwr.ZTJLab02.model.records.Stats;
import pl.edu.pwr.ZTJLab02.strategy.processor.CsvStatsAlgorithm;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class CsvLoader implements FileLoader {

    @Override
    public FileData load(Path path) throws IOException {
        List<Person> listPerson = new ArrayList<>();

        for (String line : Files.readAllLines(path)){
            String[] parts = line.split(",");
            listPerson.add(new Person(parts[0].trim(), parts[1], parts[2].trim(), parts[3].trim(),  parts[4].trim()));
        }

        CsvStatsAlgorithm statsAlgorithm = new CsvStatsAlgorithm();
        FileData dataTMP = new FileData(listPerson, null, path);
        Stats stats = statsAlgorithm.process(dataTMP);

        return new FileData(listPerson, stats, path);
    }
}
