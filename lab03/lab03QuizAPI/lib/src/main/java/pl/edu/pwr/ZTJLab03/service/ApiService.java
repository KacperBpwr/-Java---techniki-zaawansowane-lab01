package pl.edu.pwr.ZTJLab03.service;

import java.util.List;
import java.util.Locale;

public interface ApiService {
    void generateQuestions();
    Question getNextQuestion();
    void setLocale(Locale loc);
}
