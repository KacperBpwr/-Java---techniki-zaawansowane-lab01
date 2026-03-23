package pl.edu.pwr.ZTJLab02.strategy.loader;

import pl.edu.pwr.ZTJLab02.model.records.FileData;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import com.fasterxml.jackson.databind.ObjectMapper;
import pl.edu.pwr.ZTJLab02.model.records.Person;
import pl.edu.pwr.ZTJLab02.model.records.Stats;
import pl.edu.pwr.ZTJLab02.strategy.processor.CsvStatsAlgorithm;

public class JsonLoader implements FileLoader {
    private final ObjectMapper mapper = new ObjectMapper();
    List<Person> listPerson = new ArrayList<>();


    @Override
    public FileData load(Path path) throws IOException {
            listPerson = Arrays.asList(mapper.readValue(path.toFile(), Person[].class)
        );

        CsvStatsAlgorithm statsAlgorithm = new CsvStatsAlgorithm();
        FileData dataTMP = new FileData(listPerson, null, path);
        Stats stats = statsAlgorithm.process(dataTMP);

        return new FileData(listPerson , stats, path);
    }
}
