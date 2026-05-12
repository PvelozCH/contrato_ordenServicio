package cl.apirest.estadoPago.domain.ellipsePortMile;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;

@XmlAccessorType(XmlAccessType.FIELD)
public class RequestParametersPortMile {
    @XmlElement(name = "contractNo", namespace = "http://contractitem.ellipse.enterpriseservice.mincom.com")
    private String contractNo;

    @XmlElement(name = "itemType", namespace = "http://contractitem.ellipse.enterpriseservice.mincom.com")
    private String itemType;

    @XmlElement(name = "origCompDt", namespace = "http://contractitem.ellipse.enterpriseservice.mincom.com")
    private String origCompDt;

    @XmlElement(name = "origStartDt", namespace = "http://contractitem.ellipse.enterpriseservice.mincom.com")
    private String origStartDt;

    @XmlElement(name = "portion", namespace = "http://contractitem.ellipse.enterpriseservice.mincom.com")
    private String portion;

    @XmlElement(name = "portionDescription", namespace = "http://contractitem.ellipse.enterpriseservice.mincom.com")
    private String portionDescription;

    @XmlElement(name = "status385", namespace = "http://contractitem.ellipse.enterpriseservice.mincom.com")
    private String status385;

    public String getContractNo() {
        return contractNo;
    }

    public void setContractNo(String contractNo) {
        this.contractNo = (contractNo == null) ? "" : contractNo;
    }

    public String getItemType() {
        return itemType;
    }

    public void setItemType(String itemType) {
        this.itemType = (itemType == null) ? "" : itemType;
    }

    public String getOrigCompDt() {
        return origCompDt;
    }

    public void setOrigCompDt(String origCompDt) {
        this.origCompDt = (origCompDt == null) ? "" : origCompDt;
    }

    public String getOrigStartDt() {
        return origStartDt;
    }

    public void setOrigStartDt(String origStartDt) {
        this.origStartDt = (origStartDt == null) ? "" : origStartDt;
    }

    public String getPortion() {
        return portion;
    }

    public void setPortion(String portion) {
        this.portion = (portion == null) ? "" : portion;
    }

    public String getPortionDescription() {
        return portionDescription;
    }

    public void setPortionDescription(String portionDescription) {
        this.portionDescription = (portionDescription == null) ? "" : portionDescription;
    }

    public String getStatus385() {
        return status385;
    }

    public void setStatus385(String status385) {
        this.status385 = (status385 == null) ? "" : status385;
    }

    public RequestParametersPortMile(String contractNo, String itemType, String origCompDt, String origStartDt, String portion, String portionDescription, String status385) {
        this.contractNo = contractNo;
        this.itemType = itemType;
        this.origCompDt = origCompDt;
        this.origStartDt = origStartDt;
        this.portion = portion;
        this.portionDescription = portionDescription;
        this.status385 = status385;
    }

    public RequestParametersPortMile() {
    }
}
