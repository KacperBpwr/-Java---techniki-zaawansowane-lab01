package pl.edu.pwr.ZTJLab03;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import pl.edu.pwr.ZTJLab03.service.ApiService;
import pl.edu.pwr.ZTJLab03.service.Question;
import pl.edu.pwr.ZTJLab03.service.StarWarsApiService;
import pl.edu.pwr.ZTJLab03.service.TranstatApiService;

import java.text.MessageFormat;
import java.util.List;
import java.util.Locale;
import java.util.ResourceBundle;

public class UIController {
    @FXML
    private Label questionLabel;
    @FXML
    private TextField answerTextField;
    @FXML
    private Button okButton;
    @FXML
    private Label answer;
    @FXML
    private ToggleGroup apiGroup = new ToggleGroup();
    @FXML
    private RadioMenuItem starWars;
    @FXML
    public RadioMenuItem transTat;

    private ApiService apiService;
    private Question currentQuestion;
    private Locale currentLocale = Locale.getDefault();

    @FXML
    public void initialize() {
        apiGroup.selectedToggleProperty().addListener((obs, oldToggle, newToggle) -> {

            if (newToggle == null) {
                clearQuiz();
                return;
            }

            RadioMenuItem selected = (RadioMenuItem) newToggle;

            if (selected == starWars) {
                apiService = new StarWarsApiService();
            } else if (selected == transTat) {
                apiService = new TranstatApiService();
            }

            if (apiService != null){
                apiService.setLocale(currentLocale);
                apiService.generateQuestions();
                showNextQuestion();
            }
        });


    }

    @FXML
    public void checkAnswer(ActionEvent actionEvent) {
        if (currentQuestion == null) return;

        String userAnswer = answerTextField.getText();

        boolean correct = currentQuestion.isCorrect(userAnswer);

        ResourceBundle bundle = ResourceBundle.getBundle("messages", currentLocale);

        answer.setText(
                currentQuestion.renderAnswer(correct, bundle)
        );
    }

    @FXML
    public void nextQuestion(ActionEvent actionEvent) {
        showNextQuestion();
    }

    @FXML
    public void setPolish(ActionEvent actionEvent) {
        changeLanguage(new Locale(Languages.pl.name()));
        if (apiService!=null) {
            apiService.setLocale(new Locale(Languages.pl.name()));

        }

    }

    @FXML
    public void setEnglish(ActionEvent actionEvent) {
        changeLanguage(Locale.ENGLISH);
        if (apiService!=null) {
            apiService.setLocale(Locale.ENGLISH);

        }
    }

    private void changeLanguage(Locale locale) {
        try {
            ResourceBundle bundle = ResourceBundle.getBundle("messages", locale);
            currentLocale = locale;

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/main-view.fxml"),
                    bundle
            );

            Parent root = loader.load();

            UIController controller = loader.getController();

            controller.currentLocale = locale;

            if (this.apiService != null) {
                this.apiService.setLocale(locale);
                this.apiService.generateQuestions();

                controller.apiService = this.apiService;
                controller.showNextQuestion();
            }

            Stage stage = (Stage) questionLabel.getScene().getWindow();
            stage.setScene(new Scene(root));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void showNextQuestion() {
        if (apiService == null) {
            clearQuiz();
            return;
        }

        currentQuestion = apiService.getNextQuestion();

        if (currentQuestion == null) {
            questionLabel.setText("Koniec quizu");
            return;
        }

        ResourceBundle bundle = ResourceBundle.getBundle("messages", currentLocale);

        questionLabel.setText(currentQuestion.render(bundle));
        answerTextField.clear();
        answer.setText("");
    }

    private void clearQuiz() {
        currentQuestion = null;
        questionLabel.setText("Wybierz API");
        answerTextField.clear();
        answer.setText("");
    }

}
