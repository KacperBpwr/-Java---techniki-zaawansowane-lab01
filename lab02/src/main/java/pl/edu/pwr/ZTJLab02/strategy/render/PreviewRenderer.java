package pl.edu.pwr.ZTJLab02.strategy.render;

import pl.edu.pwr.ZTJLab02.model.records.FileData;

public interface PreviewRenderer {
    String render(FileData data);
}
