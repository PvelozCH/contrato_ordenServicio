package cl.apirest.estadoPago.domain.ellipseElement;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;

@XmlAccessorType(XmlAccessType.FIELD)
public class ContextRequestParameters {
    @XmlElement(name = "contractNo", namespace = "http://contractitem.ellipse.enterpriseservice.mincom.com")
    private String contractNo;

    @XmlElement(name = "elementCode", namespace = "http://contractitem.ellipse.enterpriseservice.mincom.com")
    private String elementCode;

    @XmlElement(name = "elementDescription", namespace = "http://contractitem.ellipse.enterpriseservice.mincom.com")
    private String elementDescription;

    @XmlElement(name = "elementLongDesc", namespace = "http://contractitem.ellipse.enterpriseservice.mincom.com")
    private String elementLongDesc;

    @XmlElement(name = "portion", namespace = "http://contractitem.ellipse.enterpriseservice.mincom.com")
    private String portion;

    public String getContractNo() {
        return contractNo;
    }

    public void setContractNo(String contractNo) {
        this.contractNo = (contractNo == null) ? "" : contractNo;
    }

    public String getElementCode() {
        return elementCode;
    }

    public void setElementCode(String elementCode) {
        this.elementCode = (elementCode == null) ? "" : elementCode;
    }

    public String getElementDescription() {
        return elementDescription;
    }

    public void setElementDescription(String elementDescription) {
        this.elementDescription = (elementDescription == null) ? "" : elementDescription;
    }

    public String getElementLongDesc() {
        return elementLongDesc;
    }

    public void setElementLongDesc(String elementLongDesc) {
        this.elementLongDesc = (elementLongDesc == null) ? "" : elementLongDesc;
    }

    public String getPortion() {
        return portion;
    }

    public void setPortion(String portion) {
        this.portion = (portion == null) ? "" : portion;
    }


    public ContextRequestParameters(String contractNo, String elementCode, String elementDescription, String elementLongDesc, String portion) {
        this.contractNo = contractNo;
        this.elementCode = elementCode;
        this.elementDescription = elementDescription;
        this.elementLongDesc = elementLongDesc;
        this.portion = portion;
    }

    public ContextRequestParameters() {
    }
}
