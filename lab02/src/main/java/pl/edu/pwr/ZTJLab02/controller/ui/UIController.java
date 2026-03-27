package pl.edu.pwr.ZTJLab02.controller.ui;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import pl.edu.pwr.ZTJLab02.model.service.FileScanner;
import pl.edu.pwr.ZTJLab02.controller.core.FileController;
import pl.edu.pwr.ZTJLab02.model.service.Result;
import pl.edu.pwr.ZTJLab02.strategy.fileType.FileType;
import pl.edu.pwr.ZTJLab02.strategy.loader.CsvLoader;
import pl.edu.pwr.ZTJLab02.strategy.loader.FileLoader;
import pl.edu.pwr.ZTJLab02.strategy.loader.JsonLoader;
import pl.edu.pwr.ZTJLab02.strategy.processor.CsvStatsAlgorithm;
import pl.edu.pwr.ZTJLab02.strategy.processor.DataProcessingAlgorithm;
import pl.edu.pwr.ZTJLab02.strategy.render.CsvPreviewRenderer;
import pl.edu.pwr.ZTJLab02.strategy.render.JsonPreviewRenderer;
import pl.edu.pwr.ZTJLab02.strategy.render.PreviewRenderer;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;

public class UIController {
    @FXML
    public ComboBox<String> fileTypeComboBox;
    @FXML
    public TreeView<Path> fileTree;

    @FXML
    public TextArea previewArea;

    @FXML
    public Label mostCommonNameLabel;
    @FXML
    public Label mostCommonSurnameLabel;
    @FXML
    public Label entriesLabel;
    @FXML
    public Label sourceLabel;

    private final FileController fileController = new FileController();

    private final Map<FileType, FileLoader> loaders = Map.of(
            FileType.CSV, new CsvLoader(),
            FileType.JSON, new JsonLoader()
    );

    private final Map<FileType, DataProcessingAlgorithm> processors = Map.of(
            FileType.CSV, new CsvStatsAlgorithm(),
            FileType.JSON, new CsvStatsAlgorithm()
    );

    private final Map<FileType, PreviewRenderer> renderers = Map.of(
            FileType.CSV, new CsvPreviewRenderer(),
            FileType.JSON, new JsonPreviewRenderer()
    );

    private void setStrategy(FileType type) {
        fileController.setStrategy(
                loaders.get(type),
                processors.get(type),
                renderers.get(type)
        );
    }

    private boolean isSupported(Path path) {
        String name = path.toString().toLowerCase();
        FileType type = FileType.valueOf(fileTypeComboBox.getValue());

        return switch (type) {
            case CSV -> name.endsWith(".csv");
            case JSON -> name.endsWith(".json");
        };
    }

    @FXML
    public void initialize() throws IOException {
        fileTypeComboBox.getItems().addAll("CSV", "JSON");
        fileTypeComboBox.setValue("CSV");

        setStrategy(FileType.CSV);

        FileScanner scanner = new FileScanner();
        TreeItem<Path> root = scanner.scan(Path.of("data"));
        fileTree.setRoot(root);

        fileTree.setCellFactory(tv -> new TreeCell<>() {
            @Override
            protected void updateItem(Path item, boolean empty) {
                super.updateItem(item, empty);

                if (empty || item == null) {
                    setText(null);
                } else {
                    setText(item.getFileName().toString());
                }
            }
        });

        fileTree.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null && Files.isRegularFile(newVal.getValue())) {

                Path path = newVal.getValue();

                if (isSupported(path)) {
                    loadFile(path);
                } else {
                    previewArea.setText("Unsupported file type");
                }
            }
        });

    }


    @FXML
    public void chooseFileType(ActionEvent actionEvent) {
        String selected = fileTypeComboBox.getValue();

        FileType type = FileType.valueOf(selected);

        setStrategy(type);

    }

    private void loadFile(Path path) {
        try {
            Result result = fileController.load(path);

            previewArea.setText(result.preview);
            mostCommonNameLabel.setText(result.stats.mostCommonName());
            mostCommonSurnameLabel.setText(result.stats.mostCommonSurname());
            entriesLabel.setText(String.valueOf(result.stats.entries()));
            sourceLabel.setText(result.fromCache ? " (CACHE)" : " (LOADED)");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
