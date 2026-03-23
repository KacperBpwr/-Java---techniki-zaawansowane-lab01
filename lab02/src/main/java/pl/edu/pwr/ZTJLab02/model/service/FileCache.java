package pl.edu.pwr.ZTJLab02.model.service;

import pl.edu.pwr.ZTJLab02.model.records.FileData;
import pl.edu.pwr.ZTJLab02.strategy.loader.FileLoader;

import java.io.IOException;
import java.lang.ref.WeakReference;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

public class FileCache {
    private final Map<Path, WeakReference<FileData>> cache = new HashMap<>();

    public CachedResults get(Path path, FileLoader loader){
        WeakReference<FileData> ref = cache.get(path);

        if (ref != null) {
            FileData data = ref.get();
            if (data != null){
                System.out.println("CACHE HIT");
                return new CachedResults(data, true);
            }
        }
        try {
            FileData data = loader.load(path);
            cache.put(path, new WeakReference<>(data));

            System.out.println("CACHE MISS (reloading)");
            return new CachedResults(data, false);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
