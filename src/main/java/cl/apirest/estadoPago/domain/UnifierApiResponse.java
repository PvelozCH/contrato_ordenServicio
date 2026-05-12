package cl.apirest.estadoPago.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class UnifierApiResponse {
    private List<UnifierData> data;
    private List<String> message;
    private int status;

    public UnifierApiResponse() {

    }

    public List<UnifierData> getData() {
        return data;
    }

    public void setData(List<UnifierData> data) {
        this.data = data;
    }

    public List<String> getMessage() {
        return message;
    }

    public void setMessage(List<String> message) {
        this.message = message;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }
}
