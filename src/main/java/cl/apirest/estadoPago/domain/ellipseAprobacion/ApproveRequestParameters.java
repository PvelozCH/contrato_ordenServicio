package cl.apirest.estadoPago.domain.ellipseAprobacion;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;

@XmlAccessorType(XmlAccessType.FIELD)

public class ApproveRequestParameters {
    @XmlElement(name = "approveRef", namespace = "http://contract.ellipse.enterpriseservice.mincom.com")
    private String approveRef;

    @XmlElement(name = "approvedBy", namespace = "http://contract.ellipse.enterpriseservice.mincom.com")
    private String approvedBy;

    @XmlElement(name = "contractNo", namespace = "http://contract.ellipse.enterpriseservice.mincom.com")
    private String contractNo;

    @XmlElement(name = "defApprovedBy", namespace = "http://contract.ellipse.enterpriseservice.mincom.com")
    private String defApprovedBy;

    @XmlElement(name = "AuthorisedBy", namespace = "http://contract.ellipse.enterpriseservice.mincom.com")
    private String authorisedBy;

    @XmlElement(name = "AuthorisedDate", namespace = "http://contract.ellipse.enterpriseservice.mincom.com")
    private String AuthorisedDate;

    @XmlElement(name = "LOAcceptanceDate", namespace = "http://contract.ellipse.enterpriseservice.mincom.com")
    private String LOAcceptanceDate;

    public String getApproveRef() {
        return approveRef;
    }

    public void setApproveRef(String approveRef) {
        this.approveRef = (approveRef == null) ? "" : approveRef;
    }

    public String getAuthorisedDate() {
        return AuthorisedDate;
    }

    public void setAuthorisedDate(String authorisedDate) {
        AuthorisedDate = authorisedDate;
    }

    public String getLOAcceptanceDate() {
        return LOAcceptanceDate;
    }

    public void setLOAcceptanceDate(String LOAcceptanceDate) {
        this.LOAcceptanceDate = LOAcceptanceDate;
    }

    public String getApprovedBy() {
        return approvedBy;
    }

    public void setApprovedBy(String approvedBy) {
        this.approvedBy = (approvedBy == null) ? "" : approvedBy;
    }

    public String getContractNo() {
        return contractNo;
    }

    public void setContractNo(String contractNo) {
        this.contractNo = (contractNo == null) ? "" : contractNo;
    }

    public String getDefApprovedBy() {
        return defApprovedBy;
    }

    public void setDefApprovedBy(String defApprovedBy) {
        this.defApprovedBy = (defApprovedBy == null) ? "" : defApprovedBy;
    }

    public String getAuthorisedBy() {
        return authorisedBy;
    }

    public void setAuthorisedBy(String authorisedBy) {
        this.authorisedBy = authorisedBy;
    }

    public ApproveRequestParameters() {
    }
}
