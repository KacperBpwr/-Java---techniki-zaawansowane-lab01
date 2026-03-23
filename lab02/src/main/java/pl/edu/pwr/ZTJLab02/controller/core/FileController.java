package pl.edu.pwr.ZTJLab02.controller.core;

import pl.edu.pwr.ZTJLab02.model.service.FileCache;
import pl.edu.pwr.ZTJLab02.strategy.loader.FileLoader;
import pl.edu.pwr.ZTJLab02.strategy.processor.DataProcessingAlgorithm;
import pl.edu.pwr.ZTJLab02.strategy.render.PreviewRenderer;

public class FileController {
    private final FileLoader loader;
    private final DataProcessingAlgorithm algorithm;
    private final PreviewRenderer renderer;
    private final FileCache cache;

    public FileController(FileLoader loader, DataProcessingAlgorithm algorithm, PreviewRenderer renderer, FileCache cache) {
        this.loader = loader;
        this.algorithm = algorithm;
        this.renderer = renderer;
        this.cache = cache;
    }
}
