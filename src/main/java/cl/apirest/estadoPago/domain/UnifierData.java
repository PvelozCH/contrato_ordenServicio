package cl.apirest.estadoPago.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)  // Ignora todos los campos no definidos
public class UnifierData {
    @JsonProperty("EP_DOC23_RDB")
    private String epDoc23;

    @JsonProperty("EP_APROBADOR0_DP")
    private String epAprobador0Dp;

    @JsonProperty("EP_VALORCONINI_CURR")
    private BigDecimal epValorConIni;

    @JsonProperty("EP_APROBADOR4_UP")
    private String epAprobador4Up;

    @JsonProperty("EP_DOC312_RDB")
    private String epDoc312;

    @JsonProperty("EP_INICIOCON_DOP")
    private String epInicioCon;

    @JsonProperty("EP_DOC32_RDB")
    private String epDoc32;

    @JsonProperty("CON_ANTICIPO_RDB")
    private String conAnticipo;

    @JsonProperty("EP_DOC22_RDB")
    private String epDoc22;

    @JsonProperty("EP_DOC310_RDB")
    private String epDoc310;

    @JsonProperty("EP_DOC14_RDB")
    private String epDoc14;

    @JsonProperty("_bp_lineitems")
    private List<UnifierLine> bpLineItems = new ArrayList<>();

    @JsonProperty("UE_POSITION_ID_TX255")
    private String uePositionId;

    @JsonProperty("EP_MONTOPAL_TB500")
    private String epMontoPal;

    @JsonProperty("EP_APROBADOR0_UP")
    private String epAprobador0Up;

    @JsonProperty("EP_DOC313_RDB")
    private String epDoc313;

    @JsonProperty("refid")
    private String refId;

    @JsonProperty("EP_DOC31_RDB")
    private String epDoc31;

    @JsonProperty("EP_DOC361_RDB")
    private String epDoc361;

    @JsonProperty("CON_MONTO_ANTICIPO_CURR")
    private BigDecimal conMontoAnticipo;

    @JsonProperty("uuu_creation_date")
    private String creationDate;

    @JsonProperty("CON_PORCENTAJE_ANTICIPO_DEC")
    private BigDecimal conPorcentajeAnticipo;

    @JsonProperty("EP_VALORODCAP_CURR")
    private BigDecimal epValorOdcAp;

    @JsonProperty("scheduled_value")
    private BigDecimal scheduledValue;

    @JsonProperty("CON_RETENCION_RDB")
    private String conRetencion;

    @JsonProperty("EP_DOC12_RDB")
    private String epDoc12;

    @JsonProperty("EP_DOC39_RDB")
    private String epDoc39;

    @JsonProperty("EP_APROBADOR3_DP")
    private String epAprobador3Dp;

    @JsonProperty("EP_TOTALNETO_CURR")
    private BigDecimal epTotalNeto;

    @JsonProperty("CON_TIPO_CONTRATO_SPD")
    private String conTipoContrato;

    @JsonProperty("EP_APROBADOR3_UP")
    private String epAprobador3Up;

    @JsonProperty("EP_DOC13_RDB")
    private String epDoc13;

    @JsonProperty("UE_SIGNON_TX255")
    private String ueSignon;

    @JsonProperty("EP_REV_TB16")
    private String epRev;

    @JsonProperty("EP_NUM_TB16")
    private String epNum;

    @JsonProperty("UE_EMPLOYEE_NAME_TX255")
    private String ueEmployeeName;

    @JsonProperty("EP_DOC38_RDB")
    private String epDoc38;

    @JsonProperty("CON_MONTO_RETENCION_CURR")
    private BigDecimal conMontoRetencion;

    @JsonProperty("EP_APROBADOR6_DP")
    private String epAprobador6Dp;

    @JsonProperty("EP_VALORCONACTUAL_CURR")
    private BigDecimal epValorConActual;

    @JsonProperty("EP_DOC24_RDB")
    private String epDoc24;

    @JsonProperty("EP_DOC11_RDB")
    private String epDoc11;

    @JsonProperty("EP_RETACUMULADA_CURR")
    private BigDecimal epRetAcumulada;

