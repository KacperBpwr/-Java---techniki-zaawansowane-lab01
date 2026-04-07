package pl.edu.pwr.ZTJLab03.connection.starWars;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class PersonDTO {
    public String name;
    public String height;
    public String mass;
    public @JsonProperty("hair_color") String hairColor;
    public @JsonProperty("eye_color") String eyeColor;
    public @JsonProperty("birth_year") String birthYear;
    public String gender;

}
