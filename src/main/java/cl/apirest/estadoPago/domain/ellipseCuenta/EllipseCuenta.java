package cl.apirest.estadoPago.domain.ellipseCuenta;

import cl.apirest.estadoPago.domain.ellipseHeader.ContextVal;
import cl.apirest.estadoPago.domain.ellipseHeader.ContractRequestParameters;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "create", namespace = "http://contractcosting.ellipse.enterpriseservice.mincom.com")
@XmlAccessorType(XmlAccessType.FIELD)
public class EllipseCuenta {
    @XmlElement(name = "context", namespace = "http://contractcosting.ellipse.enterpriseservice.mincom.com")
    private CuentaContexto context;

    @XmlElement(name = "requestParameters", namespace = "http://contractcosting.ellipse.enterpriseservice.mincom.com")
    private CuentaRequestParameters requestParameters;

    public CuentaContexto getContext() {
        return context;
    }

    public void setContext(CuentaContexto context) {
        this.context = context;
    }

    public CuentaRequestParameters getRequestParameters() {
        return requestParameters;
    }

    public void setRequestParameters(CuentaRequestParameters requestParameters) {
        this.requestParameters = requestParameters;
    }

    public EllipseCuenta(CuentaContexto context, CuentaRequestParameters requestParameters) {
        this.context = context;
        this.requestParameters = requestParameters;
    }

    public EllipseCuenta() {
    }
}
