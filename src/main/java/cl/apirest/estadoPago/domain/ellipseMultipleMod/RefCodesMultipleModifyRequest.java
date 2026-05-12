package cl.apirest.estadoPago.domain.ellipseMultipleMod;

import cl.apirest.estadoPago.domain.ellipseRefCode.ContextRefCodes;
import cl.apirest.estadoPago.domain.ellipseRefCode.RefCodesRequestParameters;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "multipleModify", namespace = "http://refcodes.ellipse.enterpriseservice.mincom.com")
@XmlAccessorType(XmlAccessType.FIELD)
public class RefCodesMultipleModifyRequest {

    @XmlElement(name = "context", namespace = "http://refcodes.ellipse.enterpriseservice.mincom.com")
    private ContextRefCodes context;

    @XmlElement(name = "requestParameters", namespace = "http://refcodes.ellipse.enterpriseservice.mincom.com")
    private RefCodesRequestParameters requestParameters;

    public ContextRefCodes getContext() {
        return context;
    }

    public void setContext(ContextRefCodes context) {
        this.context = context;
    }

    public RefCodesRequestParameters getRequestParameters() {
        return requestParameters;
    }

    public void setRequestParameters(RefCodesRequestParameters requestParameters) {
        this.requestParameters = requestParameters;
    }
}
