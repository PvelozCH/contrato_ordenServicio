package cl.apirest.estadoPago.domain.ellipseQuestion;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;

@XmlAccessorType(XmlAccessType.FIELD)
public class ServiceDTOQA {
    @XmlElement(name = "attributeValue", namespace = "http://instances.m338a.types.ellipse.mincom.com")
    private String attributeValue;

    @XmlElement(name = "contractEventType", namespace = "http://instances.m338a.types.ellipse.mincom.com")
    private String contractEventType;

    @XmlElement(name = "contractNumber", namespace = "http://instances.m338a.types.ellipse.mincom.com")
    private String contractNumber;

    @XmlElement(name = "contractVersion", namespace = "http://instances.m338a.types.ellipse.mincom.com")
    private String contractVersion;

    @XmlElement(name = "questionId", namespace = "http://instances.m338a.types.ellipse.mincom.com")
    private String questionId;

    @XmlElement(name = "valuationNumber", namespace = "http://instances.m338a.types.ellipse.mincom.com")
    private String valuationNumber;

    public ServiceDTOQA(String attributeValue, String contractEventType, String contractNumber, String contractVersion, String questionId, String valuationNumber) {
        this.attributeValue = attributeValue;
        this.contractEventType = contractEventType;
        this.contractNumber = contractNumber;
        this.contractVersion = contractVersion;
        this.questionId = questionId;
        this.valuationNumber = valuationNumber;
    }

    public String getAttributeValue() {
        return attributeValue;
    }

    public void setAttributeValue(String attributeValue) {
        this.attributeValue = attributeValue;
    }

    public String getContractEventType() {
        return contractEventType;
    }

    public void setContractEventType(String contractEventType) {
        this.contractEventType = contractEventType;
    }

    public String getContractNumber() {
        return contractNumber;
    }

    public void setContractNumber(String contractNumber) {
        this.contractNumber = contractNumber;
    }

    public String getContractVersion() {
        return contractVersion;
    }

    public void setContractVersion(String contractVersion) {
        this.contractVersion = contractVersion;
    }

    public String getQuestionId() {
        return questionId;
    }

    public void setQuestionId(String questionId) {
        this.questionId = questionId;
    }

    public String getValuationNumber() {
        return valuationNumber;
    }

    public void setValuationNumber(String valuationNumber) {
        this.valuationNumber = valuationNumber;
    }

    public ServiceDTOQA() {
    }
}
