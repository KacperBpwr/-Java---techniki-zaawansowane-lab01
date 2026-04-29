package pl.edu.pwr.ZTJLab05.ui;

import ex.api.AnalysisException;
import ex.api.AnalysisService;
import ex.api.DataSet;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.stage.FileChooser;
import javafx.util.Duration;
import pl.edu.pwr.ZTJLab05.csv.CsvReader;
import pl.edu.pwr.ZTJLab05.csv.TableViewMapper;
import pl.edu.pwr.ZTJLab05.exceptions.NoProviderFoundException;
import pl.edu.pwr.ZTJLab05.services.ProviderJarLoader;
import pl.edu.pwr.ZTJLab05.services.ProviderServiceLoader;

import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.util.Arrays;
import java.util.List;

public class UIController {
    @FXML
    public ComboBox<String> algorithmBox;
    @FXML
    public TableView<ObservableList<String>> results;
    @FXML
    public TableView<ObservableList<String>> csvPreview;
    @FXML
    public TextField paramsField;

    private final ProviderJarLoader jarLoader = new ProviderJarLoader();
    private List<AnalysisService> services;
    private DataSet dataSet;
    private Timeline resultPollingTimeline;

    @FXML
    public void initialize() {
        csvPreview.getColumns().clear();
        csvPreview.setPlaceholder(new Label("No data loaded"));
        results.getColumns().clear();
        results.setPlaceholder(new Label("No results yet"));
    }

    @FXML
    public void reloadProvider(ActionEvent actionEvent) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Select Jar");

        File file = fileChooser.showOpenDialog(null);
        if (file == null) {
            return;
        }

        try {
            services = ProviderServiceLoader.load(jarLoader.load(file.toPath()));
        } catch (MalformedURLException | NoProviderFoundException e) {
            throw new RuntimeException(e);
        }

        algorithmBox.getItems().clear();
        algorithmBox.getItems().addAll(
                services.stream()
                        .map(AnalysisService::getName)
                        .toList()
        );
        algorithmBox.getSelectionModel().selectFirst();
    }

    @FXML
    public void loadCsv(ActionEvent actionEvent) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Select .csv");

        File file = fileChooser.showOpenDialog(null);
        if (file != null) {
            csvPreview.setEditable(true);
            try {
                dataSet = CsvReader.readCsv(file);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            TableViewMapper.showDataSet(csvPreview, dataSet);
        }
    }

    @FXML
    public void analyse(ActionEvent actionEvent) throws AnalysisException {
        if (dataSet == null || services == null || services.isEmpty()) {
            return;
        }

        String selected = algorithmBox.getSelectionModel().getSelectedItem();
        if (selected == null || selected.isBlank()) {
            return;
        }

        TableViewMapper.extractDataSet(csvPreview, dataSet);

        for (AnalysisService service : services) {
            if (selected.equals(service.getName())) {
                service.setOptions(parseProviderOptions());
                service.submit(dataSet);
                startResultPolling(service);
                break;
            }
        }
    }

    private void startResultPolling(AnalysisService service) {
        if (resultPollingTimeline != null) {
            resultPollingTimeline.stop();
        }

        resultPollingTimeline = new Timeline(
                new KeyFrame(Duration.millis(300), event -> pollForResult(service))
        );
        resultPollingTimeline.setCycleCount(Timeline.INDEFINITE);
        resultPollingTimeline.play();
    }

    private void pollForResult(AnalysisService service) {
        try {
            DataSet resultDataSet = service.retrieve(false);
            if (resultDataSet == null) {
                return;
            }

            resultPollingTimeline.stop();
            TableViewMapper.showDataSet(results, resultDataSet);
            results.setEditable(false);
        } catch (AnalysisException e) {
            resultPollingTimeline.stop();
            throw new RuntimeException(e);
        }
    }

    private String[] parseProviderOptions() {
        if (paramsField == null) {
            return new String[0];
        }

        String rawParams = paramsField.getText();
        if (rawParams == null || rawParams.isBlank()) {
            return new String[0];
        }

        return Arrays.stream(rawParams.split(","))
                .map(String::trim)
                .filter(value -> !value.isEmpty())
                .toArray(String[]::new);
    }
}
