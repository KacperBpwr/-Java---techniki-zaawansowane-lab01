package pl.edu.pwr.ZTJLab02;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class AgifyPlugin implements Processor {

    private volatile boolean busy = false;
    private volatile String result = null;

    @Override
    public synchronized boolean submitTask(String task, int taskID, StatusListener sl) {
        if (busy) return false;

        busy = true;
        result = null;

        new Thread(() -> {
            try {
                sl.statusChanged(new Status(taskID, 0));

                String name = task == null || task.isBlank()
                        ? "john"
                        : task.trim();

                String urlStr = "https://api.agify.io?name=" + name;

                URL url = new URL(urlStr);
                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                conn.setRequestMethod("GET");

                Thread.sleep(500);
                sl.statusChanged(new Status(taskID, 30));

                BufferedReader reader = new BufferedReader(
                        new InputStreamReader(conn.getInputStream())
                );

                StringBuilder response = new StringBuilder();
                String line;

                while ((line = reader.readLine()) != null) {
                    response.append(line);
                }

                reader.close();
                Thread.sleep(500);
                sl.statusChanged(new Status(taskID, 70));

                String json = response.toString();

                // prosty parsing JSON
                String parsed = parseResult(json);

                result = parsed;
                Thread.sleep(500);
                sl.statusChanged(new Status(taskID, 100));

            } catch (Exception e) {
                result = "Error: " + e.getMessage();
            } finally {
                busy = false;
            }
        }).start();

        return true;
    }

    @Override
    public String getInfo() {
        return "Agify: name";
    }

    @Override
    public String getResult() {
        return result;
    }

    // ===== PARSING =====

    private String parseResult(String json) {
        try {
            String name = extract(json, "\"name\":\"", "\"");
            String age = extract(json, "\"age\":", ",");
            String count = extract(json, "\"count\":", "}");

            return "Name: " + name +
                    "\nPredicted age: " + age +
                    "\nSamples: " + count;

        } catch (Exception e) {
            return json; // fallback
        }
    }

    private String extract(String json, String start, String end) {
        int i = json.indexOf(start);
        if (i == -1) return "N/A";

        i += start.length();
        int j = json.indexOf(end, i);

        return json.substring(i, j);
    }
}