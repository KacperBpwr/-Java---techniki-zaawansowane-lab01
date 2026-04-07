package pl.edu.pwr.ZTJLab03.connection.transtat;

public class PolishPlural implements Pluralizer{

    @Override
    public String pluralize(String key, int n) {
        if (n == 1) return "statek";

        int lastDigit = n % 10;
        int lastTwo = n % 100;

        if (lastDigit >= 2 && lastDigit <= 4 && !(lastTwo >= 12 && lastTwo <= 14)) {
            return "statki";
        }

        return "statków";
    }
}
