package pl.edu.pwr.ZTJLab03.service;

import pl.edu.pwr.ZTJLab03.connection.TranstatClient;
import pl.edu.pwr.ZTJLab03.connection.transtat.*;

import java.io.IOException;
import java.util.*;

public class TranstatApiService implements ApiService {

    private Locale locale;
    private final TranstatClient client = new TranstatClient();
    private List<Question> questions;
    private int currentIndex = 0;

    @Override
    public void generateQuestions() {
        currentIndex = 0;
        try {
            List<ShipLeavingDTO> response = client.fetchShips();

            questions = response.stream()
                    .map(this::createNewShipLeavingQuestion)
                    .filter(Objects::nonNull)
                    .toList();

            System.out.println(questions);

            List<Question> copy = new ArrayList<>(questions);
            Collections.shuffle(copy);
            questions = copy;

        } catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Question getNextQuestion() {
        if (currentIndex >= questions.size()) return null;
        return questions.get(currentIndex++);
    }

    private Question createNewShipLeavingQuestion(ShipLeavingDTO dto) {

        int value = dto.value;
        String shipType = locale.getLanguage().equals("pl")
                ? dto.dataXPl : dto.dataX;

        Pluralizer pluralizer = PluralizerFactory.get(locale);

        return new Question(
                "question.transtat.leavingShip",
                String.valueOf(value),
                "answer.transtat.correct",
                "answer.transtat.wrong",
                new Object[]{dto.mapParam, shipType, dto.year},  // pytanie
                new Object[]{dto.mapParam, value, pluralizer.pluralize("statek",value)} // odpowiedź
        );
    }

    @Override
    public void setLocale(Locale loc) {
        this.locale = loc;
    }
}
