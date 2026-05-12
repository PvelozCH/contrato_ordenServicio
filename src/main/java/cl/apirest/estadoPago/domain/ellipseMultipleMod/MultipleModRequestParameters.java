package cl.apirest.estadoPago.domain.ellipseMultipleMod;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;

@XmlAccessorType(XmlAccessType.FIELD)
public class MultipleModRequestParameters {
    @XmlElement(name = "contractNo", namespace = "http://contract.ellipse.enterpriseservice.mincom.com")
    private String contractNo;

    @XmlElement(name = "LOAcceptanceDate", namespace = "http://contract.ellipse.enterpriseservice.mincom.com")
    private String LOAcceptanceDate;

    @XmlElement(name = "classifCode1", namespace = "http://contract.ellipse.enterpriseservice.mincom.com")
    private String classifCode1;

    @XmlElement(name = "classifCode2", namespace = "http://contract.ellipse.enterpriseservice.mincom.com")
    private String classifCode2;

    @XmlElement(name = "classifCode3", namespace = "http://contract.ellipse.enterpriseservice.mincom.com")
    private String classifCode3;

    @XmlElement(name = "classifCode4", namespace = "http://contract.ellipse.enterpriseservice.mincom.com")
    private String classifCode4;

    @XmlElement(name = "contractBaseDate", namespace = "http://contract.ellipse.enterpriseservice.mincom.com")
    private String contractBaseDate;

    @XmlElement(name = "contractDesc", namespace = "http://contract.ellipse.enterpriseservice.mincom.com")
    private String contractDesc;

    @XmlElement(name = "authorisedBy", namespace = "http://contract.ellipse.enterpriseservice.mincom.com")
    private String authorisedBy;

    @XmlElement(name = "authorisedDate", namespace = "http://contract.ellipse.enterpriseservice.mincom.com")
    private String authorisedDate;

    @XmlElement(name = "authorityRef", namespace = "http://contract.ellipse.enterpriseservice.mincom.com")
    private String authorityRef;

    @XmlElement(name = "contractLocation", namespace = "http://contract.ellipse.enterpriseservice.mincom.com")
    private String contractLocation;

    @XmlElement(name = "defCommitFlag", namespace = "http://contract.ellipse.enterpriseservice.mincom.com")
    private String defCommitFlag;

    @XmlElement(name = "contractType", namespace = "http://contract.ellipse.enterpriseservice.mincom.com")
    private String contractType;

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

    @XmlElement(name = "respCode2", namespace = "http://contract.ellipse.enterpriseservice.mincom.com")
    private String respCode2;

    @XmlElement(name = "respCode3", namespace = "http://contract.ellipse.enterpriseservice.mincom.com")
    private String respCode3;

    @XmlElement(name = "respCode4", namespace = "http://contract.ellipse.enterpriseservice.mincom.com")
    private String respCode4;

    @XmlElement(name = "respEmployee1", namespace = "http://contract.ellipse.enterpriseservice.mincom.com")
    private String respEmployee1;

    @XmlElement(name = "respEmployee2", namespace = "http://contract.ellipse.enterpriseservice.mincom.com")
    private String respEmployee2;

    @XmlElement(name = "respEmployee3", namespace = "http://contract.ellipse.enterpriseservice.mincom.com")
    private String respEmployee3;

    @XmlElement(name = "respEmployee4", namespace = "http://contract.ellipse.enterpriseservice.mincom.com")
    private String respEmployee4;

    @XmlElement(name = "retentPercent1", namespace = "http://contract.ellipse.enterpriseservice.mincom.com")
    private String retentPercent1;

    @XmlElement(name = "status384", namespace = "http://contract.ellipse.enterpriseservice.mincom.com")
    private String status384;

    @XmlElement(name = "supplier", namespace = "http://contract.ellipse.enterpriseservice.mincom.com")
    private String supplier;

    @XmlElement(name = "InvProcessType", namespace = "http://contract.ellipse.enterpriseservice.mincom.com")
    private String InvProcessType;

    public String getInvProcessType() {
        return InvProcessType;
    }

    public void setInvProcessType(String invProcessType) {
        InvProcessType = invProcessType;
    }

    public String getContractType() {
        return contractType;
    }

    public String getDefCommitFlag() {
        return defCommitFlag;
    }

    public String getContractNo() {
        return contractNo;
    }

    public void setContractNo(String contractNo) {
        this.contractNo = contractNo;
    }

    public String getLOAcceptanceDate() {
        return LOAcceptanceDate;
    }

    public void setLOAcceptanceDate(String LOAcceptanceDate) {
        this.LOAcceptanceDate = LOAcceptanceDate;
    }

    public String getClassifCode1() {
        return classifCode1;
    }

    public void setClassifCode1(String classifCode1) {
        this.classifCode1 = classifCode1;
    }

    public String getClassifCode2() {
        return classifCode2;
    }

    public void setClassifCode2(String classifCode2) {
        this.classifCode2 = classifCode2;
    }

    public String getClassifCode3() {
        return classifCode3;
    }

    public void setClassifCode3(String classifCode3) {
        this.classifCode3 = classifCode3;
    }

    public String getClassifCode4() {
        return classifCode4;
    }

    public void setClassifCode4(String classifCode4) {
        this.classifCode4 = classifCode4;
    }

    public String getContractBaseDate() {
        return contractBaseDate;
    }

