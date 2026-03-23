package pl.edu.pwr.ZTJLab02.strategy.loader;

import pl.edu.pwr.ZTJLab02.model.records.FileData;

import java.io.IOException;
import java.nio.file.Path;

public interface FileLoader {
    FileData load(Path path) throws IOException;
}
