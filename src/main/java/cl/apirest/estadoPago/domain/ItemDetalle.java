package cl.apirest.estadoPago.domain;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.*;

@Data
@XmlAccessorType(XmlAccessType.FIELD)
public class ItemDetalle {
    @XmlElement(name="ITEM")
    private String item;

    @XmlElement(name="TRAN_AMOUNT")
    private String tranAmount;

    @XmlElement(name="FOREIGN_CURR")
    private String foreignCurr;

    @XmlElement(name="BUYING_RATE")
    private String buyingRate;

    @XmlElement(name="MEMO_AMOUNT")
    private String memoAmount;

    @XmlElement(name="ACCOUNT_CODE")
    private String accountCode;

    @XmlElement(name="WORK_PROJ")
    private String workProj;

    @XmlElement(name="WORK_PROJ_IND")
    private String workProjInd;

    @XmlElement(name="PLANT_NO")
    private String plantNo;

    @XmlElement(name="JOURNAL_DESC")
    private String journalDesc;

    public ItemDetalle() {
    }

    public ItemDetalle(String item, String tranAmount, String foreignCurr, String buyingRate, String memoAmount, String accountCode, String workProj, String workProjInd, String plantNo, String journalDesc) {
        this.item = item;
        this.tranAmount = tranAmount;
        this.foreignCurr = foreignCurr;
        this.buyingRate = buyingRate;
        this.memoAmount = memoAmount;
        this.accountCode = accountCode;
        this.workProj = workProj;
        this.workProjInd = workProjInd;
        this.plantNo = plantNo;
        this.journalDesc = journalDesc;
    }

    public String getItem() {
        return item;
    }

    public void setItem(String item) {
        this.item = item;
    }

    public String getTranAmount() {
        return tranAmount;
    }

    public void setTranAmount(String tranAmount) {
        this.tranAmount = tranAmount;
    }

    public String getForeignCurr() {
        return foreignCurr;
    }

    public void setForeignCurr(String foreignCurr) {
        this.foreignCurr = foreignCurr;
    }

    public String getBuyingRate() {
        return buyingRate;
    }

    public void setBuyingRate(String buyingRate) {
        this.buyingRate = buyingRate;
    }

    public String getMemoAmount() {
        return memoAmount;
    }

    public void setMemoAmount(String memoAmount) {
        this.memoAmount = memoAmount;
    }

    public String getAccountCode() {
        return accountCode;
    }

    public void setAccountCode(String accountCode) {
        this.accountCode = accountCode;
    }

    public String getWorkProj() {
        return workProj;
    }

    public void setWorkProj(String workProj) {
        this.workProj = workProj;
    }

    public String getWorkProjInd() {
        return workProjInd;
    }

    public void setWorkProjInd(String workProjInd) {
        this.workProjInd = workProjInd;
    }

    public String getPlantNo() {
        return plantNo;
    }

    public void setPlantNo(String plantNo) {
        this.plantNo = plantNo;
    }

    public String getJournalDesc() {
        return journalDesc;
    }

    public void setJournalDesc(String journalDesc) {
        this.journalDesc = journalDesc;
    }
}
