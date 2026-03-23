package pl.edu.pwr.ZTJLab02.strategy.processor;

import pl.edu.pwr.ZTJLab02.model.records.FileData;
import pl.edu.pwr.ZTJLab02.model.records.Stats;

public interface DataProcessingAlgorithm {
    Stats process(FileData data);
}
