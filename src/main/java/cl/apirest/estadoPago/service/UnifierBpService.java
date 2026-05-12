package cl.apirest.estadoPago.service;

import cl.apirest.estadoPago.domain.TokenResponse;
import org.json.JSONObject;
import org.json.simple.JSONArray;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Configurable;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.jackson.autoconfigure.JacksonProperties;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;

import cl.apirest.estadoPago.domain.UnifierApiResponse;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

@Service
@Configurable
public class UnifierBpService {


    @Value("${unifier.base}")
    private String base;

    @Value("${unifier.bpName}")
    private String bp;


    @Value("${unifier.user}")
    private String user;

    @Value("${unifier.statusIntegracion}")
    private String statusIntegracion;

    @Value("${unifier.descripcionIntegracion}")
    private String descripcionIntegracion;

    @Value("${unifier.password}")
    private String password;

    @Value("${unifier.shell}")
    private String shell;

    @Value("${unifier.status}")
    private String status;

    private final RestTemplate restTemplate;
    private final ObjectMapper objectMapper;
    private static final Logger logger =
            LoggerFactory.getLogger(UnifierBpService.class);


    public UnifierBpService(ObjectMapper objectMapper) {
        this.restTemplate = new RestTemplate();
        this.objectMapper = objectMapper;
    }

    public HttpHeaders headers (String bearer){

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.add(HttpHeaders.AUTHORIZATION, "Bearer " + bearer);
        return headers;
    }


    public String token (String base , String user , String password ){

        String url = base + "/ws/rest/service/v1/login";

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBasicAuth(user, password);
        HttpEntity<Void> entity = new HttpEntity<>(headers);
        TokenResponse response =
                restTemplate.exchange(url, HttpMethod.GET, entity, TokenResponse.class).getBody();

        return response.getToken();

    }

    public JsonNode obtenerRegistro(HttpHeaders headers, String bp ) throws Exception{
        JsonNode response = null;
        boolean exitoTimeOut = false;
        while(!exitoTimeOut){
            try{
                UnifierApiResponse apiResponse = null;
                JSONObject requestBody = new JSONObject();
                requestBody.put("bpname", bp );

                JSONObject filterData = new JSONObject();
                JSONArray arrayFilter = new JSONArray();
                // objeto de filtro
                JSONObject filterObject = new JSONObject();
                //array de filtro
                JSONObject filterdata = new JSONObject();
                JSONObject filterdata2 = new JSONObject();

                filterData.put("field", "STATUS_INTEGRACION_TB250");
                filterData.put("condition_type", "eq");
                filterData.put("value", statusIntegracion);

                filterdata2.put("field", "status");
                filterdata2.put("condition_type", "eq");
                filterdata2.put("value", status);
                arrayFilter.add(filterData);
                arrayFilter.add(filterdata2);
                filterObject.put("filter" , arrayFilter);
                requestBody.put("filter_criteria", filterObject );

                HttpEntity<String> entity = new HttpEntity<>(requestBody.toString(), headers);

                // User confirmed URL includes ETA-0004 and method is POST
                String urls = base+"/ws/rest/service/v1/bp/records/"+shell;

                ResponseEntity<String> responseEntity =
                        restTemplate.exchange(urls, HttpMethod.POST, entity, String.class);

                ObjectMapper mapper = new ObjectMapper();
                response = mapper.readTree(responseEntity.getBody());
                System.out.println(".");
                exitoTimeOut = true;
            }catch (Exception e){
                if (esErrorTimeout(e)) {
                    logger.info("Error de conexión/timeout detectado. Esperando 5 minutos antes del siguiente intento...");
                    Thread.sleep(300000);
                } else {
                    logger.info("Error de ejecución : " + e);
                    throw e;
                }
            }
        }
        return response;

    }

    public JsonNode obtenerBpyAttachment(HttpHeaders headers, String bp, String recordNo) {

        try {
            String inputJson = String.format(
                    "{\"bpname\":\"%s\",\"record_no\":\"%s\",\"lineitem\":\"yes\",\"lineitem_file\":\"yes\",\"general_comments\":\"yes\",\"attach_all_publications\":\"yes\"}",
                    bp, recordNo
            );

            URI uri = UriComponentsBuilder
                    .fromUriString(base + "/ws/rest/service/v1/bp/record/file/"+shell)
                    .queryParam("input", inputJson)
                    .build(false)
                    .toUri();

            HttpEntity<Void> entity = new HttpEntity<>(headers);

            ResponseEntity<String> responseEntity =
                    restTemplate.exchange(uri, HttpMethod.GET, entity, String.class);

            ObjectMapper mapper = new ObjectMapper();
            return mapper.readTree(responseEntity.getBody());

        } catch (Exception e) {
            logger.error("Error en BP {}: {}", bp, e.getMessage(), e);
            throw new RuntimeException("Error llamando a Unifier BP File", e);
        }
    }

