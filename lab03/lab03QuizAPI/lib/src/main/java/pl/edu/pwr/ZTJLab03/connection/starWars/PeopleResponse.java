package pl.edu.pwr.ZTJLab03.connection.starWars;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class PeopleResponse {
    public List<PersonDTO> results;
}
