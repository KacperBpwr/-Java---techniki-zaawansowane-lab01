package pl.edu.pwr.ZTJLab02;

import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import javafx.util.Pair;
//import org.objectweb.asm.ClassReader;
import pl.edu.pwr.ZTJLab02.utils.PluginManager;

import java.io.IOException;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.Set;


public class MainViewController {
    @FXML
    public MenuItem menuItemPluginChoose;
    public ListView<Path> listView;
    public TextField inputField;
    public Label statusLabel;
    public TextField resultField;
    public TextField getInfoTextField;

    private final PluginManager pluginManager = new PluginManager();
    String task = "taskID: ";
    int taskID = 0;
    private final Set<String> loadedPlugins = new HashSet<>();

    public void updateListView(ObservableList<Path> source) {
        listView.setItems(source);
    }

    @FXML
    public void initialize() {
        listView.getSelectionModel().setSelectionMode(SelectionMode.SINGLE);
        listView.setCellFactory(listView -> new ListCell<>() {
            @Override
            protected void updateItem(Path item, boolean empty) {
                super.updateItem(item, empty);

                if (empty || item == null) {
                    setText(null);
                    setStyle("");
                    return;
                }

                setText(item.getFileName().toString());

                try {
                    // wyciągasz className tak jak w load
                    Pair<Path, String> data = dirAndClassNameGetter(item);
                    String className = data.getValue();

                    if (loadedPlugins.contains(className)) {
                        setStyle("-fx-background-color: lightgreen;");
                    } else {
                        setStyle("");
                    }

                } catch (Exception e) {
                    setStyle("");
                }
            }
        });
    }

    @FXML
    public void openPluginWindow() throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/plugin-view.fxml"));
        Scene scene = new Scene(loader.load());

        PluginViewController controller = loader.getController();
        controller.setMainController(this);

        Stage stage = new Stage();
        stage.setTitle("Plugins");
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    public void loadClass(ActionEvent actionEvent) {
        Path selected = listView.getSelectionModel().getSelectedItem();

        if (selected != null) {
            try {
                Pair<Path, String> data = dirAndClassNameGetter(selected);
                pluginManager.load(data.getKey(), data.getValue());
                loadedPlugins.add(data.getValue());
                listView.refresh();
                System.out.println("Loaded: " + data.getValue());
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    }

    @FXML
    public void Unload(ActionEvent actionEvent) {
        Path selected = listView.getSelectionModel().getSelectedItem();

        if (selected != null) {
            try {
                Pair<Path, String> data = dirAndClassNameGetter(selected);
                pluginManager.unload(data.getValue());
                getInfoTextField.setText("");
                resultField.setText("");
                loadedPlugins.remove(data.getValue());
                listView.refresh();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    @FXML
    public void getInfoAboutClass(ActionEvent actionEvent) {
        Path selected = listView.getSelectionModel().getSelectedItem();
        if (selected != null) {
            try {
                Pair<Path, String> data = dirAndClassNameGetter(selected);
                getInfoTextField.setText(pluginManager.getInfo(data.getValue()));
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    @FXML
    public void runButton(ActionEvent actionEvent) {
        Path selected = listView.getSelectionModel().getSelectedItem();

        if (selected != null) {
            try {
                Pair<Path, String> data = dirAndClassNameGetter(selected);
                taskID++;

                StatusListener statusListener =
                        new StatusListenerApp(this, data.getValue(), pluginManager);
                task = inputField.getText();

                pluginManager.submitTask(data.getValue(), task, taskID, statusListener);

            } catch (RuntimeException | IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    private Pair<Path, String> dirAndClassNameGetter(Path selected) throws IOException {
        String fullPath = selected.toString();

        int index = fullPath.indexOf("pl\\"); // pakiet
        if (index == -1) {
            throw new RuntimeException("Nie znaleziono pakietu");
        }

        String className = fullPath.substring(index)
                .replace("\\", ".")
                .replace(".class", "");

        Path baseDir = Path.of(fullPath.substring(0, index));

        return new Pair<>(baseDir, className);



        // ASM NIE DZIAŁA :((((((((, ale co ciekawe nie działa dopiero po którymś uruchomieniu i zmodyfikowaniu pluginu
        // :Unsupported class file major version 69
        // pewnie jakaś dependencja zmieniła wersje bytecode?
        //        String className;
//
//        System.out.println("PATH: " + selected);
//        System.out.println("SIZE: " + Files.size(selected));
//
//        try (InputStream is = Files.newInputStream(selected)) {
//            ClassReader reader = new ClassReader(is);
//            className = reader.getClassName();
//        }
//        className = className.replaceAll("/", ".");
//
//        // full path with file .class at the end
//        Path dir = selected;
//        // path ends on classes/.class
//        dir = Path.of(dir.toString().replace(className.replace(".", "\\"), ""));
//        // path ends on classes/
//        dir = Path.of(dir.toString().replace(".class", ""));
//
//        return new Pair<>(dir, className);
    }


}
