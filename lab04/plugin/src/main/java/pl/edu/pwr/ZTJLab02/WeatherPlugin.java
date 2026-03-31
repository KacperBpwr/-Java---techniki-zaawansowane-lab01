package pl.edu.pwr.ZTJLab02;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class WeatherPlugin implements Processor {
    private volatile boolean busy = false;
    private volatile String result = null;

    @Override
    public boolean submitTask(String task, int taskID,StatusListener sl) {
        if (busy) return false;
        busy = true;
        result = null;

        new Thread(() -> {
            try {
                sl.statusChanged(new Status(taskID, 0));

                // input: "52,52,13,41"
                String[] parts = task.split(",");
                double lat = Double.parseDouble(parts[0].trim());
                double lon = Double.parseDouble(parts[1].trim());

                String urlStr = "https://api.open-meteo.com/v1/forecast"
                        + "?latitude=" + lat
                        + "&longitude=" + lon
                        + "&current_weather=true";

                URL url = new URL(urlStr);
                HttpURLConnection conn = (HttpURLConnection) url.openConnection();

                conn.setRequestMethod("GET");
                conn.setConnectTimeout(3000);
                conn.setReadTimeout(5000);

                Thread.sleep(500);
                sl.statusChanged(new Status(taskID, 40));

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

                String temperature = extract(json, "\"temperature\":", ",");
                String wind = extract(json, "\"windspeed\":", ",");

                result = "Temp: " + temperature + "°C\nWind: " + wind + " km/h";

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
        return "Podaj: latitude,longitude (np. 51.11,17.03)";
    }

    @Override
    public String getResult() {
        return result;
    }

    // ===== PARSER =====

    private String extract(String json, String start, String end) {
        int i = json.indexOf(start);
        if (i == -1) return "N/A";

        i += start.length();
        int j = json.indexOf(end, i);

        return json.substring(i, j);
    }
}