package pl.edu.pwr.ZTJLab03.service;

import java.text.MessageFormat;
import java.util.ResourceBundle;

public class Question {

    private final String questionKey;
    private final String correctAnswer;

    private final Object[] questionParams;
    private final Object[] answerParams;

    private final String correctKey;
    private final String wrongKey;

    public Question(
            String questionKey,
            String correctAnswer,
            String correctKey,
            String wrongKey,
            Object[] questionParams,
            Object[] answerParams
    ) {
        this.questionKey = questionKey;
        this.correctAnswer = correctAnswer;
        this.correctKey = correctKey;
        this.wrongKey = wrongKey;
        this.questionParams = questionParams;
        this.answerParams = answerParams;
    }

    public String render(ResourceBundle bundle) {
        String pattern = bundle.getString(questionKey);
        return new MessageFormat(pattern, bundle.getLocale()).format(questionParams);
    }

    public boolean isCorrect(String userAnswer) {
        return normalize(userAnswer).equals(normalize(correctAnswer));
    }

    public String renderAnswer(boolean correct, ResourceBundle bundle) {
        String key = correct ? correctKey : wrongKey;
        String pattern = bundle.getString(key);

        return new MessageFormat(pattern, bundle.getLocale())
                .format(answerParams);
    }

    private String normalize(String s) {
        return s.trim().toLowerCase();
    }
}