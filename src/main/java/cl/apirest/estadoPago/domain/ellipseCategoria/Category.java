package cl.apirest.estadoPago.domain.ellipseCategoria;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "createCategory", namespace = "http://contractitem.ellipse.enterpriseservice.mincom.com")
@XmlAccessorType(XmlAccessType.FIELD)
public class Category {
    @XmlElement(name = "context", namespace = "http://contractitem.ellipse.enterpriseservice.mincom.com")
    private ContextCategory context;

    @XmlElement(name = "requestParameters", namespace = "http://contractitem.ellipse.enterpriseservice.mincom.com")
    private CategoriaRequestParameters requestParameters;

    public ContextCategory getContext() {
        return context;
    }

    public void setContext(ContextCategory context) {
        this.context = context;
    }

    public CategoriaRequestParameters getRequestParameters() {
        return requestParameters;
    }

    public void setRequestParameters(CategoriaRequestParameters requestParameters) {
        this.requestParameters = requestParameters;
    }

    public Category(ContextCategory context, CategoriaRequestParameters requestParameters) {
        this.context = context;
        this.requestParameters = requestParameters;
    }

    public Category() {
    }
}
