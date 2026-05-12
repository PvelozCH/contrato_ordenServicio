package cl.apirest.estadoPago.domain.ellipseDocument;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;

@XmlAccessorType(XmlAccessType.FIELD)
public class RequestParametersDoc {
    @XmlElement(name = "documentName1", namespace = "http://document.ellipse.enterpriseservice.mincom.com")
    private String documentName1;

    @XmlElement(name = "documentName2", namespace = "http://document.ellipse.enterpriseservice.mincom.com")
    private String documentName2;

    @XmlElement(name = "documentRef", namespace = "http://document.ellipse.enterpriseservice.mincom.com")
    private String documentRef;

    @XmlElement(name = "documentType", namespace = "http://document.ellipse.enterpriseservice.mincom.com")
    private String documentType;

    @XmlElement(name = "elecRef", namespace = "http://document.ellipse.enterpriseservice.mincom.com")
    private String elecRef;

    @XmlElement(name = "elecType", namespace = "http://document.ellipse.enterpriseservice.mincom.com")
    private String elecType;
    public String getDocumentName1() {
        return documentName1;
    }

    public void setDocumentName1(String documentName1) {
        this.documentName1 = (documentName1 == null) ? "" : documentName1;
    }

    public String getDocumentName2() {
        return documentName2;
    }

    public void setDocumentName2(String documentName2) {
        this.documentName2 = (documentName2 == null) ? "" : documentName2;
    }

    public String getDocumentRef() {
        return documentRef;
    }

    public void setDocumentRef(String documentRef) {
        this.documentRef = (documentRef == null) ? "" : documentRef;
    }

    public String getDocumentType() {
        return documentType;
    }

    public void setDocumentType(String documentType) {
        this.documentType = (documentType == null) ? "" : documentType;
    }

    public String getElecRef() {
        return elecRef;
    }

    public void setElecRef(String elecRef) {
        this.elecRef = (elecRef == null) ? "" : elecRef;
    }

    public String getElecType() {
        return elecType;
    }

    public void setElecType(String elecType) {
        this.elecType = (elecType == null) ? "" : elecType;
    }

    public RequestParametersDoc(String documentName1, String documentName2, String documentRef, String documentType, String elecRef, String elecType) {
        this.documentName1 = documentName1;
        this.documentName2 = documentName2;
        this.documentRef = documentRef;
        this.documentType = documentType;
        this.elecRef = elecRef;
        this.elecType = elecType;
    }

    public RequestParametersDoc() {
    }
}