    @JsonProperty("creator_id")
    private String creatorId;

    @JsonProperty("EP_NOMBRECON_TB250")
    private String epNombreCon;

    @JsonProperty("EP_DOC37_RDB")
    private String epDoc37;

    @JsonProperty("EP_CLIENTE_TB250")
    private String epCliente;

    @JsonProperty("EP_NUMERO_AUTO")
    private String epNumeroAuto;

    @JsonProperty("EP_DOC311_RDB")
    private String epDoc311;

    @JsonProperty("EP_ANTICIPO1_CURR")
    private BigDecimal epAnticipo1;

    @JsonProperty("status")
    private String status;

    @JsonProperty("EP_CODIGO_TB50")
    private String epCodigo;

    @JsonProperty("EP_ANTICIPOPREEP_CURR")
    private BigDecimal epAnticipoPreEp;

    @JsonProperty("EP_USUARIO_CREACION_PKBP")
    private String epUsuarioCreacion;

    @JsonProperty("EP_APROBADOR6_UP")
    private String epAprobador6Up;

    @JsonProperty("ODC_MONTOANT_SNWB")
    private BigDecimal odcMontoAnt;

    @JsonProperty("EP_APROBADOR2_DP")
    private String epAprobador2Dp;

    @JsonProperty("EP_ULTIMO_RDB")
    private String epUltimoRdb;

    @JsonProperty("EP_DOC36_RDB")
    private String epDoc36;

    @JsonProperty("EP_VALORSADC_CURR")
    private BigDecimal epValorSadc;

    @JsonProperty("EP_PERIODOAVA_TB250")
    private String epPeriodo;

    @JsonProperty("EP_DOC35_RDB")
    private String epDoc35;

    @JsonProperty("EP_RETANTERIOR_CURR")
    private BigDecimal epRetAnterior;

    @JsonProperty("EP_CONTRATISTA_TB500")
    private String epContratista;

    @JsonProperty("EP_RETPRESENTE_CURR")
    private BigDecimal epRetPresente;

    @JsonProperty("EP_APROBADOR2_UP")
    private String epAprobador2Up;

    @JsonProperty("record_no")
    private String recordNo;

    @JsonProperty("EP_ANTICIPOANT_CURR")
    private BigDecimal epAnticipoAnt;

    @JsonProperty("EP_APROBADOR5_DP")
    private String epAprobador5Dp;

    @JsonProperty("EP_TOTAL1_CURR")
    private BigDecimal epTotal1;

    @JsonProperty("EP_VALORACUMFECHA_CURR")
    private BigDecimal epValorAcumFecha;

    @JsonProperty("NIV3_SHELLNUMBER_SN")
    private String shellNumber;

    @JsonProperty("EP_DOC34_RDB")
    private String epDoc34;

    @JsonProperty("EP_ANTICIPO2_CURR")
    private BigDecimal epAnticipo2;

    @JsonProperty("EP_DOC21_RDB")
    private String epDoc21;

    @JsonProperty("EP_TERMINOPER_DOP")
    private String epTerminoPer;

    @JsonProperty("EP_APROBADOR1_DP")
    private String epAprobador1Dp;

    @JsonProperty("EP_DOC314_RDB")
    private String epDoc314;

    @JsonProperty("EP_VALORACUMEPANT_CURR")
    private BigDecimal epValorAcumEpAnt;

    @JsonProperty("EP_VALORADO_ELLIPSE_PKBP")
    private String epValoradoEllipse;

    @JsonProperty("EP_APROBADOR5_UP")
    private String epAprobador5Up;

    @JsonProperty("NIV3_SHELLNAME_SN")
    private String shellName;

    @JsonProperty("CE_SUPPLIER_TB16")
    private String ceSupplier;

    @JsonProperty("EP_PROYECTO_SN")
    private String epProyecto;

    @JsonProperty("CON_PORCENTAJE_RETENCIO_DEC")
    private BigDecimal conPorcentajeRetencion;

    @JsonProperty("EP_APROBADOR1_UP")
    private String epAprobador1Up;

    @JsonProperty("EP_VALORPRESENTEEP_CURR")
    private BigDecimal epValorPresenteEp;

