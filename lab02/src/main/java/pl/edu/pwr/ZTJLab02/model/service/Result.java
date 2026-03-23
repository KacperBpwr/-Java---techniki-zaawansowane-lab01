package pl.edu.pwr.ZTJLab02.model.service;

import pl.edu.pwr.ZTJLab02.model.records.Stats;

import java.nio.file.Path;

public class Result {
    public Stats stats;
    public String preview;
    public boolean fromCache;
    public Path source;

    public Result(Stats stats, String preview, boolean fromCache, Path source) {
        this.stats = stats;
        this.preview = preview;
        this.fromCache = fromCache;
        this.source = source;
    }
}
