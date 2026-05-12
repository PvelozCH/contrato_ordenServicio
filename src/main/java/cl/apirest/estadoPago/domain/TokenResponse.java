package cl.apirest.estadoPago.domain;



import com.fasterxml.jackson.annotation.JsonProperty;

public class TokenResponse {

    @JsonProperty("expiryDate")
    private String expiryDate;

    @JsonProperty("Timezone")
    private String timezone;

    @JsonProperty("expiryTime")
    private String expiryTime;

    @JsonProperty("status")
    private Integer status;

    @JsonProperty("token")
    private String token;

    public String getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(String expiryDate) {
        this.expiryDate = expiryDate;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public String getExpiryTime() {
        return expiryTime;
    }

    public void setExpiryTime(String expiryTime) {
        this.expiryTime = expiryTime;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }
}