    @JsonProperty("EP_CONTRATONUM_TB16")
    private String epContratoNum;

    @JsonProperty("EP_APROBADOR4_DP")
    private String epAprobador4Dp;

    @JsonProperty("EP_ANTICIPOACUM_CURR")
    private BigDecimal epAnticipoAcum;

    @JsonProperty("EP_VALORANEXOBONO_CURR")
    private BigDecimal epValorAnexoBono;

    @JsonProperty("currencyid")
    private String currencyId;

    @JsonProperty("EP_DOC33_RDB")
    private String epDoc33;

    public UnifierData() {
    }

    public UnifierData(String epDoc23, String epAprobador0Dp, BigDecimal epValorConIni, String epAprobador4Up, String epDoc312, String epInicioCon, String epDoc32, String conAnticipo, String epDoc22, String epDoc310, String epDoc14, List<UnifierLine> bpLineItems, String uePositionId, String epMontoPal, String epAprobador0Up, String epDoc313, String refId, String epDoc31, String epDoc361, BigDecimal conMontoAnticipo, String creationDate, BigDecimal conPorcentajeAnticipo, BigDecimal epValorOdcAp, BigDecimal scheduledValue, String conRetencion, String epDoc12, String epDoc39, String epAprobador3Dp, BigDecimal epTotalNeto, String conTipoContrato, String epAprobador3Up, String epDoc13, String ueSignon, String epRev, String epNum, String ueEmployeeName, String epDoc38, BigDecimal conMontoRetencion, String epAprobador6Dp, BigDecimal epValorConActual, String epDoc24, String epDoc11, BigDecimal epRetAcumulada, String creatorId, String epNombreCon, String epDoc37, String epCliente, String epNumeroAuto, String epDoc311, BigDecimal epAnticipo1, String status, String epCodigo, BigDecimal epAnticipoPreEp, String epUsuarioCreacion, String epAprobador6Up, BigDecimal odcMontoAnt, String epAprobador2Dp, String epUltimoRdb, String epDoc36, BigDecimal epValorSadc, String epPeriodo, String epDoc35, BigDecimal epRetAnterior, String epContratista, BigDecimal epRetPresente, String epAprobador2Up, String recordNo, BigDecimal epAnticipoAnt, String epAprobador5Dp, BigDecimal epTotal1, BigDecimal epValorAcumFecha, String shellNumber, String epDoc34, BigDecimal epAnticipo2, String epDoc21, String epTerminoPer, String epAprobador1Dp, String epDoc314, BigDecimal epValorAcumEpAnt, String epValoradoEllipse, String epAprobador5Up, String shellName, String ceSupplier, String epProyecto, BigDecimal conPorcentajeRetencion, String epAprobador1Up, BigDecimal epValorPresenteEp, String epContratoNum, String epAprobador4Dp, BigDecimal epAnticipoAcum, BigDecimal epValorAnexoBono, String currencyId, String epDoc33) {
        this.epDoc23 = epDoc23;
        this.epAprobador0Dp = epAprobador0Dp;
        this.epValorConIni = epValorConIni;
        this.epAprobador4Up = epAprobador4Up;
        this.epDoc312 = epDoc312;
        this.epInicioCon = epInicioCon;
        this.epDoc32 = epDoc32;
        this.conAnticipo = conAnticipo;
        this.epDoc22 = epDoc22;
        this.epDoc310 = epDoc310;
        this.epDoc14 = epDoc14;
        this.bpLineItems = bpLineItems;
        this.uePositionId = uePositionId;
        this.epMontoPal = epMontoPal;
        this.epAprobador0Up = epAprobador0Up;
        this.epDoc313 = epDoc313;
        this.refId = refId;
        this.epDoc31 = epDoc31;
        this.epDoc361 = epDoc361;
        this.conMontoAnticipo = conMontoAnticipo;
        this.creationDate = creationDate;
        this.conPorcentajeAnticipo = conPorcentajeAnticipo;
        this.epValorOdcAp = epValorOdcAp;
        this.scheduledValue = scheduledValue;
        this.conRetencion = conRetencion;
        this.epDoc12 = epDoc12;
        this.epDoc39 = epDoc39;
        this.epAprobador3Dp = epAprobador3Dp;
        this.epTotalNeto = epTotalNeto;
        this.conTipoContrato = conTipoContrato;
        this.epAprobador3Up = epAprobador3Up;
        this.epDoc13 = epDoc13;
        this.ueSignon = ueSignon;
        this.epRev = epRev;
        this.epNum = epNum;
        this.ueEmployeeName = ueEmployeeName;
        this.epDoc38 = epDoc38;
        this.conMontoRetencion = conMontoRetencion;
        this.epAprobador6Dp = epAprobador6Dp;
        this.epValorConActual = epValorConActual;
        this.epDoc24 = epDoc24;
        this.epDoc11 = epDoc11;
        this.epRetAcumulada = epRetAcumulada;
        this.creatorId = creatorId;
        this.epNombreCon = epNombreCon;
        this.epDoc37 = epDoc37;
        this.epCliente = epCliente;
        this.epNumeroAuto = epNumeroAuto;
        this.epDoc311 = epDoc311;
        this.epAnticipo1 = epAnticipo1;
        this.status = status;
        this.epCodigo = epCodigo;
        this.epAnticipoPreEp = epAnticipoPreEp;
        this.epUsuarioCreacion = epUsuarioCreacion;
        this.epAprobador6Up = epAprobador6Up;
        this.odcMontoAnt = odcMontoAnt;
        this.epAprobador2Dp = epAprobador2Dp;
        this.epUltimoRdb = epUltimoRdb;
        this.epDoc36 = epDoc36;
        this.epValorSadc = epValorSadc;
        this.epPeriodo = epPeriodo;
        this.epDoc35 = epDoc35;
        this.epRetAnterior = epRetAnterior;
        this.epContratista = epContratista;
        this.epRetPresente = epRetPresente;
        this.epAprobador2Up = epAprobador2Up;
        this.recordNo = recordNo;
        this.epAnticipoAnt = epAnticipoAnt;
        this.epAprobador5Dp = epAprobador5Dp;
        this.epTotal1 = epTotal1;
        this.epValorAcumFecha = epValorAcumFecha;
        this.shellNumber = shellNumber;
        this.epDoc34 = epDoc34;
        this.epAnticipo2 = epAnticipo2;
        this.epDoc21 = epDoc21;
        this.epTerminoPer = epTerminoPer;
        this.epAprobador1Dp = epAprobador1Dp;
        this.epDoc314 = epDoc314;
        this.epValorAcumEpAnt = epValorAcumEpAnt;
        this.epValoradoEllipse = epValoradoEllipse;
        this.epAprobador5Up = epAprobador5Up;
        this.shellName = shellName;
        this.ceSupplier = ceSupplier;
        this.epProyecto = epProyecto;
        this.conPorcentajeRetencion = conPorcentajeRetencion;
        this.epAprobador1Up = epAprobador1Up;
        this.epValorPresenteEp = epValorPresenteEp;
        this.epContratoNum = epContratoNum;
        this.epAprobador4Dp = epAprobador4Dp;
        this.epAnticipoAcum = epAnticipoAcum;
        this.epValorAnexoBono = epValorAnexoBono;
        this.currencyId = currencyId;
        this.epDoc33 = epDoc33;
    }

