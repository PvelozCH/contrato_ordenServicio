package cl.apirest.estadoPago.domain.ellipseCategoria;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;

@XmlAccessorType(XmlAccessType.FIELD)
public class CategoriaRequestParameters {
    @XmlElement(name = "categBasePrice", namespace = "http://contractitem.ellipse.enterpriseservice.mincom.com")
    private String categBasePrice;

    @XmlElement(name = "categBasePriceRt", namespace = "http://contractitem.ellipse.enterpriseservice.mincom.com")
    private String categBasePriceRt;

    @XmlElement(name = "categBaseQuantity", namespace = "http://contractitem.ellipse.enterpriseservice.mincom.com")
    private String categBaseQuantity;

    @XmlElement(name = "categBaseUn", namespace = "http://contractitem.ellipse.enterpriseservice.mincom.com")
    private String categBaseUn;

    @XmlElement(name = "categCommitInd", namespace = "http://contractitem.ellipse.enterpriseservice.mincom.com")
    private String categCommitInd;

    @XmlElement(name = "categoryCode", namespace = "http://contractitem.ellipse.enterpriseservice.mincom.com")
    private String categoryCode;

    @XmlElement(name = "categoryDescription", namespace = "http://contractitem.ellipse.enterpriseservice.mincom.com")
    private String categoryDescription;

    @XmlElement(name = "categoryNo", namespace = "http://contractitem.ellipse.enterpriseservice.mincom.com")
    private String categoryNo;

    @XmlElement(name = "contractNo", namespace = "http://contractitem.ellipse.enterpriseservice.mincom.com")
    private String contractNo;

    @XmlElement(name = "element", namespace = "http://contractitem.ellipse.enterpriseservice.mincom.com")
    private String element;

    @XmlElement(name = "portion", namespace = "http://contractitem.ellipse.enterpriseservice.mincom.com")
    private String portion;


    public String getCategBasePrice() {

        return categBasePrice;
    }
    public void setCategBasePrice(String categBasePrice) {
        this.categBasePrice = (categBasePrice == null) ? "" : categBasePrice;
    }

    public String getCategBasePriceRt() {
        return categBasePriceRt;
    }

    public void setCategBasePriceRt(String categBasePriceRt) {
        this.categBasePriceRt = (categBasePriceRt == null) ? "" : categBasePriceRt;
    }

    public String getCategBaseQuantity() {
        return categBaseQuantity;
    }

    public void setCategBaseQuantity(String categBaseQuantity) {
        this.categBaseQuantity = (categBaseQuantity == null) ? "" : categBaseQuantity;
    }

    public String getCategBaseUn() {
        return categBaseUn;
    }

    public void setCategBaseUn(String categBaseUn) {
        this.categBaseUn = (categBaseUn == null) ? "" : categBaseUn;
    }

    public String getCategCommitInd() {
        return categCommitInd;
    }

    public void setCategCommitInd(String categCommitInd) {
        this.categCommitInd = (categCommitInd == null) ? "" : categCommitInd;
    }

    public String getCategoryCode() {
        return categoryCode;
    }

    public void setCategoryCode(String categoryCode) {
        this.categoryCode = (categoryCode == null) ? "" : categoryCode;
    }

    public String getCategoryDescription() {
        return categoryDescription;
    }

    public void setCategoryDescription(String categoryDescription) {
        this.categoryDescription = (categoryDescription == null) ? "" : categoryDescription;
    }

    public String getCategoryNo() {
        return categoryNo;
    }

    public void setCategoryNo(String categoryNo) {
        this.categoryNo = (categoryNo == null) ? "" : categoryNo;
    }

    public String getContractNo() {
        return contractNo;
    }

    public void setContractNo(String contractNo) {
        this.contractNo = (contractNo == null) ? "" : contractNo;
    }

    public String getElement() {
        return element;
    }

    public void setElement(String element) {
        this.element = (element == null) ? "" : element;
    }

    public String getPortion() {
        return portion;
    }

    public void setPortion(String portion) {
        this.portion = (portion == null) ? "" : portion;
    }

    public CategoriaRequestParameters(String categBasePrice, String categBasePriceRt, String categBaseQuantity, String categBaseUn, String categCommitInd, String categoryCode, String categoryDescription, String categoryNo, String contractNo, String element, String portion) {
        this.categBasePrice = categBasePrice;
        this.categBasePriceRt = categBasePriceRt;
        this.categBaseQuantity = categBaseQuantity;
        this.categBaseUn = categBaseUn;
        this.categCommitInd = categCommitInd;
        this.categoryCode = categoryCode;
        this.categoryDescription = categoryDescription;
        this.categoryNo = categoryNo;
        this.contractNo = contractNo;
        this.element = element;
        this.portion = portion;
    }

    public CategoriaRequestParameters() {
    }
}
