package pl.edu.pwr.ZTJLab02.model.service;

import pl.edu.pwr.ZTJLab02.model.records.FileData;

import java.lang.ref.WeakReference;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

public class FileCache {
    private final Map<Path, WeakReference<FileData>> cache = new HashMap<>();

    public FileData get(Path path){
        WeakReference<FileData> ref = cache.get(path);

        if (ref == null) return null;

        FileData data = ref.get();

        if (data == null){
            cache.remove(path);
        }

        return data;
    }

    public void put(Path path, FileData data){
        cache.put(path, new WeakReference<>(data));
    }
}
