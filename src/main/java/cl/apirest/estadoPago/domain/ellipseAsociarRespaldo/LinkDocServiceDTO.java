package cl.apirest.estadoPago.domain.ellipseAsociarRespaldo;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;

@XmlAccessorType(XmlAccessType.FIELD)

public class LinkDocServiceDTO {
    @XmlElement(name = "documentNo", namespace = "http://instances.m3580.types.ellipse.mincom.com")
    private String documentNo;

    @XmlElement(name = "docRefType", namespace = "http://instances.m3580.types.ellipse.mincom.com")
    private String docRefType;

    @XmlElement(name = "docReference", namespace = "http://instances.m3580.types.ellipse.mincom.com")
    private String docReference;

    public LinkDocServiceDTO(String documentNo, String docRefType, String docReference) {
        this.documentNo = documentNo;
        this.docRefType = docRefType;
        this.docReference = docReference;
    }

    public LinkDocServiceDTO() {
    }
    public String getDocumentNo() {
        return documentNo;
    }

    public void setDocumentNo(String documentNo) {
        this.documentNo = (documentNo == null) ? "" : documentNo;
    }

    public String getDocRefType() {
        return docRefType;
    }

    public void setDocRefType(String docRefType) {
        this.docRefType = (docRefType == null) ? "" : docRefType;
    }

    public String getDocReference() {
        return docReference;
    }

    public void setDocReference(String docReference) {
        this.docReference = (docReference == null) ? "" : docReference;
    }
}
