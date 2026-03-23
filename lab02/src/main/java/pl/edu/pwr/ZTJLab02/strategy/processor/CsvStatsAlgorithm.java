package pl.edu.pwr.ZTJLab02.strategy.processor;

import pl.edu.pwr.ZTJLab02.model.records.FileData;
import pl.edu.pwr.ZTJLab02.model.records.Person;
import pl.edu.pwr.ZTJLab02.model.records.Stats;

import java.util.HashMap;
import java.util.Map;


public class CsvStatsAlgorithm implements DataProcessingAlgorithm{
    @Override
    public Stats process(FileData data) {
        Map<String, Integer> nameCount = new HashMap<>();
        Map<String, Integer> surnameCount = new HashMap<>();

        for (Person p : data.records()){
            nameCount.merge(p.firstName(), 1, Integer::sum);
            surnameCount.merge(p.surname(),1, Integer::sum);
        }

        return new Stats(max(nameCount), max(surnameCount) , data.records().size());
    }

    private String max(Map<String, Integer> map) {
        return map.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("-");
    }
}
