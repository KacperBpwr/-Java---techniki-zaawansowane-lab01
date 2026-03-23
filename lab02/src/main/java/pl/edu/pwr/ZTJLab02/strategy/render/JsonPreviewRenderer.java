package pl.edu.pwr.ZTJLab02.strategy.render;

import pl.edu.pwr.ZTJLab02.model.records.FileData;

import java.util.stream.Collectors;

public class JsonPreviewRenderer implements PreviewRenderer{

    @Override
    public String render(FileData data) {
        return data.records().stream()
                .limit(10)
                .map(p -> String.join(",", p.firstName()) + " " + p.secondName() + " reszta")
                .collect(Collectors.joining("\n"));
    }
}
