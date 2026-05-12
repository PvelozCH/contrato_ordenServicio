package cl.apirest.estadoPago.domain.ellipseAsociarRespaldo;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;

@XmlAccessorType(XmlAccessType.FIELD)
public class ContextLinkDoc {
    @XmlElement(name = "district", namespace = "http://connectivity.service.ews.mincom.com")
    private String district;

    @XmlElement(name = "position", namespace = "http://connectivity.service.ews.mincom.com")
    private String position;

    @XmlElement(name = "runAs", namespace = "http://connectivity.service.ews.mincom.com")
    private RunAsLinkDoc runAs;

    public ContextLinkDoc(String district, String position, RunAsLinkDoc runAs) {
        this.district = district;
        this.position = position;
        this.runAs = runAs;
    }

    public ContextLinkDoc() {
    }
    public String getDistrict() {
        return district;
    }

    public void setDistrict(String district) {
        this.district = (district == null) ? "" : district;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = (position == null) ? "" : position;
    }

    public RunAsLinkDoc getRunAs() {
        return runAs;
    }

    public void setRunAs(RunAsLinkDoc runAs) {
        this.runAs = runAs;
    }
}
