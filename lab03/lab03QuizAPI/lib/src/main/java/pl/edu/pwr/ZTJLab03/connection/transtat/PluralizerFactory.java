package pl.edu.pwr.ZTJLab03.connection.transtat;

import java.util.Locale;

public class PluralizerFactory {
    public static Pluralizer get(Locale locale) {
        if (locale.getLanguage().equals("pl")) {
            return new PolishPlural();
        }
        return new EnglishPlural();
    }
}
