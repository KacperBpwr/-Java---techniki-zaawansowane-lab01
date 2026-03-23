package pl.edu.pwr.ZTJLab02.model.service;

import pl.edu.pwr.ZTJLab02.model.records.FileData;

public class CachedResults {
    public FileData data;
    public boolean fromCache;
    public CachedResults(FileData data, boolean fromCache){
        this.data = data;
        this.fromCache = fromCache;
    }
}
