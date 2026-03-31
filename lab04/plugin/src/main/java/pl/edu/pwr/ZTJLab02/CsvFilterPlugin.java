package pl.edu.pwr.ZTJLab02;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class CsvFilterPlugin implements Processor {

    private volatile boolean busy = false;
    private volatile String result = null;

    @Override
    public synchronized boolean submitTask(String task, int taskID, StatusListener sl) {
        if (busy) return false;

        busy = true;
        result = null;

        new Thread(() -> {
            try {
                // progress start
                sl.statusChanged(new Status(taskID, 0));

                ParsedInput input = parseTask(task);
                List<String> lines = Files.readAllLines(input.path);

                int total = lines.size();
                int current = 0;

                if (lines.isEmpty()) {
                    result = "";
                    return;
                }

                StringBuilder output = new StringBuilder();

                for (String line : lines) {
                    String[] columns = line.split(",");

                    List<String> selected = new ArrayList<>();

                    for (int index : input.columns) {
                        if (index < columns.length) {
                            selected.add(columns[index]);

                        }
                    }

                    output.append(String.join(",", selected)).append("\n");
                    Thread.sleep(100);
                    current++;
                    int progress = (int) ((current / (double) total) * 100);
                    sl.statusChanged(new Status(taskID, progress));
                }

                result = output.toString();

                sl.statusChanged(new Status(taskID, 100));

            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                busy = false;
            }
        }).start();

        return true;
    }

    @Override
    public String getInfo() {
        return "csvfilter: path, col1:col2:col3";
    }

    @Override
    public String getResult() {
        return result;
    }

    // ===== PARSING =====

    private ParsedInput parseTask(String task) {
        String[] parts = task.split(",");

        if (parts.length != 2) {
            throw new RuntimeException("Zły format: path, col1:col2");
        }

        String rawPath = parts[0].trim();

        if (rawPath.startsWith("\"") && rawPath.endsWith("\"")) {
            rawPath = rawPath.substring(1, rawPath.length() - 1);
        }

        rawPath = rawPath.replace("file:\\", "");

        Path path = Path.of(rawPath);

        String[] cols = parts[1].trim().split(":");

        List<Integer> indices = new ArrayList<>();
        for (String c : cols) {
            indices.add(Integer.parseInt(c.trim()));
        }

        return new ParsedInput(path, indices);
    }

    private static class ParsedInput {
        Path path;
        List<Integer> columns;

        ParsedInput(Path path, List<Integer> columns) {
            this.path = path;
            this.columns = columns;
        }
    }
}
