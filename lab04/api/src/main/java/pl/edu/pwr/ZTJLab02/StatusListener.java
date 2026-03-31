package pl.edu.pwr.ZTJLab02;
public interface StatusListener {
    /**
     * Metoda słuchacza
     * @param s - status przetwarzania zadania
     */
    void statusChanged(Status s);
}
