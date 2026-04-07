package pl.edu.pwr.ZTJLab03.service;

import pl.edu.pwr.ZTJLab03.connection.SwapiClient;
import pl.edu.pwr.ZTJLab03.connection.starWars.PeopleResponse;
import pl.edu.pwr.ZTJLab03.connection.starWars.PersonDTO;

import java.util.*;
import java.util.stream.Stream;

public class StarWarsApiService implements ApiService {

    private final SwapiClient client = new SwapiClient();
    private List<Question> questions;
    private int currentIndex = 0;

    @Override
    public void generateQuestions() {
        currentIndex = 0;
        try {
            PeopleResponse response = client.fetchPeople();

            questions = response.results.stream()
                    .flatMap(p -> Stream.of(
                            createHeightQuestion(p),
                            createGenderQuestion(p),
                            createBirthYearQuestion(p)
                    ))
                    .filter(Objects::nonNull)
                    .toList();

            List<Question> copy = new ArrayList<>(questions);
            Collections.shuffle(copy);
            questions = copy;

        } catch (Exception e) {
            e.printStackTrace();
            questions = List.of();
        }
    }

    @Override
    public Question getNextQuestion() {
        if (currentIndex >= questions.size()) return null;
        return questions.get(currentIndex++);
    }

    @Override
    public void setLocale(Locale loc) {

    }


    private Question createHeightQuestion(PersonDTO p) {
        if (p.height == null || p.height.equals("unknown")) return null;


        return new Question(
                "question.height",
                p.height,
                "answer.correct",
                "answer.wrong",
                new Object[]{p.name},        // do pytania
                new Object[]{p.height}         // do odpowiedzi
        );
    }

    private Question createGenderQuestion(PersonDTO p) {
        if (p.gender == null || p.gender.equals("n/a")) return null;

        return new Question(
                "question.gender",
                p.gender,
                "answer.correct",
                "answer.wrong",
                new Object[]{p.name},        // do pytania
                new Object[]{p.gender}         // do odpowiedzi
        );
    }

    private Question createBirthYearQuestion(PersonDTO p) {
        if (p.birthYear == null || p.birthYear.equals("unknown")) return null;

        return new Question(
                "question.birthYear",
                p.birthYear,
                "answer.correct",
                "answer.wrong",
                new Object[]{p.name},        // do pytania
                new Object[]{p.birthYear}         // do odpowiedzi
        );
    }

}
