package pl.edu.pwr.ZTJLab02.controller.core;

import pl.edu.pwr.ZTJLab02.model.service.CachedResults;
import pl.edu.pwr.ZTJLab02.model.service.FileCache;
import pl.edu.pwr.ZTJLab02.model.service.Result;
import pl.edu.pwr.ZTJLab02.strategy.loader.FileLoader;
import pl.edu.pwr.ZTJLab02.strategy.processor.DataProcessingAlgorithm;
import pl.edu.pwr.ZTJLab02.strategy.render.PreviewRenderer;

import java.io.IOException;
import java.nio.file.Path;

public class FileController {
    private final FileCache cache = new FileCache();

    private FileLoader loader;
    private DataProcessingAlgorithm processor;
    private PreviewRenderer renderer;

    public void setStrategy(FileLoader loader,
                            DataProcessingAlgorithm processor,
                            PreviewRenderer renderer) {
        this.loader = loader;
        this.processor = processor;
        this.renderer = renderer;
    }

    public Result load(Path path) throws IOException {
        CachedResults cached = cache.get(path, loader);
        var stats = processor.process(cached.data);
        var preview = renderer.render(cached.data);

        return new Result(stats, preview, cached.fromCache, cached.data.path());
    }
}
