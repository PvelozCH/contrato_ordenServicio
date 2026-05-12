package cl.apirest.estadoPago.domain.ellipseBoletas;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;

@XmlAccessorType(XmlAccessType.FIELD)
public class SecuritiesRequestParameters {

    @XmlElement(name = "contractNumber", namespace = "http://securities.ellipse.enterpriseservice.mincom.com")
    private String contractNumber;

    @XmlElement(name = "releaseDueDate", namespace = "http://securities.ellipse.enterpriseservice.mincom.com")
    private String releaseDueDate;

    @XmlElement(name = "securDepositType", namespace = "http://securities.ellipse.enterpriseservice.mincom.com")
    private String securDepositType;

    @XmlElement(name = "securGuarantor", namespace = "http://securities.ellipse.enterpriseservice.mincom.com")
    private String securGuarantor;

    @XmlElement(name = "securLogAmt", namespace = "http://securities.ellipse.enterpriseservice.mincom.com")
    private String securLogAmt;

    @XmlElement(name = "securityDepForm", namespace = "http://securities.ellipse.enterpriseservice.mincom.com")
    private String securityDepForm;

    @XmlElement(name = "securityLogDate", namespace = "http://securities.ellipse.enterpriseservice.mincom.com")
    private String securityLogDate;

    @XmlElement(name = "securityLogRef", namespace = "http://securities.ellipse.enterpriseservice.mincom.com")
    private String securityLogRef;

    @XmlElement(name = "securityName", namespace = "http://securities.ellipse.enterpriseservice.mincom.com")
    private String securityName;

    public SecuritiesRequestParameters() {
    }

    public String getContractNumber() {
        return contractNumber;
    }

    public void setContractNumber(String contractNumber) {
        this.contractNumber = contractNumber;
    }

    public String getReleaseDueDate() {
        return releaseDueDate;
    }

    public void setReleaseDueDate(String releaseDueDate) {
        this.releaseDueDate = releaseDueDate;
    }

    public String getSecurDepositType() {
        return securDepositType;
    }

    public void setSecurDepositType(String securDepositType) {
        this.securDepositType = securDepositType;
    }

    public String getSecurGuarantor() {
        return securGuarantor;
    }

    public void setSecurGuarantor(String securGuarantor) {
        this.securGuarantor = securGuarantor;
    }

    public String getSecurLogAmt() {
        return securLogAmt;
    }

    public void setSecurLogAmt(String securLogAmt) {
        this.securLogAmt = securLogAmt;
    }

    public String getSecurityDepForm() {
        return securityDepForm;
    }

    public void setSecurityDepForm(String securityDepForm) {
        this.securityDepForm = securityDepForm;
    }

    public String getSecurityLogDate() {
        return securityLogDate;
    }

    public void setSecurityLogDate(String securityLogDate) {
        this.securityLogDate = securityLogDate;
    }

    public String getSecurityLogRef() {
        return securityLogRef;
    }

    public void setSecurityLogRef(String securityLogRef) {
        this.securityLogRef = securityLogRef;
    }

    public String getSecurityName() {
        return securityName;
    }

    public void setSecurityName(String securityName) {
        this.securityName = securityName;
    }

    public SecuritiesRequestParameters(String contractNumber, String releaseDueDate, String securDepositType, String securGuarantor, String securLogAmt, String securityDepForm, String securityLogDate, String securityLogRef, String securityName) {
        this.contractNumber = contractNumber;
        this.releaseDueDate = releaseDueDate;
        this.securDepositType = securDepositType;
        this.securGuarantor = securGuarantor;
        this.securLogAmt = securLogAmt;
        this.securityDepForm = securityDepForm;
        this.securityLogDate = securityLogDate;
        this.securityLogRef = securityLogRef;
        this.securityName = securityName;
    }
}
