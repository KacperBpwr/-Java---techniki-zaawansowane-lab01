package pl.edu.pwr.ZTJLab05.services;

import java.lang.module.Configuration;
import java.lang.module.ModuleFinder;
import java.nio.file.Path;
import java.util.List;
import java.util.Set;

public class ProviderJarLoader {

    public ModuleLayer load(Path path) {
        ModuleFinder finder = ModuleFinder.of(path);
        Set<String> moduleNames = finder.findAll().stream()
                .map(reference -> reference.descriptor().name())
                .collect(java.util.stream.Collectors.toSet());

        if (moduleNames.isEmpty()) {
            throw new IllegalArgumentException("No module found in: " + path);
        }

        Configuration configuration = ModuleLayer.boot()
                .configuration()
                .resolveAndBind(finder, ModuleFinder.of(), moduleNames);

        return ModuleLayer.defineModulesWithOneLoader(
                configuration,
                List.of(ModuleLayer.boot()),
                getClass().getClassLoader()
        ).layer();
    }
}