    public String getEpDoc23() {
        return epDoc23;
    }

    public void setEpDoc23(String epDoc23) {
        this.epDoc23 = epDoc23;
    }

    public String getEpAprobador0Dp() {
        return epAprobador0Dp;
    }

    public void setEpAprobador0Dp(String epAprobador0Dp) {
        this.epAprobador0Dp = epAprobador0Dp;
    }

    public BigDecimal getEpValorConIni() {
        return epValorConIni;
    }

    public void setEpValorConIni(BigDecimal epValorConIni) {
        this.epValorConIni = epValorConIni;
    }

    public String getEpAprobador4Up() {
        return epAprobador4Up;
    }

    public void setEpAprobador4Up(String epAprobador4Up) {
        this.epAprobador4Up = epAprobador4Up;
    }

    public String getEpDoc312() {
        return epDoc312;
    }

    public void setEpDoc312(String epDoc312) {
        this.epDoc312 = epDoc312;
    }

    public String getEpInicioCon() {
        return epInicioCon;
    }

    public void setEpInicioCon(String epInicioCon) {
        this.epInicioCon = epInicioCon;
    }

    public String getEpDoc32() {
        return epDoc32;
    }

    public void setEpDoc32(String epDoc32) {
        this.epDoc32 = epDoc32;
    }

