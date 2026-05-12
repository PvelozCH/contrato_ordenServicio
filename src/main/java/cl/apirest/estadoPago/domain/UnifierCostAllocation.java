package cl.apirest.estadoPago.domain;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

@JsonIgnoreProperties(ignoreUnknown = true)  // Ignora todos los campos no definidos
public class UnifierCostAllocation {
    @JsonProperty("uuu_quantity")
    private BigDecimal quantity;

    @JsonProperty("amount")
    private BigDecimal amount;

    @JsonProperty("OB_UNIDAD_SPD")
    private String unidad;

    @JsonProperty("CON_DESCRIPCION_TX500")
    private String descripcion;

    @JsonProperty("_refnum")
    private String refnum;

    @JsonProperty("scheduled_value")
    private BigDecimal scheduledValue;

    @JsonProperty("EP_PERIODOPORC_DEC")
    private BigDecimal epPeriodoPorc;

    @JsonProperty("EP_PERIODOTOTAL_DEC")
    private BigDecimal epPeriodoTotal;

    @JsonProperty("uuu_sovref_num")
    private int sovRefNum;

    @JsonProperty("EP_ANTERCANT_DEC")
    private BigDecimal epAnterCant;

    @JsonProperty("uuu_unit_price")
    private BigDecimal unitPrice;

    @JsonProperty("EP_ANTERPOR_DEC")
    private BigDecimal epAnterPor;

    @JsonProperty("bi_item")
    private String biItem;

    @JsonProperty("EP_CODIGO_TB255")
    private String epCodigo;

    @JsonProperty("bItemID")
    private String bItemId;

    @JsonProperty("EP_ANTERTOTAL_DEC")
    private BigDecimal epAnterTotal;

    @JsonProperty("short_desc")
    private String shortDesc;

    @JsonProperty("EP_ACUMCANT_DEC")
    private BigDecimal epAcumCant;

    @JsonProperty("EP_ACUMPOR_DEC")
    private BigDecimal epAcumPor;

    @JsonProperty("EP_ACUMTOTAL_CURR")
    private BigDecimal epAcumTotal;

    @JsonProperty("EP_PERIODOCANT_DEC")
    private BigDecimal epPeriodoCant;

    @JsonProperty("EP_DOCUMENTO_SPD")
    private String epDocumento;

    @JsonProperty("EP_TIPO_SPD")
    private String epTipo;

    public UnifierCostAllocation() {
    }

    public String getEpDocumento() {
        return epDocumento;
    }

    public void setEpDocumento(String epDocumento) {
        this.epDocumento = epDocumento;
    }

    public String getEpTipo() {
        return epTipo;
    }

    public void setEpTipo(String epTipo) {
        this.epTipo = epTipo;
    }

    public UnifierCostAllocation(BigDecimal quantity, BigDecimal amount, String unidad, String descripcion, String refnum, BigDecimal scheduledValue, BigDecimal epPeriodoPorc, BigDecimal epPeriodoTotal, int sovRefNum, BigDecimal epAnterCant, BigDecimal unitPrice, BigDecimal epAnterPor, String biItem, String epCodigo, String bItemId, BigDecimal epAnterTotal, String shortDesc, BigDecimal epAcumCant, BigDecimal epAcumPor, BigDecimal epAcumTotal, BigDecimal epPeriodoCant, String epDocumento, String epTipo) {
        this.quantity = quantity;
        this.amount = amount;
        this.unidad = unidad;
        this.descripcion = descripcion;
        this.refnum = refnum;
        this.scheduledValue = scheduledValue;
        this.epPeriodoPorc = epPeriodoPorc;
        this.epPeriodoTotal = epPeriodoTotal;
        this.sovRefNum = sovRefNum;
        this.epAnterCant = epAnterCant;
        this.unitPrice = unitPrice;
        this.epAnterPor = epAnterPor;
        this.biItem = biItem;
        this.epCodigo = epCodigo;
        this.bItemId = bItemId;
        this.epAnterTotal = epAnterTotal;
        this.shortDesc = shortDesc;
        this.epAcumCant = epAcumCant;
        this.epAcumPor = epAcumPor;
        this.epAcumTotal = epAcumTotal;
        this.epPeriodoCant = epPeriodoCant;
        this.epDocumento = epDocumento;
        this.epTipo = epTipo;
    }

    public BigDecimal getQuantity() {
        return quantity;
    }

    public void setQuantity(BigDecimal quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getUnidad() {
        return unidad;
    }

    public void setUnidad(String unidad) {
        this.unidad = unidad;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getRefnum() {
        return refnum;
    }

    public void setRefnum(String refnum) {
        this.refnum = refnum;
    }

    public BigDecimal getScheduledValue() {
        return scheduledValue;
    }

    public void setScheduledValue(BigDecimal scheduledValue) {
        this.scheduledValue = scheduledValue;
    }

    public BigDecimal getEpPeriodoPorc() {
        return epPeriodoPorc;
    }

    public void setEpPeriodoPorc(BigDecimal epPeriodoPorc) {
        this.epPeriodoPorc = epPeriodoPorc;
    }

    public BigDecimal getEpPeriodoTotal() {
        return epPeriodoTotal;
    }

    public void setEpPeriodoTotal(BigDecimal epPeriodoTotal) {
        this.epPeriodoTotal = epPeriodoTotal;
    }

    public int getSovRefNum() {
        return sovRefNum;
    }

    public void setSovRefNum(int sovRefNum) {
        this.sovRefNum = sovRefNum;
    }

    public BigDecimal getEpAnterCant() {
        return epAnterCant;
    }

    public void setEpAnterCant(BigDecimal epAnterCant) {
        this.epAnterCant = epAnterCant;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
    }

    public BigDecimal getEpAnterPor() {
        return epAnterPor;
    }

    public void setEpAnterPor(BigDecimal epAnterPor) {
        this.epAnterPor = epAnterPor;
    }

    public String getBiItem() {
        return biItem;
    }

    public void setBiItem(String biItem) {
        this.biItem = biItem;
    }

    public String getEpCodigo() {
        return epCodigo;
    }

    public void setEpCodigo(String epCodigo) {
        this.epCodigo = epCodigo;
    }

    public String getbItemId() {
        return bItemId;
    }

    public void setbItemId(String bItemId) {
        this.bItemId = bItemId;
    }

    public BigDecimal getEpAnterTotal() {
        return epAnterTotal;
    }

    public void setEpAnterTotal(BigDecimal epAnterTotal) {
        this.epAnterTotal = epAnterTotal;
    }

    public String getShortDesc() {
        return shortDesc;
    }

    public void setShortDesc(String shortDesc) {
        this.shortDesc = shortDesc;
    }

    public BigDecimal getEpAcumCant() {
        return epAcumCant;
    }

    public void setEpAcumCant(BigDecimal epAcumCant) {
        this.epAcumCant = epAcumCant;
    }

    public BigDecimal getEpAcumPor() {
        return epAcumPor;
    }

    public void setEpAcumPor(BigDecimal epAcumPor) {
        this.epAcumPor = epAcumPor;
    }

    public BigDecimal getEpAcumTotal() {
        return epAcumTotal;
    }

    public void setEpAcumTotal(BigDecimal epAcumTotal) {
        this.epAcumTotal = epAcumTotal;
    }

    public BigDecimal getEpPeriodoCant() {
        return epPeriodoCant;
    }

    public void setEpPeriodoCant(BigDecimal epPeriodoCant) {
        this.epPeriodoCant = epPeriodoCant;
    }
}