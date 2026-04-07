package pl.edu.pwr.ZTJLab03.connection.transtat;

public class EnglishPlural implements Pluralizer{
    @Override
    public String pluralize(String key, int n) {
        if (key.equals("statek")) {
            return n == 1 ? "ship" : "ships";
        }

        throw new IllegalArgumentException("Unknown key: " + key);
    }
}
