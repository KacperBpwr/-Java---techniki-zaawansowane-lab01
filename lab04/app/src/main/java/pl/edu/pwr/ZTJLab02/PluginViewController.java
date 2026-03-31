package pl.edu.pwr.ZTJLab02;

import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.control.SelectionMode;
import javafx.stage.DirectoryChooser;
import javafx.stage.Stage;
import pl.edu.pwr.ZTJLab02.utils.SourceFileScanner;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

public class PluginViewController {
    @FXML
    public ListView<Path> sourceListView;

    private MainViewController mainController;

    public void setMainController(MainViewController mainController) {
        this.mainController = mainController;
    }

    @FXML
    public void initialize(){
        sourceListView.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
    }

    @FXML
    public void chooseSourceDir(ActionEvent actionEvent) throws IOException {
        DirectoryChooser directoryChooser = new DirectoryChooser();
        directoryChooser.setTitle("Select directory");

        File dir = directoryChooser.showDialog(null);

        if (dir != null){
            sourceListView.setItems(SourceFileScanner.scan(dir.toPath()));
            sourceListView.setCellFactory(listView -> new ListCell<>(){
                @Override
                protected void updateItem(Path item, boolean empty){
                    super.updateItem(item, empty);
                    if (empty || item == null) setText(null);
                    else setText(item.getFileName().toString());
                }
            });
        }
    }

    @FXML
    public void loadSelectedClasses(ActionEvent actionEvent) {
        ObservableList<Path> selected = sourceListView.getSelectionModel().getSelectedItems();
        mainController.updateListView(selected);
        Stage stage = (Stage) ((Node) actionEvent.getSource())
                .getScene()
                .getWindow();

        stage.close();
    }
}
