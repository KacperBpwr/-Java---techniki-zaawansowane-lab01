package pl.edu.pwr.ZTJLab02.strategy.render;

import pl.edu.pwr.ZTJLab02.model.records.FileData;

import java.util.stream.Collectors;

public class CsvPreviewRenderer implements PreviewRenderer{
    @Override
    public String render(FileData data) {
        return data.records().stream()
                .limit(10)
                .map(p -> String.join(",",
                        p.firstName(), p.secondName(),
                        p.surname(), p.maidenName(),
                        p.birthDate()))
                .collect(Collectors.joining("\n"));
    }
}
