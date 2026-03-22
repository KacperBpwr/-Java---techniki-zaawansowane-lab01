package pl.edu.pwr.ZTJLab02.model.records;

import java.time.LocalDate;

public record Person(String firstName, String secondName, String surname, String maidenName, LocalDate birthDate) {
}
