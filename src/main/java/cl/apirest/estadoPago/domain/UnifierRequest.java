package cl.apirest.estadoPago.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)  // Ignora todos los campos no definidos
public class UnifierRequest {

    @JsonProperty("data")
    private List<UnifierData> data;

    public UnifierRequest() {
    }

    public UnifierRequest(List<UnifierData> data) {
        this.data = data;
    }

    public List<UnifierData> getData() {
        return data;
    }

    public void setData(List<UnifierData> data) {
        this.data = data;
    }
}
