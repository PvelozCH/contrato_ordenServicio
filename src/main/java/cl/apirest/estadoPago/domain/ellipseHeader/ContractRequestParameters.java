package cl.apirest.estadoPago.domain.ellipseHeader;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;

@XmlAccessorType(XmlAccessType.FIELD)

public class ContractRequestParameters {
    @XmlElement(name = "LOAcceptanceDate", namespace = "http://contract.ellipse.enterpriseservice.mincom.com")
    private String loAcceptanceDate;

    @XmlElement(name = "authorisedBy", namespace = "http://contract.ellipse.enterpriseservice.mincom.com")
    private String authorisedBy;

    @XmlElement(name = "authorisedDate", namespace = "http://contract.ellipse.enterpriseservice.mincom.com")
    private String authorisedDate;

    @XmlElement(name = "authorityRef", namespace = "http://contract.ellipse.enterpriseservice.mincom.com")
    private String authorityRef;

    @XmlElement(name = "contractBaseDate", namespace = "http://contract.ellipse.enterpriseservice.mincom.com")
    private String contractBaseDate;

    @XmlElement(name = "contractDesc", namespace = "http://contract.ellipse.enterpriseservice.mincom.com")
    private String contractDesc;

    @XmlElement(name = "condOfContract", namespace = "http://contract.ellipse.enterpriseservice.mincom.com")
    private String condOfContract;

    @XmlElement(name = "contractLocation", namespace = "http://contract.ellipse.enterpriseservice.mincom.com")
    private String contractLocation;

    @XmlElement(name = "contractNo", namespace = "http://contract.ellipse.enterpriseservice.mincom.com")
    private String contractNo;

    @XmlElement(name = "currencyType", namespace = "http://contract.ellipse.enterpriseservice.mincom.com")
    private String currencyType;

    @XmlElement(name = "districtCode", namespace = "http://contract.ellipse.enterpriseservice.mincom.com")
    private String districtCode;

    @XmlElement(name = "project", namespace = "http://contract.ellipse.enterpriseservice.mincom.com")
    private String project;

    @XmlElement(name = "requestedBy", namespace = "http://contract.ellipse.enterpriseservice.mincom.com")
    private String requestedBy;

    @XmlElement(name = "respCode1", namespace = "http://contract.ellipse.enterpriseservice.mincom.com")
    private String respCode1;

    @XmlElement(name = "respEmployee3", namespace = "http://contract.ellipse.enterpriseservice.mincom.com")
    private String respEmployee3;

    @XmlElement(name = "status384", namespace = "http://contract.ellipse.enterpriseservice.mincom.com")
    private String status384;

    @XmlElement(name = "supplier", namespace = "http://contract.ellipse.enterpriseservice.mincom.com")
    private String supplier;
    public String getLoAcceptanceDate() {
        return loAcceptanceDate;
    }

    public void setLoAcceptanceDate(String loAcceptanceDate) {
        this.loAcceptanceDate = (loAcceptanceDate == null) ? "" : loAcceptanceDate;
    }

    public String getAuthorisedBy() {
        return authorisedBy;
    }

    public void setAuthorisedBy(String authorisedBy) {
        this.authorisedBy = (authorisedBy == null) ? "" : authorisedBy;
    }

    public String getAuthorisedDate() {
        return authorisedDate;
    }

    public void setAuthorisedDate(String authorisedDate) {
        this.authorisedDate = (authorisedDate == null) ? "" : authorisedDate;
    }

    public String getContractBaseDate() {
        return contractBaseDate;
    }

    public void setContractBaseDate(String contractBaseDate) {
        this.contractBaseDate = (contractBaseDate == null) ? "" : contractBaseDate;
    }

    public String getContractDesc() {
        return contractDesc;
    }

    public void setContractDesc(String contractDesc) {
        this.contractDesc = (contractDesc == null) ? "" : contractDesc;
    }

    public String getCondOfContract() {
        return condOfContract;
    }

    public void setCondOfContract(String condOfContract) {
        this.condOfContract = (condOfContract == null) ? "" : condOfContract;
    }

    public String getContractLocation() {
        return contractLocation;
    }

    public void setContractLocation(String contractLocation) {
        this.contractLocation = (contractLocation == null) ? "" : contractLocation;
    }

    public String getContractNo() {
        return contractNo;
    }

    public void setContractNo(String contractNo) {
        this.contractNo = (contractNo == null) ? "" : contractNo;
    }

    public String getCurrencyType() {
        return currencyType;
    }

    public void setCurrencyType(String currencyType) {
        this.currencyType = (currencyType == null) ? "" : currencyType;
    }

    public String getDistrictCode() {
        return districtCode;
    }

    public void setDistrictCode(String districtCode) {
        this.districtCode = (districtCode == null) ? "" : districtCode;
    }

    public String getProject() {
        return project;
    }

    public void setProject(String project) {
        this.project = (project == null) ? "" : project;
    }

    public String getRequestedBy() {
        return requestedBy;
    }

    public void setRequestedBy(String requestedBy) {
        this.requestedBy = (requestedBy == null) ? "" : requestedBy;
    }

    public String getRespCode1() {
        return respCode1;
    }

    public void setRespCode1(String respCode1) {
        this.respCode1 = (respCode1 == null) ? "" : respCode1;
    }

    public String getRespEmployee3() {
        return respEmployee3;
    }

    public void setRespEmployee3(String respEmployee3) {
        this.respEmployee3 = (respEmployee3 == null) ? "" : respEmployee3;
    }

    public String getStatus384() {
        return status384;
    }

    public void setStatus384(String status384) {
        this.status384 = (status384 == null) ? "" : status384;
    }

    public String getSupplier() {
        return supplier;
    }

    public void setSupplier(String supplier) {
        this.supplier = (supplier == null) ? "" : supplier;
    }

    public String getAuthorityRef() {
        return authorityRef;
    }

    public void setAuthorityRef(String authorityRef) {
        this.authorityRef = (authorityRef == null) ? "" : authorityRef;
    }

    public ContractRequestParameters() {
    }

    public ContractRequestParameters(String loAcceptanceDate, String authorisedBy, String authorisedDate, String authorityRef, String contractBaseDate, String contractDesc, String condOfContract, String contractLocation, String contractNo, String currencyType, String districtCode, String project, String requestedBy, String respCode1, String respEmployee3, String status384, String supplier) {
        this.loAcceptanceDate = loAcceptanceDate;
        this.authorisedBy = authorisedBy;
        this.authorisedDate = authorisedDate;
        this.authorityRef = authorityRef;
        this.contractBaseDate = contractBaseDate;
        this.contractDesc = contractDesc;
        this.condOfContract = condOfContract;
        this.contractLocation = contractLocation;
        this.contractNo = contractNo;
        this.currencyType = currencyType;
        this.districtCode = districtCode;
        this.project = project;
        this.requestedBy = requestedBy;
        this.respCode1 = respCode1;
        this.respEmployee3 = respEmployee3;
        this.status384 = status384;
        this.supplier = supplier;
    }
}
