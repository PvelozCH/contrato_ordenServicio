package cl.apirest.estadoPago.domain.ellipseDocument;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "create", namespace = "http://document.ellipse.enterpriseservice.mincom.com")
@XmlAccessorType(XmlAccessType.FIELD)
public class CreateDocument {
    @XmlElement(name = "context", namespace = "http://document.ellipse.enterpriseservice.mincom.com")
    private ContextDoc context;

    @XmlElement(name = "requestParameters", namespace = "http://document.ellipse.enterpriseservice.mincom.com")
    private RequestParametersDoc requestParameters;

    public ContextDoc getContext() {
        return context;
    }

    public void setContext(ContextDoc context) {
        this.context = context;
    }

    public RequestParametersDoc getRequestParameters() {
        return requestParameters;
    }

    public void setRequestParameters(RequestParametersDoc requestParameters) {
        this.requestParameters = requestParameters;
    }

    public CreateDocument(ContextDoc context, RequestParametersDoc requestParameters) {
        this.context = context;
        this.requestParameters = requestParameters;
    }

    public CreateDocument() {
    }
}
