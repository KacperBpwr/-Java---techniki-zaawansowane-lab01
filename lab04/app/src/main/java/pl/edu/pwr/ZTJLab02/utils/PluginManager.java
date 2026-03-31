package pl.edu.pwr.ZTJLab02.utils;

import pl.edu.pwr.ZTJLab02.Processor;
import pl.edu.pwr.ZTJLab02.StatusListener;

import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

public class PluginManager {

    private final Map<String, Processor> instances = new HashMap<>();
    private final Map<String, PluginClassLoader> loaders = new HashMap<>();

    public void load(Path baseDir, String className) throws Exception {

        if (instances.containsKey(className)) {
            throw new RuntimeException("Plugin już załadowany");
        }

        PluginClassLoader loader = new PluginClassLoader(baseDir);
        Class<?> clazz = loader.loadClass(className);

        if (!Processor.class.isAssignableFrom(clazz)) {
            throw new RuntimeException("To nie jest plugin");
        }

        Processor instance = (Processor) clazz.getDeclaredConstructor().newInstance();

        loaders.put(className, loader);
        instances.put(className, instance);
    }

    public void unload(String className) {
        loaders.remove(className);
        instances.remove(className);
    }

    public String getInfo(String className) {
        Processor instance = getInstance(className);
        return instance.getInfo();
    }

    public String getResult(String className) {
        Processor instance = getInstance(className);
        return instance.getResult();
    }

    public boolean submitTask(String className, String task, int taskID, StatusListener listener) {
        Processor instance = getInstance(className);
        return instance.submitTask(task, taskID, listener);
    }

    private Processor getInstance(String className) {
        Processor instance = instances.get(className);

        if (instance == null) {
            throw new RuntimeException("Plugin nie jest załadowany: " + className);
        }

        return instance;
    }

    public Map<String, Processor> getLoadedPlugins() {
        return instances;
    }
}