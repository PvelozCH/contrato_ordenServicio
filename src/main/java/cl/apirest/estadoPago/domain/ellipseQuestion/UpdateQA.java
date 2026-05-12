package cl.apirest.estadoPago.domain.ellipseQuestion;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "update", namespace = "http://contractquestionanswers.m338a.service.ellipse.mincom.com")
@XmlAccessorType(XmlAccessType.FIELD)
public class UpdateQA {
    @XmlElement(name = "context", namespace = "http://contractquestionanswers.m338a.service.ellipse.mincom.com")
    private ContextQA context;

    @XmlElement(name = "serviceDTO", namespace = "http://contractquestionanswers.m338a.service.ellipse.mincom.com")
    private ServiceDTOQA serviceDTO;

    public UpdateQA() {
    }

    public UpdateQA(ContextQA context, ServiceDTOQA serviceDTO) {
        this.context = context;
        this.serviceDTO = serviceDTO;
    }

    public ContextQA getContext() {
        return context;
    }

    public void setContext(ContextQA context) {
        this.context = context;
    }

    public ServiceDTOQA getServiceDTO() {
        return serviceDTO;
    }

    public void setServiceDTO(ServiceDTOQA serviceDTO) {
        this.serviceDTO = serviceDTO;
    }
}
