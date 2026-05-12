package cl.apirest.estadoPago.domain.ellipseBoletas;

import cl.apirest.estadoPago.domain.ellipseCategoria.CategoriaRequestParameters;
import cl.apirest.estadoPago.domain.ellipseCategoria.ContextCategory;
import cl.apirest.estadoPago.domain.ellipseRefCode.ContextRefCodes;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "create", namespace = "http://securities.ellipse.enterpriseservice.mincom.com")
@XmlAccessorType(XmlAccessType.FIELD)
public class SecuritiesCreateRequest {
    @XmlElement(name = "context", namespace = "http://securities.ellipse.enterpriseservice.mincom.com")
    private ContextRefCodes context;

    @XmlElement(name = "requestParameters", namespace = "http://securities.ellipse.enterpriseservice.mincom.com")
    private SecuritiesRequestParameters requestParameters;

    public ContextRefCodes getContext() {
        return context;
    }

    public void setContext(ContextRefCodes context) {
        this.context = context;
    }

    public SecuritiesRequestParameters getRequestParameters() {
        return requestParameters;
    }

    public void setRequestParameters(SecuritiesRequestParameters requestParameters) {
        this.requestParameters = requestParameters;
    }

    public SecuritiesCreateRequest() {
    }
}