    public void setContractBaseDate(String contractBaseDate) {
        this.contractBaseDate = contractBaseDate;
    }

    public String getContractDesc() {
        return contractDesc;
    }

    public void setContractDesc(String contractDesc) {
        this.contractDesc = contractDesc;
    }

    public String getAuthorisedBy() {
        return authorisedBy;
    }

    public void setAuthorisedBy(String authorisedBy) {
        this.authorisedBy = authorisedBy;
    }

    public String getAuthorisedDate() {
        return authorisedDate;
    }

    public void setAuthorisedDate(String authorisedDate) {
        this.authorisedDate = authorisedDate;
    }

    public String getAuthorityRef() {
        return authorityRef;
    }

    public void setAuthorityRef(String authorityRef) {
        this.authorityRef = authorityRef;
    }

    public String getContractLocation() {
        return contractLocation;
    }

    public void setContractLocation(String contractLocation) {
        this.contractLocation = contractLocation;
    }

    public String isDefCommitFlag() {
        return defCommitFlag;
    }

    public void setDefCommitFlag(String defCommitFlag) {
        this.defCommitFlag = defCommitFlag;
    }

    public String isContractType() {
        return contractType;
    }

    public void setContractType(String contractType) {
        this.contractType = contractType;
    }

    public String getCurrencyType() {
        return currencyType;
    }

    public void setCurrencyType(String currencyType) {
        this.currencyType = currencyType;
    }

    public String getDistrictCode() {
        return districtCode;
    }

    public void setDistrictCode(String districtCode) {
        this.districtCode = districtCode;
    }

    public String getProject() {
        return project;
    }

    public void setProject(String project) {
        this.project = project;
    }

    public String getRequestedBy() {
        return requestedBy;
    }

    public void setRequestedBy(String requestedBy) {
        this.requestedBy = requestedBy;
    }

    public String getRespCode1() {
        return respCode1;
    }

    public void setRespCode1(String respCode1) {
        this.respCode1 = respCode1;
    }

    public String getRespCode2() {
        return respCode2;
    }

    public void setRespCode2(String respCode2) {
        this.respCode2 = respCode2;
    }

    public String getRespCode3() {
        return respCode3;
    }

    public void setRespCode3(String respCode3) {
        this.respCode3 = respCode3;
    }

    public String getRespCode4() {
        return respCode4;
    }

    public void setRespCode4(String respCode4) {
        this.respCode4 = respCode4;
    }

    public String getRespEmployee1() {
        return respEmployee1;
    }

    public void setRespEmployee1(String respEmployee1) {
        this.respEmployee1 = respEmployee1;
    }

    public String getRespEmployee2() {
        return respEmployee2;
    }

    public void setRespEmployee2(String respEmployee2) {
        this.respEmployee2 = respEmployee2;
    }

    public String getRespEmployee3() {
        return respEmployee3;
    }

    public void setRespEmployee3(String respEmployee3) {
        this.respEmployee3 = respEmployee3;
    }

    public String getRespEmployee4() {
        return respEmployee4;
    }

    public void setRespEmployee4(String respEmployee4) {
        this.respEmployee4 = respEmployee4;
    }

    public String getRetentPercent1() {
        return retentPercent1;
    }

    public void setRetentPercent1(String retentPercent1) {
        this.retentPercent1 = retentPercent1;
    }

    public String getStatus384() {
        return status384;
    }

    public void setStatus384(String status384) {
        this.status384 = status384;
    }

    public String getSupplier() {
        return supplier;
    }

    public void setSupplier(String supplier) {
        this.supplier = supplier;
    }

    public MultipleModRequestParameters(String contractNo, String LOAcceptanceDate, String classifCode1, String classifCode2, String classifCode3, String classifCode4, String contractBaseDate, String contractDesc, String authorisedBy, String authorisedDate, String authorityRef, String contractLocation, String defCommitFlag, String contractType, String currencyType, String districtCode, String project, String requestedBy, String respCode1, String respCode2, String respCode3, String respCode4, String respEmployee1, String respEmployee2, String respEmployee3, String respEmployee4, String retentPercent1, String status384, String supplier) {
        this.contractNo = contractNo;
        this.LOAcceptanceDate = LOAcceptanceDate;
        this.classifCode1 = classifCode1;
        this.classifCode2 = classifCode2;
        this.classifCode3 = classifCode3;
        this.classifCode4 = classifCode4;
        this.contractBaseDate = contractBaseDate;
        this.contractDesc = contractDesc;
        this.authorisedBy = authorisedBy;
        this.authorisedDate = authorisedDate;
        this.authorityRef = authorityRef;
        this.contractLocation = contractLocation;
        this.defCommitFlag = defCommitFlag;
        this.contractType = contractType;
        this.currencyType = currencyType;
        this.districtCode = districtCode;
        this.project = project;
        this.requestedBy = requestedBy;
        this.respCode1 = respCode1;
        this.respCode2 = respCode2;
        this.respCode3 = respCode3;
        this.respCode4 = respCode4;
        this.respEmployee1 = respEmployee1;
        this.respEmployee2 = respEmployee2;
        this.respEmployee3 = respEmployee3;
        this.respEmployee4 = respEmployee4;
        this.retentPercent1 = retentPercent1;
        this.status384 = status384;
        this.supplier = supplier;
    }

    public MultipleModRequestParameters() {
    }
}
