package cl.apirest.estadoPago.domain.ellipseMultipleMod;

import cl.apirest.estadoPago.domain.ellipseAprobacion.RunAsAprobacion;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;

@XmlAccessorType(XmlAccessType.FIELD)
public class ContextModifyMultiple {
    @XmlElement(name = "district", namespace = "http://connectivity.service.ews.mincom.com")
    private String district;

    @XmlElement(name = "position", namespace = "http://connectivity.service.ews.mincom.com")
    private String position;

    @XmlElement(name = "runAs", namespace = "http://connectivity.service.ews.mincom.com")
    private RunAsMultipleMod runAs;

    public String getDistrict() {
        return district;
    }

    public void setDistrict(String district) {
        this.district = district;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public RunAsMultipleMod getRunAs() {
        return runAs;
    }

    public void setRunAs(RunAsMultipleMod runAs) {
        this.runAs = runAs;
    }

    public ContextModifyMultiple(String district, String position, RunAsMultipleMod runAs) {
        this.district = district;
        this.position = position;
        this.runAs = runAs;
    }

    public ContextModifyMultiple() {
    }
}
