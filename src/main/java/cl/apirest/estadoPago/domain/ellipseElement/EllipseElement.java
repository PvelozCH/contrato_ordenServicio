package cl.apirest.estadoPago.domain.ellipseElement;

import cl.apirest.estadoPago.domain.ellipseHeader.ContextVal;
import cl.apirest.estadoPago.domain.ellipseHeader.ContractRequestParameters;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "createElement", namespace = "http://contractitem.ellipse.enterpriseservice.mincom.com")
@XmlAccessorType(XmlAccessType.FIELD)
public class EllipseElement {
    @XmlElement(name = "context", namespace = "http://contractitem.ellipse.enterpriseservice.mincom.com")
    private ContextElement context;

    @XmlElement(name = "requestParameters", namespace = "http://contractitem.ellipse.enterpriseservice.mincom.com")
    private ContextRequestParameters requestParameters;

    public ContextElement getContext() {
        return context;
    }

    public void setContext(ContextElement context) {
        this.context = context;
    }

    public ContextRequestParameters getRequestParameters() {
        return requestParameters;
    }

    public void setRequestParameters(ContextRequestParameters requestParameters) {
        this.requestParameters = requestParameters;
    }

    public EllipseElement(ContextElement context, ContextRequestParameters requestParameters) {
        this.context = context;
        this.requestParameters = requestParameters;
    }

    public EllipseElement() {
    }
}
