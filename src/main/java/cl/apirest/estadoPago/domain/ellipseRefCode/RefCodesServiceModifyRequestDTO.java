package cl.apirest.estadoPago.domain.ellipseRefCode;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;

@XmlAccessorType(XmlAccessType.FIELD)
public class RefCodesServiceModifyRequestDTO {

    @XmlElement(name = "entityType", namespace = "http://refcodes.ellipse.enterpriseservice.mincom.com")
    private String entityType;

    @XmlElement(name = "entityValue", namespace = "http://refcodes.ellipse.enterpriseservice.mincom.com")
    private String entityValue;

    @XmlElement(name = "refCode", namespace = "http://refcodes.ellipse.enterpriseservice.mincom.com")
    private String refCode;

    @XmlElement(name = "refNo", namespace = "http://refcodes.ellipse.enterpriseservice.mincom.com")
    private String refNo;

    @XmlElement(name = "seqNum", namespace = "http://refcodes.ellipse.enterpriseservice.mincom.com")
    private String seqNum;

    public String getEntityType() {
        return entityType;
    }

    public void setEntityType(String entityType) {
        this.entityType = entityType;
    }

    public String getEntityValue() {
        return entityValue;
    }

    public void setEntityValue(String entityValue) {
        this.entityValue = entityValue;
    }

    public String getRefCode() {
        return refCode;
    }

    public void setRefCode(String refCode) {
        this.refCode = refCode;
    }

    public String getRefNo() {
        return refNo;
    }

    public void setRefNo(String refNo) {
        this.refNo = refNo;
    }

    public String getSeqNum() {
        return seqNum;
    }

    public void setSeqNum(String seqNum) {
        this.seqNum = seqNum;
    }

    public RefCodesServiceModifyRequestDTO(String entityType, String entityValue, String refCode, String refNo, String seqNum) {
        this.entityType = entityType;
        this.entityValue = entityValue;
        this.refCode = refCode;
        this.refNo = refNo;
        this.seqNum = seqNum;
    }

    public RefCodesServiceModifyRequestDTO() {
    }
}
