package cl.apirest.estadoPago.domain.ellipseHeader;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "create", namespace = "http://contract.ellipse.enterpriseservice.mincom.com")
@XmlAccessorType(XmlAccessType.FIELD)
public class ContractCreateRequest {
    @XmlElement(name = "context", namespace = "http://contract.ellipse.enterpriseservice.mincom.com")
    private ContextVal context;

    @XmlElement(name = "requestParameters", namespace = "http://contract.ellipse.enterpriseservice.mincom.com")
    private ContractRequestParameters requestParameters;

    public ContractCreateRequest(ContextVal context, ContractRequestParameters requestParameters) {
        this.context = context;
        this.requestParameters = requestParameters;
    }

    public ContractCreateRequest() {
    }

    public ContextVal getContext() {
        return context;
    }

    public void setContext(ContextVal context) {
        this.context = context;
    }

    public ContractRequestParameters getRequestParameters() {
        return requestParameters;
    }

    public void setRequestParameters(ContractRequestParameters requestParameters) {
        this.requestParameters = requestParameters;
    }
}
