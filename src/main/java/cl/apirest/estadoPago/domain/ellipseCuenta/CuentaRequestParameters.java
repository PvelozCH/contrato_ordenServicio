package cl.apirest.estadoPago.domain.ellipseCuenta;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;

@XmlAccessorType(XmlAccessType.FIELD)
public class CuentaRequestParameters {
    @XmlElement(name = "contractNo", namespace = "http://contractcosting.ellipse.enterpriseservice.mincom.com")
    private String contractNo;

    @XmlElement(name = "portion", namespace = "http://contractcosting.ellipse.enterpriseservice.mincom.com")
    private String portion;

    @XmlElement(name = "element", namespace = "http://contractcosting.ellipse.enterpriseservice.mincom.com")
    private String element;

    @XmlElement(name = "allocationDistrict", namespace = "http://contractcosting.ellipse.enterpriseservice.mincom.com")
    private String allocationDistrict;

    @XmlElement(name = "project", namespace = "http://contractcosting.ellipse.enterpriseservice.mincom.com")
    private String project;

    @XmlElement(name = "accountCode", namespace = "http://contractcosting.ellipse.enterpriseservice.mincom.com")
    private String accountCode;

    @XmlElement(name = "allocatedPercent", namespace = "http://contractcosting.ellipse.enterpriseservice.mincom.com")
    private String allocatedPercent;

    @XmlElement(name = "costingInd", namespace = "http://contractcosting.ellipse.enterpriseservice.mincom.com")
    private String costingInd;
    public String getContractNo() {
        return contractNo;
    }

    public void setContractNo(String contractNo) {
        this.contractNo = (contractNo == null) ? "" : contractNo;
    }

    public String getPortion() {
        return portion;
    }

    public void setPortion(String portion) {
        this.portion = (portion == null) ? "" : portion;
    }

    public String getElement() {
        return element;
    }

    public void setElement(String element) {
        this.element = (element == null) ? "" : element;
    }

    public String getAllocationDistrict() {
        return allocationDistrict;
    }

    public void setAllocationDistrict(String allocationDistrict) {
        this.allocationDistrict = (allocationDistrict == null) ? "" : allocationDistrict;
    }

    public String getProject() {
        return project;
    }

    public void setProject(String project) {
        this.project = (project == null) ? "" : project;
    }

    public String getAccountCode() {
        return accountCode;
    }

    public void setAccountCode(String accountCode) {
        this.accountCode = (accountCode == null) ? "" : accountCode;
    }

    public String getAllocatedPercent() {
        return allocatedPercent;
    }

    public void setAllocatedPercent(String allocatedPercent) {
        this.allocatedPercent = (allocatedPercent == null) ? "" : allocatedPercent;
    }

    public String getCostingInd() {
        return costingInd;
    }

    public void setCostingInd(String costingInd) {
        this.costingInd = (costingInd == null) ? "" : costingInd;
    }

    public CuentaRequestParameters(String contractNo, String portion, String element, String allocationDistrict, String project, String accountCode, String allocatedPercent, String costingInd) {
        this.contractNo = contractNo;
        this.portion = portion;
        this.element = element;
        this.allocationDistrict = allocationDistrict;
        this.project = project;
        this.accountCode = accountCode;
        this.allocatedPercent = allocatedPercent;
        this.costingInd = costingInd;
    }

    public CuentaRequestParameters() {
    }


}
