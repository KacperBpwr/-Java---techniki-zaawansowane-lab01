package pl.edu.pwr.ZTJLab03;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.util.Locale;
import java.util.ResourceBundle;


public class App extends Application {
    @Override
    public void start(Stage primaryStage) throws Exception {
        Locale locale = new Locale(Languages.pl.name());
        ResourceBundle bundle = ResourceBundle.getBundle("messages", locale);

        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/main-view.fxml"),
                bundle
        );

        Parent root = loader.load();

        UIController controller = loader.getController();
        Scene scene = new Scene(root);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Quiz App");
        primaryStage.show();
    }

    static void main() {
        launch();
    }


}
