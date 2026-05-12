package cl.apirest.estadoPago.domain.ellipseDocument;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;

@XmlAccessorType(XmlAccessType.FIELD)
public class ContextDoc {
    @XmlElement(name = "district", namespace = "http://connectivity.service.ews.mincom.com")
    private String district;

    @XmlElement(name = "position", namespace = "http://connectivity.service.ews.mincom.com")
    private String position;

    @XmlElement(name = "runAs", namespace = "http://connectivity.service.ews.mincom.com")
    private RunAsDoc runAs;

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

    public RunAsDoc getRunAs() {
        return runAs;
    }

    public void setRunAs(RunAsDoc runAs) {
        this.runAs = runAs;
    }

    public ContextDoc(String district, String position, RunAsDoc runAs) {
        this.district = district;
        this.position = position;
        this.runAs = runAs;
    }

    public ContextDoc() {
    }
}
