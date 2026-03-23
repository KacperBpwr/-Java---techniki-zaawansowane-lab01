package pl.edu.pwr.ZTJLab02.model.records;

import java.nio.file.Path;
import java.util.List;

public record FileData(List<Person> records, Stats stats, Path path) {
}
