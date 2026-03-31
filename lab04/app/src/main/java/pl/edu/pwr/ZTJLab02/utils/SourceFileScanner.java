package pl.edu.pwr.ZTJLab02.utils;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;


public class SourceFileScanner {

    static public ObservableList<Path> scan(Path dir) throws IOException {

        return FXCollections.observableArrayList(
                Files.walk(dir)
                        .filter(path -> Files.isRegularFile(path))
                        .filter(path -> path.toString().endsWith(".class"))
                        .toList()
        );
    }


}
