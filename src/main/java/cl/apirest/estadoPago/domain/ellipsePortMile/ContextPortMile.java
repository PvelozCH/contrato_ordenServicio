package cl.apirest.estadoPago.domain.ellipsePortMile;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;

@XmlAccessorType(XmlAccessType.FIELD)
public class ContextPortMile {
    @XmlElement(name = "district", namespace = "http://connectivity.service.ews.mincom.com")
    private String district;

    @XmlElement(name = "position", namespace = "http://connectivity.service.ews.mincom.com")
    private String position;

    @XmlElement(name = "runAs", namespace = "http://connectivity.service.ews.mincom.com")
    private RunAsPortMile runAs;


    public RunAsPortMile getRunAs() {
        return runAs;
    }

    public void setRunAs(RunAsPortMile runAs) {
        this.runAs = runAs;
    }

    public ContextPortMile(String district, String position, RunAsPortMile runAs) {
        this.district = district;
        this.position = position;
        this.runAs = runAs;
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

    public ContextPortMile() {
    }
}