    public String getConAnticipo() {
        return conAnticipo;
    }

    public void setConAnticipo(String conAnticipo) {
        this.conAnticipo = conAnticipo;
    }

    public String getEpDoc22() {
        return epDoc22;
    }

    public void setEpDoc22(String epDoc22) {
        this.epDoc22 = epDoc22;
    }

    public String getEpDoc310() {
        return epDoc310;
    }

    public void setEpDoc310(String epDoc310) {
        this.epDoc310 = epDoc310;
    }

    public String getEpDoc14() {
        return epDoc14;
    }

    public void setEpDoc14(String epDoc14) {
        this.epDoc14 = epDoc14;
    }

    public List<UnifierLine> getBpLineItems() {
        return bpLineItems;
    }

    public void setBpLineItems(List<UnifierLine> bpLineItems) {
        this.bpLineItems = bpLineItems;
    }

    public String getUePositionId() {
        return uePositionId;
    }

    public void setUePositionId(String uePositionId) {
        this.uePositionId = uePositionId;
    }

    public String getEpMontoPal() {
        return epMontoPal;
    }

    public void setEpMontoPal(String epMontoPal) {
        this.epMontoPal = epMontoPal;
    }

    public String getEpAprobador0Up() {
        return epAprobador0Up;
    }

    public void setEpAprobador0Up(String epAprobador0Up) {
        this.epAprobador0Up = epAprobador0Up;
    }

    public String getEpDoc313() {
        return epDoc313;
    }

    public void setEpDoc313(String epDoc313) {
        this.epDoc313 = epDoc313;
    }

    public String getRefId() {
        return refId;
    }

    public void setRefId(String refId) {
        this.refId = refId;
    }

    public String getEpDoc31() {
        return epDoc31;
    }

    public void setEpDoc31(String epDoc31) {
        this.epDoc31 = epDoc31;
    }

    public String getEpDoc361() {
        return epDoc361;
    }

    public void setEpDoc361(String epDoc361) {
        this.epDoc361 = epDoc361;
    }

    public BigDecimal getConMontoAnticipo() {
        return conMontoAnticipo;
    }

    public void setConMontoAnticipo(BigDecimal conMontoAnticipo) {
        this.conMontoAnticipo = conMontoAnticipo;
    }

    public String getCreationDate() {
        return creationDate;
    }

    public void setCreationDate(String creationDate) {
        this.creationDate = creationDate;
    }

    public BigDecimal getConPorcentajeAnticipo() {
        return conPorcentajeAnticipo;
    }

    public void setConPorcentajeAnticipo(BigDecimal conPorcentajeAnticipo) {
        this.conPorcentajeAnticipo = conPorcentajeAnticipo;
    }

    public BigDecimal getEpValorOdcAp() {
        return epValorOdcAp;
    }

    public void setEpValorOdcAp(BigDecimal epValorOdcAp) {
        this.epValorOdcAp = epValorOdcAp;
    }

    public BigDecimal getScheduledValue() {
        return scheduledValue;
    }

    public void setScheduledValue(BigDecimal scheduledValue) {
        this.scheduledValue = scheduledValue;
    }

    public String getConRetencion() {
        return conRetencion;
    }

    public void setConRetencion(String conRetencion) {
        this.conRetencion = conRetencion;
    }

    public String getEpDoc12() {
        return epDoc12;
    }

    public void setEpDoc12(String epDoc12) {
        this.epDoc12 = epDoc12;
    }

    public String getEpDoc39() {
        return epDoc39;
    }

    public void setEpDoc39(String epDoc39) {
        this.epDoc39 = epDoc39;
    }

    public String getEpAprobador3Dp() {
        return epAprobador3Dp;
    }

    public void setEpAprobador3Dp(String epAprobador3Dp) {
        this.epAprobador3Dp = epAprobador3Dp;
    }

