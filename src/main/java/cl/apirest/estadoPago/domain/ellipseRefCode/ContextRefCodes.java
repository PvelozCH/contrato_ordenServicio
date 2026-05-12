package cl.apirest.estadoPago.domain.ellipseRefCode;

import cl.apirest.estadoPago.domain.ellipseMultipleMod.RunAsMultipleMod;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;

@XmlAccessorType(XmlAccessType.FIELD)
public class ContextRefCodes {
    @XmlElement(name = "district", namespace = "http://connectivity.service.ews.mincom.com")
    private String district;

    @XmlElement(name = "position", namespace = "http://connectivity.service.ews.mincom.com")
    private String position;

    @XmlElement(name = "runAs", namespace = "http://connectivity.service.ews.mincom.com")
    private RunAsRefCodes runAs;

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

    public RunAsRefCodes getRunAs() {
        return runAs;
    }

    public void setRunAs(RunAsRefCodes runAs) {
        this.runAs = runAs;
    }

    public ContextRefCodes(String district, String position, RunAsRefCodes runAs) {
        this.district = district;
        this.position = position;
        this.runAs = runAs;
    }

    public ContextRefCodes() {
    }
}
