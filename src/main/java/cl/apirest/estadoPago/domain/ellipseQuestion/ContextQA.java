package cl.apirest.estadoPago.domain.ellipseQuestion;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;

@XmlAccessorType(XmlAccessType.FIELD)
public class ContextQA {
    @XmlElement(name = "district", namespace = "http://connectivity.service.ews.mincom.com")
    private String district;

    @XmlElement(name = "position", namespace = "http://connectivity.service.ews.mincom.com")
    private String position;

    @XmlElement(name = "runAs", namespace = "http://connectivity.service.ews.mincom.com")
    private RunAsQA runAs;

    public ContextQA() {
    }

    public ContextQA(String district, String position, RunAsQA runAs) {
        this.district = district;
        this.position = position;
        this.runAs = runAs;
    }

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

    public RunAsQA getRunAs() {
        return runAs;
    }

    public void setRunAs(RunAsQA runAs) {
        this.runAs = runAs;
    }
}
