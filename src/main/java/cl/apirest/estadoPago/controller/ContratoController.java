package cl.apirest.estadoPago.controller;

import cl.apirest.estadoPago.service.ContratoServiceEllipse;
import cl.apirest.estadoPago.service.UnifierBpService;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpHeaders;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/Contratos")
@Configuration
public class ContratoController {

    private static final Logger logger = LoggerFactory.getLogger(UnifierBpService.class);
    @Value("${unifier.base}")
    private String base;

    @Value("${unifier.bpName}")
    private String bp;

    @Value("${unifier.user}")
    private String user;

    @Value("${unifier.password}")
    private String password;

    @Value("${unifier.shell}")
    private String shell;

    private final ContratoServiceEllipse service;

    private final UnifierBpService serviceUni;

    @Autowired
    private UnifierBpService serviceUnifier ;

    // ObjectMapper para la conversión de JSON a POJO
    private final ObjectMapper objectMapper;


    public ContratoController(ContratoServiceEllipse service, UnifierBpService serviceUni) {
        this.service = service;
        this.serviceUni = serviceUni;
        this.objectMapper = new ObjectMapper();
    }

    @PostMapping("/escribirEllipse")
    public void index() {
        String recordNo = "";
        try {
            logger.info("=====  Inicio Integracion Contrato  (Unifier - Ellipse)===== ");
            logger.info("=====  Extraer Contrato de Unifier ===== ");

            // LLAMAR CONTRATOS DE UNIFIER
            String bearer = null;
            bearer = serviceUnifier.token(base, user, password);
            HttpHeaders headers = serviceUnifier.headers(bearer);

            // UNIFIER == LLAMA BP
            JsonNode apiResponseBP = serviceUnifier.obtenerRegistro(headers, bp);

            if (apiResponseBP != null) {
                JsonNode dataNode = apiResponseBP.get("data");
                if (dataNode.size() == 0) {
                    throw new Exception("Unifier no trae ningún registro");
                }
                if (dataNode != null && dataNode.isArray()) {
                    for (JsonNode registro : dataNode) {
                        recordNo = registro.get("record_no").asText();

                            try {
                                //contador de métodos que se han hecho correctamente.
                                int contMetodo = 0;

                                // POR CADA REGISTRO QUE VIENE EN DATA
                                String correlativo = service.createContractHeader(registro);
                                // Se le agrega correlativo a Unifier
                                serviceUnifier.updateUnifier(headers, recordNo, correlativo, "VALUATIONNUM_INTEG_TB50");
                                service.multipleModify(registro);
                                service.multipleModifyRefCodes(registro);
                                service.createPortMile(registro);
                                service.createElement(registro);
                                service.AsignarCuenta(registro);
                                service.crearCategoria(registro);
                                String id = service.crearDocumento(registro);
                                service.asociarDocumento(registro, id);
                                //Si es p1 o p3 se crea la o las boletas
                                service.boletas(registro);
                                service.enviarAprobacion(registro);
                                // UNIFIER == En caso de que salga bien, Se hace update a Unifier con que el status está completo
                                serviceUnifier.updateUnifier(headers, registro.get("record_no").asText(), "MIGRADO", "STATUS_INTEGRACION_TB250");

                                logger.info("Registro {} procesado exitosamente", recordNo);
                            } catch (Exception e) {
                                logger.info("Error de registro: " + e.getMessage());

                                //todo--> para volver a ejecutar método en caso de fallo de conexión o similar
                            }
                    }
                }
            }

        } catch (Exception e) {
            logger.info("Error con proceso  : "+e.getMessage());
            if(!recordNo.equalsIgnoreCase("")){
                logger.info("Error en el recordNo: "+recordNo);
            }
        }
    }

}