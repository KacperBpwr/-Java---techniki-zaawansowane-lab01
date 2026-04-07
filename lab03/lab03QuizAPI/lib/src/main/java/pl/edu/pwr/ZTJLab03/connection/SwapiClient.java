package pl.edu.pwr.ZTJLab03.connection;

import com.fasterxml.jackson.databind.ObjectMapper;
import pl.edu.pwr.ZTJLab03.connection.starWars.PeopleResponse;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class SwapiClient {
    private final HttpClient client = HttpClient.newHttpClient();

    public PeopleResponse fetchPeople() throws IOException, InterruptedException {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://swapi.dev/api/people/"))
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        ObjectMapper mapper = new ObjectMapper();
        return mapper.readValue(response.body(), PeopleResponse.class);
    }
}
