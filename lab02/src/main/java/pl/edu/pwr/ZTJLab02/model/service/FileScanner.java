package pl.edu.pwr.ZTJLab02.model.service;

import javafx.scene.control.TreeItem;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Stream;

public class FileScanner {

    public TreeItem<Path> scan(Path root){
        TreeItem<Path> rootItem = new TreeItem<>(root);

        try (Stream<Path> paths = Files.list(root)) {
            paths.forEach(path -> {
                if (Files.isDirectory(path)) {
                    rootItem.getChildren().add(scan(path)); // rekurencja
                } else {
                    rootItem.getChildren().add(new TreeItem<>(path));
                }
            });
        } catch (IOException e) {
            e.printStackTrace();
        }


        return rootItem;
    }
}
