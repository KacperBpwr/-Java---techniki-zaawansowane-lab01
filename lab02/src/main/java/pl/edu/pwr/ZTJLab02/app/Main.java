package pl.edu.pwr.ZTJLab02.app;


import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {
    static void main() {
        launch();
    }

    @Override
    public void start(Stage primaryStage) throws Exception {
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/view/main-view.fxml")
        );

        Scene scene = new Scene(loader.load(), 600, 400);

        primaryStage.setTitle("Lab02");
        primaryStage.setScene(scene);
        primaryStage.show();
    }
}

// rozbić na moduły !
// ma być otwarte na rozszerzenie zamknięte na modyfikacje w kontekście rozszerzania algorytmów. tylko jak? czy tak może być?
// czy można zrobić full automatic DI pod względem wyboru SOurce?

