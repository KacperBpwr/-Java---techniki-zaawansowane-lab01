package pl.edu.pwr.archive.app;

import javafx.animation.PauseTransition;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.DirectoryChooser;
import javafx.stage.FileChooser;
import javafx.util.Duration;
import pl.edu.pwr.archive.lib.Archive;
import pl.edu.pwr.archive.lib.Hash;
import pl.edu.pwr.archive.lib.Verify;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;


public class MainController {

    @FXML
    private TextField archiveTextField;
    @FXML
    private Label archiveActiveResult;


    @FXML
    private TextField generateHashTextField;
    @FXML
    private Label generateHashActiveResult;

    @FXML
    private TextField checkCorrectnessTextField;
    @FXML
    private Label checkCorrectnessActiveResult;

    @FXML
    private TextField checkCorrectnessTextField1;

//    Second version where 1 button only is needed

//    private void chooseFile(TextField textField){
//        JFileChooser chooser = new JFileChooser();
//        chooser.setFileSelectionMode(JFileChooser.FILES_AND_DIRECTORIES);
//
//        int result = chooser.showOpenDialog(null);
//
//        if (result == JFileChooser.APPROVE_OPTION) {
//            File file = chooser.getSelectedFile();
//        }
//    }

    private void chooseFile(TextField textField) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Select file");

        File file = fileChooser.showOpenDialog(null);

        if (file != null) {
            textField.setText(file.getAbsolutePath());
        }
    }


    private void chooseDir(TextField textField){
        DirectoryChooser directoryChooser = new DirectoryChooser();
        directoryChooser.setTitle("Select directory");

        File dir = directoryChooser.showDialog(null);
        if (dir != null){
            textField.setText(dir.getAbsolutePath());
        }
    }


    @FXML
    private void selectArchiveFile(){
        chooseFile(archiveTextField);
    }

    @FXML
    private void selectDir(){
        chooseDir(archiveTextField);
    }

    @FXML
    private void selectHashFile(){
        chooseFile(generateHashTextField);
    }

    @FXML
    private void selectCheckFile(){
        chooseFile(checkCorrectnessTextField);
    }

    @FXML
    private void selectCheckFileSec(){
        chooseFile(checkCorrectnessTextField1);
    }


    @FXML
    private void archiveFile(){
        Path path = Paths.get(archiveTextField.getText());
        try{
            Archive.archive(path);
            archiveActiveResult.setText("Successfully archived");
            PauseTransition pause = new PauseTransition(Duration.seconds(5));
            pause.setOnFinished(e -> archiveActiveResult.setText(""));
            pause.play();

        }catch (IOException e){
            archiveActiveResult.setText("Error during archiving");
            e.printStackTrace();
        }
    }

    @FXML
    private void hashFile(){
        Path path = Paths.get(generateHashTextField.getText());

        try {
            Hash.hash(path);
            generateHashActiveResult.setText("Success");
            PauseTransition pauseTransition = new PauseTransition(Duration.seconds(5));
            pauseTransition.setOnFinished(event -> archiveActiveResult.setText(""));
            pauseTransition.play();
        }catch (IOException e){
            generateHashActiveResult.setText("Error while hashing");
        }
    }

    @FXML
    private void checkFile(){
        Path path = Paths.get(checkCorrectnessTextField1.getText());
        Path path1 = Paths.get(checkCorrectnessTextField.getText());
        try {
            if (Verify.verify(path,path1)){
                checkCorrectnessActiveResult.setText("Success");
            }else checkCorrectnessActiveResult.setText("Failed");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        PauseTransition pauseTransition = new PauseTransition(Duration.seconds(5));
        pauseTransition.setOnFinished(event -> checkCorrectnessActiveResult.setText(""));
        pauseTransition.play();
    }
}
