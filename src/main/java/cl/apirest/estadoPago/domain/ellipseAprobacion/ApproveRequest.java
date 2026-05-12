package cl.apirest.estadoPago.domain.ellipseAprobacion;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "approve", namespace = "http://contract.ellipse.enterpriseservice.mincom.com")
@XmlAccessorType(XmlAccessType.FIELD)
public class ApproveRequest {
    @XmlElement(name = "context", namespace = "http://contract.ellipse.enterpriseservice.mincom.com")
    private ContextApprove context;

    @XmlElement(name = "requestParameters", namespace = "http://contract.ellipse.enterpriseservice.mincom.com")
    private ApproveRequestParameters requestParameters;

    public ApproveRequest(ContextApprove context, ApproveRequestParameters requestParameters) {
        this.context = context;
        this.requestParameters = requestParameters;
    }

    public ContextApprove getContext() {
        return context;
    }

    public void setContext(ContextApprove context) {
        this.context = context;
    }

    public ApproveRequestParameters getRequestParameters() {
        return requestParameters;
    }

    public void setRequestParameters(ApproveRequestParameters requestParameters) {
        this.requestParameters = requestParameters;
    }

    public ApproveRequest() {
    }
}