    public BigDecimal getEpTotalNeto() {
        return epTotalNeto;
    }

    public void setEpTotalNeto(BigDecimal epTotalNeto) {
        this.epTotalNeto = epTotalNeto;
    }

    public String getConTipoContrato() {
        return conTipoContrato;
    }

    public void setConTipoContrato(String conTipoContrato) {
        this.conTipoContrato = conTipoContrato;
    }

    public String getEpAprobador3Up() {
        return epAprobador3Up;
    }

    public void setEpAprobador3Up(String epAprobador3Up) {
        this.epAprobador3Up = epAprobador3Up;
    }

    public String getEpDoc13() {
        return epDoc13;
    }

    public void setEpDoc13(String epDoc13) {
        this.epDoc13 = epDoc13;
    }

    public String getUeSignon() {
        return ueSignon;
    }

    public void setUeSignon(String ueSignon) {
        this.ueSignon = ueSignon;
    }

    public String getEpRev() {
        return epRev;
    }

    public void setEpRev(String epRev) {
        this.epRev = epRev;
    }

    public String getEpNum() {
        return epNum;
    }

    public void setEpNum(String epNum) {
        this.epNum = epNum;
    }

    public String getUeEmployeeName() {
        return ueEmployeeName;
    }

    public void setUeEmployeeName(String ueEmployeeName) {
        this.ueEmployeeName = ueEmployeeName;
    }

    public String getEpDoc38() {
        return epDoc38;
    }

    public void setEpDoc38(String epDoc38) {
        this.epDoc38 = epDoc38;
    }

    public BigDecimal getConMontoRetencion() {
        return conMontoRetencion;
    }

    public void setConMontoRetencion(BigDecimal conMontoRetencion) {
        this.conMontoRetencion = conMontoRetencion;
    }

    public String getEpAprobador6Dp() {
        return epAprobador6Dp;
    }

    public void setEpAprobador6Dp(String epAprobador6Dp) {
        this.epAprobador6Dp = epAprobador6Dp;
    }

    public BigDecimal getEpValorConActual() {
        return epValorConActual;
    }

    public void setEpValorConActual(BigDecimal epValorConActual) {
        this.epValorConActual = epValorConActual;
    }

    public String getEpDoc24() {
        return epDoc24;
    }

    public void setEpDoc24(String epDoc24) {
        this.epDoc24 = epDoc24;
    }

    public String getEpDoc11() {
        return epDoc11;
    }

    public void setEpDoc11(String epDoc11) {
        this.epDoc11 = epDoc11;
    }

    public BigDecimal getEpRetAcumulada() {
        return epRetAcumulada;
    }

    public void setEpRetAcumulada(BigDecimal epRetAcumulada) {
        this.epRetAcumulada = epRetAcumulada;
    }

    public String getCreatorId() {
        return creatorId;
    }

    public void setCreatorId(String creatorId) {
        this.creatorId = creatorId;
    }

    public String getEpNombreCon() {
        return epNombreCon;
    }

    public void setEpNombreCon(String epNombreCon) {
        this.epNombreCon = epNombreCon;
    }

    public String getEpDoc37() {
        return epDoc37;
    }

    public void setEpDoc37(String epDoc37) {
        this.epDoc37 = epDoc37;
    }

    public String getEpCliente() {
        return epCliente;
    }

    public void setEpCliente(String epCliente) {
        this.epCliente = epCliente;
    }

    public String getEpNumeroAuto() {
        return epNumeroAuto;
    }

    public void setEpNumeroAuto(String epNumeroAuto) {
        this.epNumeroAuto = epNumeroAuto;
    }

    public String getEpDoc311() {
        return epDoc311;
    }

    public void setEpDoc311(String epDoc311) {
        this.epDoc311 = epDoc311;
    }

    public BigDecimal getEpAnticipo1() {
        return epAnticipo1;
    }

