package pl.edu.pwr.ztjlab06.lab06.service;

import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class ClockService {

    private LocalDate currentDate = LocalDate.now();

    public LocalDate getCurrentDate() {
        return currentDate;
    }

    public void setCurrentDate(LocalDate currentDate) {
        if (currentDate == null) {
            throw new IllegalArgumentException("Data aplikacji nie moze byc pusta.");
        }

        this.currentDate = currentDate;
    }

    public LocalDate moveDaysBackward(long days) {
        if (days < 0) {
            throw new IllegalArgumentException("Liczba dni musi byc dodatnia.");
        }

        currentDate = currentDate.minusDays(days);
        return currentDate;
    }


    public LocalDate moveDaysForward(long days) {
        if (days < 0) {
            throw new IllegalArgumentException("Liczba dni musi byc dodatnia.");
        }

        currentDate = currentDate.plusDays(days);
        return currentDate;
    }

    public LocalDate moveWeeksForward(long weeks) {
        if (weeks < 0) {
            throw new IllegalArgumentException("Liczba tygodni musi byc dodatnia.");
        }

        currentDate = currentDate.plusWeeks(weeks);
        return currentDate;
    }

}
