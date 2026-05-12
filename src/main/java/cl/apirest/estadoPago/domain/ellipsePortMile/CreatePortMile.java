package cl.apirest.estadoPago.domain.ellipsePortMile;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "createPortMile", namespace = "http://contractitem.ellipse.enterpriseservice.mincom.com")
@XmlAccessorType(XmlAccessType.FIELD)
public class CreatePortMile {
    @XmlElement(name = "context", namespace = "http://contractitem.ellipse.enterpriseservice.mincom.com")
    private ContextPortMile context;

    @XmlElement(name = "requestParameters", namespace = "http://contractitem.ellipse.enterpriseservice.mincom.com")
    private RequestParametersPortMile requestParameters;

    public CreatePortMile(ContextPortMile context, RequestParametersPortMile requestParameters) {
        this.context = context;
        this.requestParameters = requestParameters;
    }

    public CreatePortMile() {
    }

    public ContextPortMile getContext() {
        return context;
    }

    public void setContext(ContextPortMile context) {
        this.context = context;
    }

    public RequestParametersPortMile getRequestParameters() {
        return requestParameters;
    }

    public void setRequestParameters(RequestParametersPortMile requestParameters) {
        this.requestParameters = requestParameters;
    }
}
