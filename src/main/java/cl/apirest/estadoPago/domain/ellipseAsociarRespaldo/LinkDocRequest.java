package cl.apirest.estadoPago.domain.ellipseAsociarRespaldo;


import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "linkDoc", namespace = "http://documentreference.m3580.service.ellipse.mincom.com")
@XmlAccessorType(XmlAccessType.FIELD)
public class LinkDocRequest {
    @XmlElement(name = "context", namespace = "http://documentreference.m3580.service.ellipse.mincom.com")
    private ContextLinkDoc context;

    @XmlElement(name = "serviceDTO", namespace = "http://documentreference.m3580.service.ellipse.mincom.com")
    private LinkDocServiceDTO serviceDTO;

    public LinkDocRequest() {
    }

    public ContextLinkDoc getContext() {
        return context;
    }

    public void setContext(ContextLinkDoc context) {
        this.context = context;
    }

    public LinkDocServiceDTO getServiceDTO() {
        return serviceDTO;
    }

    public void setServiceDTO(LinkDocServiceDTO serviceDTO) {
        this.serviceDTO = serviceDTO;
    }

    public LinkDocRequest(ContextLinkDoc context, LinkDocServiceDTO serviceDTO) {
        this.context = context;
        this.serviceDTO = serviceDTO;
    }
}
