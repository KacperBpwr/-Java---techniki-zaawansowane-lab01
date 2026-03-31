package pl.edu.pwr.ZTJLab02;


import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {
    @Override
    public void start(Stage primaryStage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/main-view.fxml"));
        Scene scene = new Scene(loader.load());

        primaryStage.setTitle("Plugin app");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    static void main() {
        launch();
    }
}
