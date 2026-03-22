package pl.edu.pwr.ZTJLab02.model.service;

import pl.edu.pwr.ZTJLab02.controller.core.FileController;
import pl.edu.pwr.ZTJLab02.strategy.loader.FileLoader;
import pl.edu.pwr.ZTJLab02.strategy.processor.DataProcessingAlgorithm;
import pl.edu.pwr.ZTJLab02.strategy.render.PreviewRenderer;

import java.util.function.Supplier;

public class FileFormat {
    private final String name;
    private final Supplier<FileLoader> loaderSupplier;
    private final Supplier<DataProcessingAlgorithm> dataProcessingAlgorithmSupplier;
    private final Supplier<PreviewRenderer> previewRendererSupplier;

    public FileFormat(String name, Supplier<FileLoader> loaderSupplier,
                      Supplier<DataProcessingAlgorithm> dataProcessingAlgorithmSupplier,
                      Supplier<PreviewRenderer> previewRendererSupplier) {
        this.name = name;
        this.loaderSupplier = loaderSupplier;
        this.dataProcessingAlgorithmSupplier = dataProcessingAlgorithmSupplier;
        this.previewRendererSupplier = previewRendererSupplier;
    }

    public FileController create(FileCache cache){
        return new FileController(loaderSupplier.get(),
                dataProcessingAlgorithmSupplier.get(),
                previewRendererSupplier.get(), cache);
    }

    @Override
    public String toString(){
        return name;
    }
}
