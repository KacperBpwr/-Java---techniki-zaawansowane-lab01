package pl.edu.pwr.ZTJLab03.connection.transtat;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class ShipLeavingDTO {
    public int year;
    public String mapParam;
    public String dataX;
    public String dataXPl;
    public int value;
}
