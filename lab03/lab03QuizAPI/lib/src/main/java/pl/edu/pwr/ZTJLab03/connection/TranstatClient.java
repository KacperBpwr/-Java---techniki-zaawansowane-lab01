package pl.edu.pwr.ZTJLab03.connection;

import com.fasterxml.jackson.databind.ObjectMapper;
import pl.edu.pwr.ZTJLab03.connection.transtat.ShipLeavingDTO;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;

public class TranstatClient {
    private HttpClient client = HttpClient.newHttpClient();

    public List<ShipLeavingDTO> fetchShips() throws IOException, InterruptedException {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://api-transtat.stat.gov.pl/api/v1/C011MInd1111p"))
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        ObjectMapper mapper = new ObjectMapper();

        return mapper.readValue(
                response.body(),
                mapper.getTypeFactory().constructCollectionType(List.class, ShipLeavingDTO.class)
        );
    }
}
