package pl.edu.pwr.ZTJLab02.model.service;

import pl.edu.pwr.ZTJLab02.model.records.Stats;
import pl.edu.pwr.ZTJLab02.strategy.loader.CsvLoader;
import pl.edu.pwr.ZTJLab02.strategy.loader.FileLoader;
import pl.edu.pwr.ZTJLab02.strategy.processor.CsvStatsAlgorithm;
import pl.edu.pwr.ZTJLab02.strategy.processor.DataProcessingAlgorithm;
import pl.edu.pwr.ZTJLab02.strategy.render.CsvPreviewRenderer;
import pl.edu.pwr.ZTJLab02.strategy.render.PreviewRenderer;

import java.io.IOException;
import java.nio.file.Path;

public class FileService {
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