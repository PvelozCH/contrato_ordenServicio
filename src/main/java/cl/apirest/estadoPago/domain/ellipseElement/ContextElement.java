package cl.apirest.estadoPago.domain.ellipseElement;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;

@XmlAccessorType(XmlAccessType.FIELD)
public class ContextElement {
    @XmlElement(name = "district", namespace = "http://connectivity.service.ews.mincom.com")
    private String district;

    @XmlElement(name = "position", namespace = "http://connectivity.service.ews.mincom.com")
    private String position;

    @XmlElement(name = "runAs", namespace = "http://connectivity.service.ews.mincom.com")
    private RunAsElement runAs;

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

    public RunAsElement getRunAs() {
        return runAs;
    }

    public void setRunAs(RunAsElement runAs) {
        this.runAs = runAs;
    }

    public ContextElement(String district, String position, RunAsElement runAs) {
        this.district = district;
        this.position = position;
        this.runAs = runAs;
    }

    public ContextElement() {
    }
}