    // OBTIENE VALOR DEL CAMPO TIPO VOUCHER DE UNIFIER
    public JsonNode obtenerSourceBp(HttpHeaders headers) {

        try {
            String inputJson = String.format(
                    "{\"name\":\"SPD Tipo Voucher\",\"data_source\":\"\"}"
            );

            URI uri = UriComponentsBuilder
                    .fromUriString(base + "/ws/rest/service/v1/ds/data-def?type=Basic&")
                    .queryParam("filter",inputJson)
                    .build(false)
                    .toUri();

            HttpEntity<Void> entity = new HttpEntity<>(headers);

            ResponseEntity<String> responseEntity =
                    restTemplate.exchange(uri, HttpMethod.GET, entity, String.class);

            ObjectMapper mapper = new ObjectMapper();
            JsonNode response = mapper.readTree(responseEntity.getBody());
            String valor = response.get("data").get(0).get("data_set").get(0).get("value").asText();


            System.out.println(response.get("data").get(0).get("data_set").get(0).get("value"));
            return mapper.readTree(responseEntity.getBody());


        } catch (Exception e) {
            logger.error("Error en BP {}: {}", bp, e.getMessage(), e);
            throw new RuntimeException("Error llamando a Unifier BP File", e);
        }
    }

    public JsonNode updateUnifier (HttpHeaders headers, String recordNo,String info,String campo) throws Exception {
        boolean exitoTimeOut = false;
        JsonNode response = null;

        while(!exitoTimeOut){
            try{
                JSONObject objetoOptions = new JSONObject();
                JSONObject u = new JSONObject();
                objetoOptions.put("bpname", bp);

                u.put(  campo ,info);
                u.put(  "record_no" ,recordNo);

                JSONArray arrayData = new JSONArray();
                arrayData.add(u);

                JSONObject body = new JSONObject();
                body.put("data", arrayData);
                body.put("options", objetoOptions);

                HttpEntity<String> entity = new HttpEntity<>(body.toString(), headers);
                String url = base  + "/ws/rest/service/v1/bp/record/"+shell;

                ResponseEntity<String> responseEntity =
                        restTemplate.exchange(url,HttpMethod.PUT,entity,String.class);
                ObjectMapper mapper = new ObjectMapper();
                JsonNode node = mapper.readTree(responseEntity.getBody());

                response = node.get("message");

                logger.info("===== Respuesta Actualizar Usuario   ===== " );

                logger.info(String.valueOf(response));
                exitoTimeOut = true;
            }catch (Exception e){
                if (esErrorTimeout(e)) {
                    logger.info("Error de conexión/timeout detectado. Esperando 5 minutos antes del siguiente intento...");
                    Thread.sleep(300000);
                } else {
                    logger.info("Error de ejecución : " + e);
                    throw e;
                }
            }
        }
        return response ;
    }

     /*
    ##############################
                 UTIL
    ##############################
     */

    private boolean esErrorTimeout(Exception e) {
        String mensaje = e.getMessage();
        if (mensaje == null) return false;

        String mensajeLower = mensaje.toLowerCase();

        // Lista de patrones a detectar
        boolean esTimeout =
                mensajeLower.contains("timeout") ||
                        mensajeLower.contains("connection timed out") ||
                        mensajeLower.contains("connection reset") ||
                        mensajeLower.contains("socketexception") ||
                        mensajeLower.contains("clientabortexception") ||
                        mensajeLower.contains("soapfault") ||
                        mensajeLower.contains("message send failed") ||
                        mensajeLower.contains("connection refused") ||
                        mensajeLower.contains("read timed out") ||
                        mensajeLower.contains("connect timed out") ||
                        mensaje.contains("org.apache.http.conn.HttpHostConnectException") ||
                        mensaje.contains("java.net.SocketException") ||
                        mensaje.contains("java.io.IOException") ||
                        mensaje.contains("org.apache.cxf.binding.soap.SoapFault") ||
                        mensaje.contains("javax.xml.soap.SOAPException");

        return esTimeout;
    }




}