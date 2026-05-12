package cl.apirest.estadoPago.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)  // Ignora todos los campos no definidos
public class UnifierLine {
    @JsonProperty("uuu_quantity")
    private BigDecimal quantity;

    @JsonProperty("OB_UNIDAD_SPD")
    private String unidad;

    @JsonProperty("CON_DESCRIPCION_TX500")
    private String descripcion;

    @JsonProperty("scheduled_value")
    private BigDecimal scheduledValue;

    @JsonProperty("EP_PERIODOPORC_DEC")
    private BigDecimal epPeriodoPorc;

    @JsonProperty("_breakdown")
    private String breakdown;

    @JsonProperty("_refnum")
    private int refnum;

    @JsonProperty("EP_PERIODOTOTAL_DEC")
    private BigDecimal epPeriodoTotal;

    @JsonProperty("uuu_sovref_num")
    private int sovRefNum;

    @JsonProperty("EP_ANTERCANT_DEC")
    private BigDecimal epAnterCant;

    @JsonProperty("uuu_tab_id")
    private String tabIdNombre;

    @JsonProperty("uuu_unit_price")
    private BigDecimal unitPrice;

    @JsonProperty("EP_ANTERPOR_DEC")
    private BigDecimal epAnterPor;

    @JsonProperty("EP_CODIGO_TB255")
    private String epCodigo;

    @JsonProperty("tab_id")
    private int tabId;

    @JsonProperty("EP_ANTERTOTAL_DEC")
    private BigDecimal epAnterTotal;

    @JsonProperty("li_num")
    private int liNum;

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

    @JsonProperty("short_desc")
    private String shortDesc;


    @JsonProperty("_cost_allocation")
    private List<UnifierCostAllocation> costAllocations = new ArrayList<>();

    public UnifierLine() {
    }

    public UnifierLine(BigDecimal quantity, String unidad, String descripcion, BigDecimal scheduledValue, BigDecimal epPeriodoPorc, String breakdown, int refnum, BigDecimal epPeriodoTotal, int sovRefNum, BigDecimal epAnterCant, String tabIdNombre, BigDecimal unitPrice, BigDecimal epAnterPor, String epCodigo, int tabId, BigDecimal epAnterTotal, int liNum, BigDecimal epAcumCant, BigDecimal epAcumPor, BigDecimal epAcumTotal, BigDecimal epPeriodoCant, String epDocumento, String epTipo, String shortDesc, List<UnifierCostAllocation> costAllocations) {
        this.quantity = quantity;
        this.unidad = unidad;
        this.descripcion = descripcion;
        this.scheduledValue = scheduledValue;
        this.epPeriodoPorc = epPeriodoPorc;
        this.breakdown = breakdown;
        this.refnum = refnum;
        this.epPeriodoTotal = epPeriodoTotal;
        this.sovRefNum = sovRefNum;
        this.epAnterCant = epAnterCant;
        this.tabIdNombre = tabIdNombre;
        this.unitPrice = unitPrice;
        this.epAnterPor = epAnterPor;
        this.epCodigo = epCodigo;
        this.tabId = tabId;
        this.epAnterTotal = epAnterTotal;
        this.liNum = liNum;
        this.epAcumCant = epAcumCant;
        this.epAcumPor = epAcumPor;
        this.epAcumTotal = epAcumTotal;
        this.epPeriodoCant = epPeriodoCant;
        this.epDocumento = epDocumento;
        this.epTipo = epTipo;
        this.shortDesc = shortDesc;
        this.costAllocations = costAllocations;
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

    public String getShortDesc() {
        return shortDesc;
    }

    public void setShortDesc(String shortDesc) {
        this.shortDesc = shortDesc;
    }

    public BigDecimal getQuantity() {
        return quantity;
    }

    public void setQuantity(BigDecimal quantity) {
        this.quantity = quantity;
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

    public String getBreakdown() {
        return breakdown;
    }

    public void setBreakdown(String breakdown) {
        this.breakdown = breakdown;
    }

    public int getRefnum() {
        return refnum;
    }

    public void setRefnum(int refnum) {
        this.refnum = refnum;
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

    public String getTabIdNombre() {
        return tabIdNombre;
    }

    public void setTabIdNombre(String tabIdNombre) {
        this.tabIdNombre = tabIdNombre;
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

    public String getEpCodigo() {
        return epCodigo;
    }

    public void setEpCodigo(String epCodigo) {
        this.epCodigo = epCodigo;
    }

    public int getTabId() {
        return tabId;
    }

    public void setTabId(int tabId) {
        this.tabId = tabId;
    }

    public BigDecimal getEpAnterTotal() {
        return epAnterTotal;
    }

    public void setEpAnterTotal(BigDecimal epAnterTotal) {
        this.epAnterTotal = epAnterTotal;
    }

    public int getLiNum() {
        return liNum;
    }

    public void setLiNum(int liNum) {
        this.liNum = liNum;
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

    public List<UnifierCostAllocation> getCostAllocations() {
        return costAllocations;
    }

    public void setCostAllocations(List<UnifierCostAllocation> costAllocations) {
        this.costAllocations = costAllocations;
    }
}
