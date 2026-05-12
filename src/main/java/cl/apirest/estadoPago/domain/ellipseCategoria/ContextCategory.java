package cl.apirest.estadoPago.domain.ellipseCategoria;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;

@XmlAccessorType(XmlAccessType.FIELD)
public class ContextCategory {
    @XmlElement(name = "district", namespace = "http://connectivity.service.ews.mincom.com")
    private String district;

    @XmlElement(name = "position", namespace = "http://connectivity.service.ews.mincom.com")
    private String position;

    @XmlElement(name = "runAs", namespace = "http://connectivity.service.ews.mincom.com")
    private RunAsCategoria runAs;

    public ContextCategory(String district, String position, RunAsCategoria runAs) {
        this.district = district;
        this.position = position;
        this.runAs = runAs;
    }

    public RunAsCategoria getRunAs() {
        return runAs;
    }

    public void setRunAs(RunAsCategoria runAs) {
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

    public ContextCategory() {
    }
}