    public void setEpAnticipo1(BigDecimal epAnticipo1) {
        this.epAnticipo1 = epAnticipo1;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getEpCodigo() {
        return epCodigo;
    }

    public void setEpCodigo(String epCodigo) {
        this.epCodigo = epCodigo;
    }

    public BigDecimal getEpAnticipoPreEp() {
        return epAnticipoPreEp;
    }

    public void setEpAnticipoPreEp(BigDecimal epAnticipoPreEp) {
        this.epAnticipoPreEp = epAnticipoPreEp;
    }

    public String getEpUsuarioCreacion() {
        return epUsuarioCreacion;
    }

    public void setEpUsuarioCreacion(String epUsuarioCreacion) {
        this.epUsuarioCreacion = epUsuarioCreacion;
    }

    public String getEpAprobador6Up() {
        return epAprobador6Up;
    }

    public void setEpAprobador6Up(String epAprobador6Up) {
        this.epAprobador6Up = epAprobador6Up;
    }

    public BigDecimal getOdcMontoAnt() {
        return odcMontoAnt;
    }

    public void setOdcMontoAnt(BigDecimal odcMontoAnt) {
        this.odcMontoAnt = odcMontoAnt;
    }

    public String getEpAprobador2Dp() {
        return epAprobador2Dp;
    }

    public void setEpAprobador2Dp(String epAprobador2Dp) {
        this.epAprobador2Dp = epAprobador2Dp;
    }

    public String getEpUltimoRdb() {
        return epUltimoRdb;
    }

    public void setEpUltimoRdb(String epUltimoRdb) {
        this.epUltimoRdb = epUltimoRdb;
    }

    public String getEpDoc36() {
        return epDoc36;
    }

    public void setEpDoc36(String epDoc36) {
        this.epDoc36 = epDoc36;
    }

    public BigDecimal getEpValorSadc() {
        return epValorSadc;
    }

    public void setEpValorSadc(BigDecimal epValorSadc) {
        this.epValorSadc = epValorSadc;
    }

    public String getEpPeriodo() {
        return epPeriodo;
    }

    public void setEpPeriodo(String epPeriodo) {
        this.epPeriodo = epPeriodo;
    }

    public String getEpDoc35() {
        return epDoc35;
    }

    public void setEpDoc35(String epDoc35) {
        this.epDoc35 = epDoc35;
    }

    public BigDecimal getEpRetAnterior() {
        return epRetAnterior;
    }

    public void setEpRetAnterior(BigDecimal epRetAnterior) {
        this.epRetAnterior = epRetAnterior;
    }

    public String getEpContratista() {
        return epContratista;
    }

    public void setEpContratista(String epContratista) {
        this.epContratista = epContratista;
    }

    public BigDecimal getEpRetPresente() {
        return epRetPresente;
    }

    public void setEpRetPresente(BigDecimal epRetPresente) {
        this.epRetPresente = epRetPresente;
    }

    public String getEpAprobador2Up() {
        return epAprobador2Up;
    }

    public void setEpAprobador2Up(String epAprobador2Up) {
        this.epAprobador2Up = epAprobador2Up;
    }

    public String getRecordNo() {
        return recordNo;
    }

    public void setRecordNo(String recordNo) {
        this.recordNo = recordNo;
    }

    public BigDecimal getEpAnticipoAnt() {
        return epAnticipoAnt;
    }

    public void setEpAnticipoAnt(BigDecimal epAnticipoAnt) {
        this.epAnticipoAnt = epAnticipoAnt;
    }

    public String getEpAprobador5Dp() {
        return epAprobador5Dp;
    }

    public void setEpAprobador5Dp(String epAprobador5Dp) {
        this.epAprobador5Dp = epAprobador5Dp;
    }

    public BigDecimal getEpTotal1() {
        return epTotal1;
    }

    public void setEpTotal1(BigDecimal epTotal1) {
        this.epTotal1 = epTotal1;
    }

    public BigDecimal getEpValorAcumFecha() {
        return epValorAcumFecha;
    }

    public void setEpValorAcumFecha(BigDecimal epValorAcumFecha) {
        this.epValorAcumFecha = epValorAcumFecha;
    }

    public String getShellNumber() {
        return shellNumber;
    }

    public void setShellNumber(String shellNumber) {
        this.shellNumber = shellNumber;
    }

    public String getEpDoc34() {
        return epDoc34;
    }

    public void setEpDoc34(String epDoc34) {
        this.epDoc34 = epDoc34;
    }

    public BigDecimal getEpAnticipo2() {
        return epAnticipo2;
    }

    public void setEpAnticipo2(BigDecimal epAnticipo2) {
        this.epAnticipo2 = epAnticipo2;
    }

    public String getEpDoc21() {
        return epDoc21;
    }

    public void setEpDoc21(String epDoc21) {
        this.epDoc21 = epDoc21;
    }

    public String getEpTerminoPer() {
        return epTerminoPer;
    }

    public void setEpTerminoPer(String epTerminoPer) {
        this.epTerminoPer = epTerminoPer;
    }

    public String getEpAprobador1Dp() {
        return epAprobador1Dp;
    }

    public void setEpAprobador1Dp(String epAprobador1Dp) {
        this.epAprobador1Dp = epAprobador1Dp;
    }

    public String getEpDoc314() {
        return epDoc314;
    }

    public void setEpDoc314(String epDoc314) {
        this.epDoc314 = epDoc314;
    }

    public BigDecimal getEpValorAcumEpAnt() {
        return epValorAcumEpAnt;
    }

    public void setEpValorAcumEpAnt(BigDecimal epValorAcumEpAnt) {
        this.epValorAcumEpAnt = epValorAcumEpAnt;
    }

    public String getEpValoradoEllipse() {
        return epValoradoEllipse;
    }

    public void setEpValoradoEllipse(String epValoradoEllipse) {
        this.epValoradoEllipse = epValoradoEllipse;
    }

    public String getEpAprobador5Up() {
        return epAprobador5Up;
    }

    public void setEpAprobador5Up(String epAprobador5Up) {
        this.epAprobador5Up = epAprobador5Up;
    }

    public String getShellName() {
        return shellName;
    }

    public void setShellName(String shellName) {
        this.shellName = shellName;
    }

    public String getCeSupplier() {
        return ceSupplier;
    }

    public void setCeSupplier(String ceSupplier) {
        this.ceSupplier = ceSupplier;
    }

    public String getEpProyecto() {
        return epProyecto;
    }

    public void setEpProyecto(String epProyecto) {
        this.epProyecto = epProyecto;
    }

    public BigDecimal getConPorcentajeRetencion() {
        return conPorcentajeRetencion;
    }

    public void setConPorcentajeRetencion(BigDecimal conPorcentajeRetencion) {
        this.conPorcentajeRetencion = conPorcentajeRetencion;
    }

    public String getEpAprobador1Up() {
        return epAprobador1Up;
    }

    public void setEpAprobador1Up(String epAprobador1Up) {
        this.epAprobador1Up = epAprobador1Up;
    }

    public BigDecimal getEpValorPresenteEp() {
        return epValorPresenteEp;
    }

    public void setEpValorPresenteEp(BigDecimal epValorPresenteEp) {
        this.epValorPresenteEp = epValorPresenteEp;
    }

    public String getEpContratoNum() {
        return epContratoNum;
    }

    public void setEpContratoNum(String epContratoNum) {
        this.epContratoNum = epContratoNum;
    }

    public String getEpAprobador4Dp() {
        return epAprobador4Dp;
    }

    public void setEpAprobador4Dp(String epAprobador4Dp) {
        this.epAprobador4Dp = epAprobador4Dp;
    }

    public BigDecimal getEpAnticipoAcum() {
        return epAnticipoAcum;
    }

    public void setEpAnticipoAcum(BigDecimal epAnticipoAcum) {
        this.epAnticipoAcum = epAnticipoAcum;
    }

    public BigDecimal getEpValorAnexoBono() {
        return epValorAnexoBono;
    }

    public void setEpValorAnexoBono(BigDecimal epValorAnexoBono) {
        this.epValorAnexoBono = epValorAnexoBono;
    }

    public String getCurrencyId() {
        return currencyId;
    }

    public void setCurrencyId(String currencyId) {
        this.currencyId = currencyId;
    }

    public String getEpDoc33() {
        return epDoc33;
    }

    public void setEpDoc33(String epDoc33) {
        this.epDoc33 = epDoc33;
    }
}
