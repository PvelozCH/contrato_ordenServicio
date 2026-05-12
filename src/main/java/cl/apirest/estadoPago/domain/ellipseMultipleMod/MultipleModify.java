package cl.apirest.estadoPago.domain.ellipseMultipleMod;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "multipleModify", namespace = "http://contract.ellipse.enterpriseservice.mincom.com")
@XmlAccessorType(XmlAccessType.FIELD)
public class MultipleModify {

    @XmlElement(name = "context", namespace = "http://contract.ellipse.enterpriseservice.mincom.com")
    private ContextModifyMultiple context;

    @XmlElement(name = "requestParameters", namespace = "http://contract.ellipse.enterpriseservice.mincom.com")
    private RequestParametersWrapper requestParameters;

    public ContextModifyMultiple getContext() {
        return context;
    }

    public MultipleModify(ContextModifyMultiple context, RequestParametersWrapper requestParameters) {
        this.context = context;
        this.requestParameters = requestParameters;
    }

    public RequestParametersWrapper getRequestParameters() {
        return requestParameters;
    }

    public void setRequestParameters(RequestParametersWrapper requestParameters) {
        this.requestParameters = requestParameters;
    }

    public void setContext(ContextModifyMultiple context) {
        this.context = context;
    }

    public MultipleModify() {
    }
}
