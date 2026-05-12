package cl.apirest.estadoPago.domain.ellipseCuenta;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;

@XmlAccessorType(XmlAccessType.FIELD)
public class CuentaContexto {
    @XmlElement(name = "district", namespace = "http://connectivity.service.ews.mincom.com")
    private String district;

    @XmlElement(name = "position", namespace = "http://connectivity.service.ews.mincom.com")
    private String position;

    @XmlElement(name = "runAs", namespace = "http://connectivity.service.ews.mincom.com")
    private RunAsCuenta runAs;

    public CuentaContexto(String district, String position, RunAsCuenta runAs) {
        this.district = district;
        this.position = position;
        this.runAs = runAs;
    }

    public RunAsCuenta getRunAs() {
        return runAs;
    }

    public void setRunAs(RunAsCuenta runAs) {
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

    public CuentaContexto() {
    }
}
