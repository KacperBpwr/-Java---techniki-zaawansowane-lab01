package pl.edu.pwr.ZTJLab02.controller.ui;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TreeView;

public class UIController {
    @FXML
    public ComboBox<String> fileTypeComboBox;
    @FXML
    public TreeView fileTree;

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

    @FXML
    public void initialize(){
        fileTypeComboBox.getItems().addAll("csv");
        fileTypeComboBox.setValue("csv");
    }

    @FXML
    public void chooseFileType(ActionEvent actionEvent) {

    }
}
