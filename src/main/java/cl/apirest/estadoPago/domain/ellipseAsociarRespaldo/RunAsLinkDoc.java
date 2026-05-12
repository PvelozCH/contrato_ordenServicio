package cl.apirest.estadoPago.domain.ellipseAsociarRespaldo;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;

@XmlAccessorType(XmlAccessType.FIELD)
public class RunAsLinkDoc {
    @XmlElement(name = "district", namespace = "http://connectivity.service.ews.mincom.com")
    private String district;

    @XmlElement(name = "position", namespace = "http://connectivity.service.ews.mincom.com")
    private String position;

    @XmlElement(name = "user", namespace = "http://connectivity.service.ews.mincom.com")
    private String user;

    public RunAsLinkDoc() {
    }

    public RunAsLinkDoc(String district, String position, String user) {
        this.district = district;
        this.position = position;
        this.user = user;
    }

    public String getUser() {
        return user;
    }
    public void setUser(String user) {
        this.user = (user == null) ? "" : user;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = (position == null) ? "" : position;
    }

    public String getDistrict() {
        return district;
    }

    public void setDistrict(String district) {
        this.district = (district == null) ? "" : district;
    }
}
