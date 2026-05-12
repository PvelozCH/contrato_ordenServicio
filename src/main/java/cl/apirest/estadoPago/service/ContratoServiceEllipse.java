package cl.apirest.estadoPago.service;

import cl.apirest.estadoPago.domain.ellipseAprobacion.ApproveRequest;
import cl.apirest.estadoPago.domain.ellipseAprobacion.ApproveRequestParameters;
import cl.apirest.estadoPago.domain.ellipseAprobacion.ContextApprove;
import cl.apirest.estadoPago.domain.ellipseAprobacion.RunAsAprobacion;
import cl.apirest.estadoPago.domain.ellipseAsociarRespaldo.ContextLinkDoc;
import cl.apirest.estadoPago.domain.ellipseAsociarRespaldo.LinkDocRequest;
import cl.apirest.estadoPago.domain.ellipseAsociarRespaldo.LinkDocServiceDTO;
import cl.apirest.estadoPago.domain.ellipseAsociarRespaldo.RunAsLinkDoc;
import cl.apirest.estadoPago.domain.ellipseBoletas.SecuritiesCreateRequest;
import cl.apirest.estadoPago.domain.ellipseBoletas.SecuritiesCreateRequestDTO;
import cl.apirest.estadoPago.domain.ellipseBoletas.SecuritiesRequestParameters;
import cl.apirest.estadoPago.domain.ellipseCategoria.CategoriaRequestParameters;
import cl.apirest.estadoPago.domain.ellipseCategoria.Category;
import cl.apirest.estadoPago.domain.ellipseCategoria.ContextCategory;
import cl.apirest.estadoPago.domain.ellipseCategoria.RunAsCategoria;
import cl.apirest.estadoPago.domain.ellipseCuenta.CuentaContexto;
import cl.apirest.estadoPago.domain.ellipseCuenta.CuentaRequestParameters;
import cl.apirest.estadoPago.domain.ellipseCuenta.EllipseCuenta;
import cl.apirest.estadoPago.domain.ellipseCuenta.RunAsCuenta;
import cl.apirest.estadoPago.domain.ellipseDocument.ContextDoc;
import cl.apirest.estadoPago.domain.ellipseDocument.CreateDocument;
import cl.apirest.estadoPago.domain.ellipseDocument.RequestParametersDoc;
import cl.apirest.estadoPago.domain.ellipseDocument.RunAsDoc;
import cl.apirest.estadoPago.domain.ellipseElement.ContextElement;
import cl.apirest.estadoPago.domain.ellipseElement.ContextRequestParameters;
import cl.apirest.estadoPago.domain.ellipseElement.EllipseElement;
import cl.apirest.estadoPago.domain.ellipseElement.RunAsElement;
import cl.apirest.estadoPago.domain.ellipseMultipleMod.*;
import cl.apirest.estadoPago.domain.ellipsePortMile.ContextPortMile;
import cl.apirest.estadoPago.domain.ellipsePortMile.CreatePortMile;
import cl.apirest.estadoPago.domain.ellipsePortMile.RequestParametersPortMile;
import cl.apirest.estadoPago.domain.ellipseHeader.ContextVal;
import cl.apirest.estadoPago.domain.ellipseHeader.RunAsVal;
import cl.apirest.estadoPago.domain.ellipseHeader.ContractCreateRequest;
import cl.apirest.estadoPago.domain.ellipseHeader.ContractRequestParameters;
import cl.apirest.estadoPago.domain.ellipsePortMile.RunAsPortMile;
import cl.apirest.estadoPago.domain.ellipseRefCode.ContextRefCodes;
import cl.apirest.estadoPago.domain.ellipseRefCode.RefCodesRequestParameters;
import cl.apirest.estadoPago.domain.ellipseRefCode.RefCodesServiceModifyRequestDTO;
import cl.apirest.estadoPago.domain.ellipseRefCode.RunAsRefCodes;
import com.fasterxml.jackson.databind.JsonNode;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.Marshaller;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.jackson.autoconfigure.JacksonProperties;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.io.StringWriter;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import javax.net.ssl.*;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;

@Service
// ### ESCRIBIR Estados de Pago EN Ellipse
public class ContratoServiceEllipse {

    @Value("${ellipse.user}")
    private String user;

    @Value("${ellipse.pass}")
    private String password;

    private static final Logger logger = LoggerFactory.getLogger(ContratoServiceEllipse.class);
    private final RestTemplate restTemplate = new RestTemplate();
    private final String EllipseUrl = "https://tst-n02-col.ellipsehosting.com/ews/services/";

    // HEADER CONTRATO
    public String createContractHeader(JsonNode registro) throws Exception{
        boolean exitoTimeOut = false;
        String contractNo = "";

        while(!exitoTimeOut){
            try{
                String urlMethod = "ContractService";

                // Campo correlativo que devuelve método
                String correlativo = "";



                // POSITION Y USER EN DURO PARA HACER PRUEBAS CON ARNALDO

                // RunAs
                RunAsVal runAs = new RunAsVal();
                runAs.setDistrict("COLL");
                runAs.setPosition(registro.path("CON_POSITION_ID_TX255").asText(null));
                runAs.setUser(registro.path("CON_SIGNON_TX255").asText(null));
                //runAs.setPosition("ADMELLIPSE");
                //runAs.setUser("RFCAMPOS");



                // Context
                ContextVal context = new ContextVal();
                context.setDistrict("COLL");
                context.setPosition(registro.path("CON_POSITION_ID_TX255").asText(null));
                //context.setPosition("ADMELLIPSE");
                context.setRunAs(runAs);

                // Request Parameters
                ContractRequestParameters params = new ContractRequestParameters();
                params.setLoAcceptanceDate(convertirFecha(registro.path("CON_LOA_DP").asText(null)));
                params.setAuthorisedBy(registro.path("EP_AUTORIZADO_ELLIPSE_PKBP").asText(null));
                params.setAuthorisedDate(convertirFecha(registro.path("CON_AUTORIZADO_DP").asText(null)));
                params.setAuthorityRef("REFAUT");
                params.setContractBaseDate(convertirFecha(registro.path("CON_FECHA_INICIO_DATE").asText(null)));
                params.setContractDesc(registro.path("LP_DESCRIPCION_TX4000").asText(null)); //duda Arnaldo
                params.setCondOfContract(registro.path("CON_Cond_TB120").asText(null));
                params.setContractLocation(registro.path("CON_UBICACIONCONT_SPD").asText(null));
                params.setContractNo(registro.path("EP_CONTRATONUM_TB16").asText(null));
                params.setCurrencyType(getCurrencyValue(registro.path("CON_MONEDAPAGO_SPD").asText(null))); // duda Arnaldo
                params.setDistrictCode("COLL");
                params.setProject(registro.get("_bp_lineitems").get(0).path("CON_SFI_SPD").asText(null));
                params.setRequestedBy(registro.path("EP_USUARIO_CREACION_PKBP").asText(null)); // duda Arnaldo
                params.setRespCode1("01");
                params.setRespEmployee3(registro.path("EP_AUTORIZADO_ELLIPSE_PKBP").asText(null)); //duda Arnaldo
                params.setStatus384("10");
                params.setSupplier(registro.path("CE_SUPPLIER_TB16").asText(null));

                // Root val:create
                ContractCreateRequest request = new ContractCreateRequest();
                request.setContext(context);
                request.setRequestParameters(params);


                JAXBContext jaxbContext = JAXBContext.newInstance(ContractCreateRequest.class);
                Marshaller marshaller = jaxbContext.createMarshaller();
                marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, false);
                marshaller.setProperty(Marshaller.JAXB_FRAGMENT, true);

                StringWriter writer = new StringWriter();
                marshaller.marshal(request, writer);

                String valCreateXml = writer.toString();

                String soapEnvelope = """
            <soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                              xmlns:con="http://contract.ellipse.enterpriseservice.mincom.com"
                                  xmlns:con1="http://connectivity.service.ews.mincom.com"
                                  xmlns:ell="http://ellipse.enterpriseservice.mincom.com"
                                  xmlns:att="http://attribute.ellipse.mincom.com"
                                  xmlns:wsse="http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-secext-1.0.xsd"
                             xmlns:wsu="http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-utility-1.0.xsd">
            
               <soapenv:Header>
                  <wsse:Security>
                     <wsse:UsernameToken>
                        <wsse:Username>%s</wsse:Username>
                        <wsse:Password
                        Type="http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-username-token-profile-1.0#PasswordText">
                           %s
                        </wsse:Password>
                     </wsse:UsernameToken>
                  </wsse:Security>
               </soapenv:Header>
            
               <soapenv:Body>
                  %s
               </soapenv:Body>
            
            </soapenv:Envelope>
            """.formatted(user, password, valCreateXml);

                byte[] body = soapEnvelope.getBytes(StandardCharsets.UTF_8);

                System.out.println("SOAP Request:\n" + soapEnvelope);

                HttpHeaders headers = new HttpHeaders();
                headers.setContentType(MediaType.TEXT_XML);

                HttpEntity<byte[]> entity = new HttpEntity<>(body, headers);

                // INICIO SKIP SSL
                TrustManager[] trustAllCerts = new TrustManager[]{
                        new X509TrustManager() {
                            public X509Certificate[] getAcceptedIssuers() { return new X509Certificate[0]; }
                            public void checkClientTrusted(X509Certificate[] certs, String authType) {}
                            public void checkServerTrusted(X509Certificate[] certs, String authType) {}
                        }
                };

                SSLContext sslContext = SSLContext.getInstance("TLS");
                sslContext.init(null, trustAllCerts, new SecureRandom());

                HttpsURLConnection.setDefaultSSLSocketFactory(sslContext.getSocketFactory());
                HttpsURLConnection.setDefaultHostnameVerifier((hostname, session) -> true);
                // FIN SKIP SSL


                RestTemplate restTemplate = new RestTemplate();

                ResponseEntity<String> response = restTemplate.exchange(
                        EllipseUrl+urlMethod,
                        HttpMethod.POST,
                        entity,
                        String.class
                );
                System.out.println("Response status: " + response.getStatusCode());
                System.out.println("Response body:\n" + response.getBody());
                // CAMPO QUE DEBE TRAER PARA USARSE -- CAMBIAR.
                contractNo = response.getBody().split("<ns1:contractNo>")[1].split("</ns1:contractNo>")[0];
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

        return contractNo;
    }

    public void createPortMile(JsonNode registro) throws Exception{
        boolean exitoTimeOut = false;

        while(!exitoTimeOut){
            try{
                String urlMethod = "ContractItemService";

                //RunAs
                RunAsPortMile runAs = new RunAsPortMile();
                runAs.setPosition(registro.path("CON_POSITION_ID_TX255").asText(null));
                runAs.setUser(registro.path("CON_SIGNON_TX255").asText(null));
                //runAs.setPosition("ADMELLIPSE");
                //runAs.setUser("RFCAMPOS");

                // Context
                ContextPortMile context = new ContextPortMile();
                context.setDistrict("COLL");
                context.setPosition(registro.path("CON_POSITION_ID_TX255").asText(null));
                //context.setPosition("ADMELLIPSE");
                context.setRunAs(runAs);

                // Request Parameters
                RequestParametersPortMile params = new RequestParametersPortMile();
                params.setContractNo(registro.path("EP_CONTRATONUM_TB16").asText(null));
                params.setItemType("P");
                params.setOrigCompDt("20261231");
                params.setOrigStartDt(convertirFecha(registro.path("CON_FECHA_INICIO_DATE").asText(null))); //duda Arnaldo
                params.setPortion("001");
                params.setPortionDescription("Posicion Unifier");
                params.setStatus385("10");

                // Root
                CreatePortMile request = new CreatePortMile();
                request.setContext(context);
                request.setRequestParameters(params);


                JAXBContext jaxbContext = JAXBContext.newInstance(CreatePortMile.class);
                Marshaller marshaller = jaxbContext.createMarshaller();
                marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, false);
                marshaller.setProperty(Marshaller.JAXB_FRAGMENT, true);

                StringWriter writer = new StringWriter();
                marshaller.marshal(request, writer);

                String valCreateXml = writer.toString();

                String soapEnvelope = """
            <soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                             xmlns:con="http://contractitem.ellipse.enterpriseservice.mincom.com"
                                 xmlns:con1="http://connectivity.service.ews.mincom.com"
                                 xmlns:ell="http://ellipse.enterpriseservice.mincom.com"
                                 xmlns:att="http://attribute.ellipse.mincom.com"
                             xmlns:wsse="http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-secext-1.0.xsd"
                             xmlns:wsu="http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-utility-1.0.xsd">
            
               <soapenv:Header>
                  <wsse:Security>
                     <wsse:UsernameToken>
                        <wsse:Username>%s</wsse:Username>
                        <wsse:Password
                        Type="http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-username-token-profile-1.0#PasswordText">
                           %s
                        </wsse:Password>
                     </wsse:UsernameToken>
                  </wsse:Security>
               </soapenv:Header>
            
               <soapenv:Body>
                  %s
               </soapenv:Body>
            
            </soapenv:Envelope>
            """.formatted(user, password, valCreateXml);

                byte[] body = soapEnvelope.getBytes(StandardCharsets.UTF_8);

                System.out.println("SOAP Request:\n" + soapEnvelope);


                HttpHeaders headers = new HttpHeaders();
                headers.setContentType(MediaType.TEXT_XML);

                HttpEntity<byte[]> entity = new HttpEntity<>(body, headers);

                // INICIO SKIP SSL
                TrustManager[] trustAllCerts = new TrustManager[]{
                        new X509TrustManager() {
                            public X509Certificate[] getAcceptedIssuers() { return new X509Certificate[0]; }
                            public void checkClientTrusted(X509Certificate[] certs, String authType) {}
                            public void checkServerTrusted(X509Certificate[] certs, String authType) {}
                        }
                };

                SSLContext sslContext = SSLContext.getInstance("TLS");
                sslContext.init(null, trustAllCerts, new SecureRandom());
                HttpsURLConnection.setDefaultSSLSocketFactory(sslContext.getSocketFactory());
                HttpsURLConnection.setDefaultHostnameVerifier((hostname, session) -> true);
                // FIN SKIP SSL
                RestTemplate restTemplate = new RestTemplate();
                ResponseEntity<String> response = restTemplate.exchange(
                        EllipseUrl+urlMethod,
                        HttpMethod.POST,
                        entity,
                        String.class
                );

                System.out.println("Response status: " + response.getStatusCode());
                System.out.println("Response body:\n" + response.getBody());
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

    }

    public void createElement(JsonNode registro) throws Exception{
        boolean exitoTimeOut = false;

        while(!exitoTimeOut){
            try{
                String urlMethod = "ContractItemService";

                //RunAs
                RunAsElement runAs = new RunAsElement();
                runAs.setPosition(registro.path("CON_POSITION_ID_TX255").asText(null));
                runAs.setUser(registro.path("CON_SIGNON_TX255").asText(null));
                //runAs.setPosition("ADMELLIPSE");
                //runAs.setUser("RFCAMPOS");

                // Context
                ContextElement context = new ContextElement();
                context.setDistrict("COLL");
                context.setPosition(registro.path("CON_POSITION_ID_TX255").asText(null));
                //context.setPosition("ADMELLIPSE");
                context.setRunAs(runAs);

                // Request Parameters
                ContextRequestParameters params = new ContextRequestParameters();
                params.setContractNo(registro.path("EP_CONTRATONUM_TB16").asText(null));
                params.setElementCode("0100");
                params.setElementDescription("Elemento Unifier");
                params.setElementLongDesc("DESCRIPCION EXTENDIDA");
                params.setPortion("1");

                // Root
                EllipseElement request = new EllipseElement();
                request.setContext(context);
                request.setRequestParameters(params);


                JAXBContext jaxbContext = JAXBContext.newInstance(EllipseElement.class);
                Marshaller marshaller = jaxbContext.createMarshaller();
                marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, false);
                marshaller.setProperty(Marshaller.JAXB_FRAGMENT, true);

                StringWriter writer = new StringWriter();
                marshaller.marshal(request, writer);

                String valCreateXml = writer.toString();

                String soapEnvelope = """
            <soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                             xmlns:con="http://contractitem.ellipse.enterpriseservice.mincom.com"
                                 xmlns:con1="http://connectivity.service.ews.mincom.com"
                                 xmlns:ell="http://ellipse.enterpriseservice.mincom.com"
                                 xmlns:att="http://attribute.ellipse.mincom.com"
                             xmlns:wsse="http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-secext-1.0.xsd"
                             xmlns:wsu="http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-utility-1.0.xsd">
            
               <soapenv:Header>
                  <wsse:Security>
                     <wsse:UsernameToken>
                        <wsse:Username>%s</wsse:Username>
                        <wsse:Password
                        Type="http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-username-token-profile-1.0#PasswordText">
                           %s
                        </wsse:Password>
                     </wsse:UsernameToken>
                  </wsse:Security>
               </soapenv:Header>
            
               <soapenv:Body>
                  %s
               </soapenv:Body>
            
            </soapenv:Envelope>
            """.formatted(user, password, valCreateXml);

                byte[] body = soapEnvelope.getBytes(StandardCharsets.UTF_8);

                System.out.println("SOAP Request:\n" + soapEnvelope);


                HttpHeaders headers = new HttpHeaders();
                headers.setContentType(MediaType.TEXT_XML);

                HttpEntity<byte[]> entity = new HttpEntity<>(body, headers);

                // INICIO SKIP SSL
                TrustManager[] trustAllCerts = new TrustManager[]{
                        new X509TrustManager() {
                            public X509Certificate[] getAcceptedIssuers() { return new X509Certificate[0]; }
                            public void checkClientTrusted(X509Certificate[] certs, String authType) {}
                            public void checkServerTrusted(X509Certificate[] certs, String authType) {}
                        }
                };

                SSLContext sslContext = SSLContext.getInstance("TLS");
                sslContext.init(null, trustAllCerts, new SecureRandom());

                HttpsURLConnection.setDefaultSSLSocketFactory(sslContext.getSocketFactory());
                HttpsURLConnection.setDefaultHostnameVerifier((hostname, session) -> true);
                // FIN SKIP SSL


                RestTemplate restTemplate = new RestTemplate();

                ResponseEntity<String> response = restTemplate.exchange(
                        EllipseUrl+urlMethod,
                        HttpMethod.POST,
                        entity,
                        String.class
                );

                System.out.println("Response status: " + response.getStatusCode());
                System.out.println("Response body:\n" + response.getBody());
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

    }

    public void AsignarCuenta(JsonNode registro) throws Exception{
        boolean exitoTimeOut = false;

        while(!exitoTimeOut){
            try{
                String urlMethod = "ContractCostingService";

                //RunAs
                RunAsCuenta runAs = new RunAsCuenta();
                runAs.setPosition(registro.path("CON_POSITION_ID_TX255").asText(null));
                runAs.setUser(registro.path("CON_SIGNON_TX255").asText(null));
                //runAs.setDistrict("COLL");
                //runAs.setPosition("ADMELLIPSE");


                // Context
                CuentaContexto context = new CuentaContexto();
                context.setDistrict("COLL");
                context.setPosition(registro.path("CON_POSITION_ID_TX255").asText(null));
                //context.setPosition("ADMELLIPSE");
                context.setRunAs(runAs);

                // Request Parameters
                CuentaRequestParameters params = new CuentaRequestParameters();
                params.setContractNo(registro.path("EP_CONTRATONUM_TB16").asText(null));
                params.setPortion("01");
                params.setElement("01");
                params.setAllocationDistrict("COLL");
                params.setProject(getProjectValue(registro.get("_bp_lineitems").get(0).path("CON_SFI_SPD").asText(null)));
                params.setAccountCode("999999995501/ACES1LB01");
                params.setAllocatedPercent("100");
                params.setCostingInd("E");

                // Root
                EllipseCuenta request = new EllipseCuenta();
                request.setContext(context);
                request.setRequestParameters(params);

                JAXBContext jaxbContext = JAXBContext.newInstance(EllipseCuenta.class);
                Marshaller marshaller = jaxbContext.createMarshaller();
                marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, false);
                marshaller.setProperty(Marshaller.JAXB_FRAGMENT, true);

                StringWriter writer = new StringWriter();
                marshaller.marshal(request, writer);

                String valCreateXml = writer.toString();

                String soapEnvelope = """
            <soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                             xmlns:con="http://contractcosting.ellipse.enterpriseservice.mincom.com"
                                 xmlns:con1="http://connectivity.service.ews.mincom.com"
                                 xmlns:ell="http://ellipse.enterpriseservice.mincom.com"
                                 xmlns:att="http://attribute.ellipse.mincom.com"
                                 xmlns:dto="http://dto.dependant.ellipse.enterpriseservice.mincom.com"
                             xmlns:wsse="http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-secext-1.0.xsd"
                             xmlns:wsu="http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-utility-1.0.xsd">
            
               <soapenv:Header>
                  <wsse:Security>
                     <wsse:UsernameToken>
                        <wsse:Username>%s</wsse:Username>
                        <wsse:Password
                        Type="http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-username-token-profile-1.0#PasswordText">
                           %s
                        </wsse:Password>
                     </wsse:UsernameToken>
                  </wsse:Security>
               </soapenv:Header>
            
               <soapenv:Body>
                  %s
               </soapenv:Body>
            
            </soapenv:Envelope>
            """.formatted(user, password, valCreateXml);

                byte[] body = soapEnvelope.getBytes(StandardCharsets.UTF_8);

                System.out.println("SOAP Request:\n" + soapEnvelope);


                HttpHeaders headers = new HttpHeaders();
                headers.setContentType(MediaType.TEXT_XML);

                HttpEntity<byte[]> entity = new HttpEntity<>(body, headers);

                // INICIO SKIP SSL
                TrustManager[] trustAllCerts = new TrustManager[]{
                        new X509TrustManager() {
                            public X509Certificate[] getAcceptedIssuers() { return new X509Certificate[0]; }
                            public void checkClientTrusted(X509Certificate[] certs, String authType) {}
                            public void checkServerTrusted(X509Certificate[] certs, String authType) {}
                        }
                };

                SSLContext sslContext = SSLContext.getInstance("TLS");
                sslContext.init(null, trustAllCerts, new SecureRandom());

                HttpsURLConnection.setDefaultSSLSocketFactory(sslContext.getSocketFactory());
                HttpsURLConnection.setDefaultHostnameVerifier((hostname, session) -> true);
                // FIN SKIP SSL
                RestTemplate restTemplate = new RestTemplate();
                ResponseEntity<String> response = restTemplate.exchange(
                        EllipseUrl+urlMethod,
                        HttpMethod.POST,
                        entity,
                        String.class
                );

                System.out.println("Response status: " + response.getStatusCode());
                System.out.println("Response body:\n" + response.getBody());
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
    }

    public void crearCategoria(JsonNode registro) throws Exception{
        boolean exitoTimeOut = false;

        while(!exitoTimeOut){
            try{
                String urlMethod = "ContractItemService";
                int totalAmount = 0;

                // SUMA DE TODOS LOS AMOUNTS DE LAS LINEAS
                JsonNode lineas = registro.path("_bp_lineitems");

                if (lineas.isArray()) {
                    for (JsonNode linea : lineas) {
                        int amount = linea.path("amount").asInt(0);
                        totalAmount += amount;
                    }
                }
                String totalAmountStr = String.valueOf(totalAmount);

                //RunAs
                RunAsCategoria runAs = new RunAsCategoria();
                runAs.setPosition(registro.path("CON_POSITION_ID_TX255").asText(null));
                runAs.setUser(registro.path("CON_SIGNON_TX255").asText(null));
                //runAs.setDistrict("COLL");
                //runAs.setPosition("ADMELLIPSE");


                // Context
                ContextCategory context = new ContextCategory();
                context.setDistrict("COLL");
                context.setPosition(registro.path("CON_POSITION_ID_TX255").asText(null));
                //context.setPosition("ADMELLIPSE");
                context.setRunAs(runAs);

                // Request Parameters
                CategoriaRequestParameters params = new CategoriaRequestParameters();
                params.setCategBasePrice(totalAmountStr);
                params.setCategCommitInd("Y");
                params.setCategoryCode("CAT2");
                params.setCategoryDescription("Categoria Unifier");
                params.setContractNo(registro.path("EP_CONTRATONUM_TB16").asText(null));
                params.setElement("1");
                params.setPortion("1");
                // Root
                Category request = new Category();
                request.setContext(context);
                request.setRequestParameters(params);


                JAXBContext jaxbContext = JAXBContext.newInstance(Category.class);
                Marshaller marshaller = jaxbContext.createMarshaller();
                marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, false);
                marshaller.setProperty(Marshaller.JAXB_FRAGMENT, true);

                StringWriter writer = new StringWriter();
                marshaller.marshal(request, writer);

                String valCreateXml = writer.toString();

                String soapEnvelope = """
            <soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                              xmlns:con="http://contractitem.ellipse.enterpriseservice.mincom.com"
                                              xmlns:con1="http://connectivity.service.ews.mincom.com"
                                              xmlns:ell="http://ellipse.enterpriseservice.mincom.com"
                                              xmlns:att="http://attribute.ellipse.mincom.com"
                              xmlns:wsse="http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-secext-1.0.xsd"
                 xmlns:wsu="http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-utility-1.0.xsd">
            
               <soapenv:Header>
                  <wsse:Security>
                     <wsse:UsernameToken>
                        <wsse:Username>%s</wsse:Username>
                        <wsse:Password
                        Type="http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-username-token-profile-1.0#PasswordText">
                           %s
                        </wsse:Password>
                     </wsse:UsernameToken>
                  </wsse:Security>
               </soapenv:Header>
            
               <soapenv:Body>
                  %s
               </soapenv:Body>
            
            </soapenv:Envelope>
""".formatted(user, password, valCreateXml);

                byte[] body = soapEnvelope.getBytes(StandardCharsets.UTF_8);

                System.out.println("SOAP Request:\n" + soapEnvelope);


                HttpHeaders headers = new HttpHeaders();
                headers.setContentType(MediaType.TEXT_XML);

                HttpEntity<byte[]> entity = new HttpEntity<>(body, headers);

                // INICIO SKIP SSL
                TrustManager[] trustAllCerts = new TrustManager[]{
                        new X509TrustManager() {
                            public X509Certificate[] getAcceptedIssuers() { return new X509Certificate[0]; }
                            public void checkClientTrusted(X509Certificate[] certs, String authType) {}
                            public void checkServerTrusted(X509Certificate[] certs, String authType) {}
                        }
                };

                SSLContext sslContext = SSLContext.getInstance("TLS");
                sslContext.init(null, trustAllCerts, new SecureRandom());

                HttpsURLConnection.setDefaultSSLSocketFactory(sslContext.getSocketFactory());
                HttpsURLConnection.setDefaultHostnameVerifier((hostname, session) -> true);
                // FIN SKIP SSL


                RestTemplate restTemplate = new RestTemplate();

                ResponseEntity<String> response = restTemplate.exchange(
                        EllipseUrl+urlMethod,
                        HttpMethod.POST,
                        entity,
                        String.class
                );

                System.out.println("Response status: " + response.getStatusCode());
                System.out.println("Response body:\n" + response.getBody());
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
    }

    public String crearDocumento(JsonNode registro) throws Exception{
        boolean exitoTimeOut = false;
        String documentNo = "";

        while(!exitoTimeOut){
            try{
                String urlMethod = "DocumentService";

                // RunAs
                RunAsDoc runAs = new RunAsDoc();
                runAs.setDistrict("COLL");
                runAs.setPosition(registro.path("CON_POSITION_ID_TX255").asText(null));
                runAs.setUser(registro.path("CON_SIGNON_TX255").asText(null));
                //runAs.setPosition("ADMELLIPSE");
                //runAs.setUser("RFCAMPOS");

                // Context
                ContextDoc context = new ContextDoc();
                context.setDistrict("COLL");
                context.setPosition(registro.path("CON_POSITION_ID_TX255").asText(null));
                //context.setPosition("ADMELLIPSE");
                context.setRunAs(runAs);

                // Request Parameters
                RequestParametersDoc params = new RequestParametersDoc();
                params.setDocumentName1("RESPALDO1");
                params.setDocumentName2("LINEA 2...");
                params.setDocumentRef("[Espacio]");
                params.setDocumentType("DO");
                params.setElecRef("WWW.GOOGLE.CL");
                params.setElecType("HTML");

                // Root
                CreateDocument request = new CreateDocument();
                request.setContext(context);
                request.setRequestParameters(params);


                JAXBContext jaxbContext = JAXBContext.newInstance(CreateDocument.class);
                Marshaller marshaller = jaxbContext.createMarshaller();
                marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, false);
                marshaller.setProperty(Marshaller.JAXB_FRAGMENT, true);

                StringWriter writer = new StringWriter();
                marshaller.marshal(request, writer);

                String valCreateXml = writer.toString();

                String soapEnvelope = """
            <soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                              xmlns:doc="http://document.ellipse.enterpriseservice.mincom.com"
                                  xmlns:con="http://connectivity.service.ews.mincom.com"
                                  xmlns:ell="http://ellipse.enterpriseservice.mincom.com"
                                  xmlns:att="http://attribute.ellipse.mincom.com"
                             xmlns:wsse="http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-secext-1.0.xsd"
                 xmlns:wsu="http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-utility-1.0.xsd">
            
               <soapenv:Header>
                  <wsse:Security>
                     <wsse:UsernameToken>
                        <wsse:Username>%s</wsse:Username>
                        <wsse:Password
                        Type="http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-username-token-profile-1.0#PasswordText">
                           %s
                        </wsse:Password>
                     </wsse:UsernameToken>
                  </wsse:Security>
               </soapenv:Header>
            
               <soapenv:Body>
                  %s
               </soapenv:Body>
            
            </soapenv:Envelope>
            """.formatted(user, password, valCreateXml);

                byte[] body = soapEnvelope.getBytes(StandardCharsets.UTF_8);

                System.out.println("SOAP Request:\n" + soapEnvelope);


                HttpHeaders headers = new HttpHeaders();
                headers.setContentType(MediaType.TEXT_XML);

                HttpEntity<byte[]> entity = new HttpEntity<>(body, headers);

                // INICIO SKIP SSL
                TrustManager[] trustAllCerts = new TrustManager[]{
                        new X509TrustManager() {
                            public X509Certificate[] getAcceptedIssuers() { return new X509Certificate[0]; }
                            public void checkClientTrusted(X509Certificate[] certs, String authType) {}
                            public void checkServerTrusted(X509Certificate[] certs, String authType) {}
                        }
                };

                SSLContext sslContext = SSLContext.getInstance("TLS");
                sslContext.init(null, trustAllCerts, new SecureRandom());

                HttpsURLConnection.setDefaultSSLSocketFactory(sslContext.getSocketFactory());
                HttpsURLConnection.setDefaultHostnameVerifier((hostname, session) -> true);
                // FIN SKIP SSL


                RestTemplate restTemplate = new RestTemplate();

                ResponseEntity<String> response = restTemplate.exchange(
                        EllipseUrl+urlMethod,
                        HttpMethod.POST,
                        entity,
                        String.class
                );

                System.out.println("Response status: " + response.getStatusCode());
                System.out.println("Response body:\n" + response.getBody());
                documentNo = response.getBody().split("<ns1:documentNo>")[1].split("</ns1:documentNo>")[0];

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

        return documentNo;
    }

    public void asociarDocumento(JsonNode registro,String numDocumento) throws Exception{
        boolean exitoTimeOut = false;

        while(!exitoTimeOut){
            try{
                String urlMethod = "DocumentReferenceService";

                // RunAs
                RunAsLinkDoc runAs = new RunAsLinkDoc();
                runAs.setDistrict("COLL");
                runAs.setPosition(registro.path("CON_POSITION_ID_TX255").asText(null));
                runAs.setUser(registro.path("CON_SIGNON_TX255").asText(null));
                //runAs.setPosition("ADMELLIPSE");
                //runAs.setUser("RFCAMPOS");

                // Context
                ContextLinkDoc context = new ContextLinkDoc();
                context.setDistrict("COLL");
                context.setPosition(registro.path("CON_POSITION_ID_TX255").asText(null));
                //context.setPosition("ADMELLIPSE");
                context.setRunAs(runAs);

                // Request Parameters
                LinkDocServiceDTO params = new LinkDocServiceDTO();
                params.setDocumentNo(numDocumento);
                params.setDocRefType("CO");
                params.setDocReference(registro.path("EP_CONTRATONUM_TB16").asText(null));

                // Root
                LinkDocRequest request = new LinkDocRequest();
                request.setContext(context);
                request.setServiceDTO(params);


                JAXBContext jaxbContext = JAXBContext.newInstance(LinkDocRequest.class);
                Marshaller marshaller = jaxbContext.createMarshaller();
                marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, false);
                marshaller.setProperty(Marshaller.JAXB_FRAGMENT, true);

                StringWriter writer = new StringWriter();
                marshaller.marshal(request, writer);

                String valCreateXml = writer.toString();

                String soapEnvelope = """
            <soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                             xmlns:doc="http://documentreference.m3580.service.ellipse.mincom.com"
                                             xmlns:con="http://connectivity.service.ews.mincom.com"
                                             xmlns:ser="http://service.ellipse.mincom.com"
                                             xmlns:att="http://attribute.ellipse.mincom.com"
                                             xmlns:ins="http://instances.m3580.types.ellipse.mincom.com"
                              xmlns:wsse="http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-secext-1.0.xsd"
                              xmlns:wsu="http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-utility-1.0.xsd">
                               
               <soapenv:Header>
                  <wsse:Security>
                     <wsse:UsernameToken>
                        <wsse:Username>%s</wsse:Username>
                        <wsse:Password
                        Type="http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-username-token-profile-1.0#PasswordText">
                           %s
                        </wsse:Password>
                     </wsse:UsernameToken>
                  </wsse:Security>
               </soapenv:Header>
            
               <soapenv:Body>
                  %s
               </soapenv:Body>
            
            </soapenv:Envelope>
""".formatted(user, password, valCreateXml);

                byte[] body = soapEnvelope.getBytes(StandardCharsets.UTF_8);

                System.out.println("SOAP Request:\n" + soapEnvelope);


                HttpHeaders headers = new HttpHeaders();
                headers.setContentType(MediaType.TEXT_XML);

                HttpEntity<byte[]> entity = new HttpEntity<>(body, headers);

                // INICIO SKIP SSL
                TrustManager[] trustAllCerts = new TrustManager[]{
                        new X509TrustManager() {
                            public X509Certificate[] getAcceptedIssuers() { return new X509Certificate[0]; }
                            public void checkClientTrusted(X509Certificate[] certs, String authType) {}
                            public void checkServerTrusted(X509Certificate[] certs, String authType) {}
                        }
                };

                SSLContext sslContext = SSLContext.getInstance("TLS");
                sslContext.init(null, trustAllCerts, new SecureRandom());

                HttpsURLConnection.setDefaultSSLSocketFactory(sslContext.getSocketFactory());
                HttpsURLConnection.setDefaultHostnameVerifier((hostname, session) -> true);
                // FIN SKIP SSL


                RestTemplate restTemplate = new RestTemplate();

                ResponseEntity<String> response = restTemplate.exchange(
                        EllipseUrl+urlMethod,
                        HttpMethod.POST,
                        entity,
                        String.class
                );

                System.out.println("Response status: " + response.getStatusCode());
                System.out.println("Response body:\n" + response.getBody());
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

    }

    public void enviarAprobacion(JsonNode registro) throws Exception{
        boolean exitoTimeOut = false;

        while(!exitoTimeOut){
            try{
                String urlMethod = "ContractService";

                //RunAs
                RunAsAprobacion runAs = new RunAsAprobacion();
                runAs.setDistrict("COLL");
                runAs.setPosition(registro.path("CON_POSITION_ID_TX255").asText(null));
                runAs.setUser(registro.path("CON_SIGNON_TX255").asText(null));
                //runAs.setPosition("INTERFELI");
                //runAs.setUser("DJAQUESL");

                // Context
                ContextApprove context = new ContextApprove();
                context.setDistrict("COLL");
                context.setPosition(registro.path("CON_POSITION_ID_TX255").asText(null));
                //context.setPosition("ADMELLIPSE");
                context.setRunAs(runAs);

                // Request Parameters
                ApproveRequestParameters params = new ApproveRequestParameters();
                params.setApproveRef("REFAPROB");
                params.setApprovedBy(registro.path("CON_CuentaServicio_TB50").asText(null));//Dimitry en duro
                params.setContractNo(registro.path("EP_CONTRATONUM_TB16").asText(null));
                params.setDefApprovedBy(registro.path("EP_APROBADO_ELLIPSE_PKBP").asText(null));
                params.setAuthorisedBy(registro.path("EP_AUTORIZADO_ELLIPSE_PKBP").asText(null));
                params.setAuthorisedDate(convertirFecha(registro.path("CON_AUTORIZADO_DP").asText(null)));
                params.setLOAcceptanceDate(convertirFecha(registro.path("CON_LOA_DP").asText(null)));


                // Root
                ApproveRequest request = new ApproveRequest();
                request.setContext(context);
                request.setRequestParameters(params);


                JAXBContext jaxbContext = JAXBContext.newInstance(ApproveRequest.class);
                Marshaller marshaller = jaxbContext.createMarshaller();
                marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, false);
                marshaller.setProperty(Marshaller.JAXB_FRAGMENT, true);

                StringWriter writer = new StringWriter();
                marshaller.marshal(request, writer);

                String valCreateXml = writer.toString();

                String soapEnvelope = """
            <soapenv:Envelope 
            xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                            xmlns:con="http://contract.ellipse.enterpriseservice.mincom.com"\s
                                            xmlns:con1="http://connectivity.service.ews.mincom.com"\s
                                            xmlns:ell="http://ellipse.enterpriseservice.mincom.com"\s
                                            xmlns:att="http://attribute.ellipse.mincom.com"
                              xmlns:wsse="http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-secext-1.0.xsd"
                              xmlns:wsu="http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-utility-1.0.xsd">
            
               <soapenv:Header>
                  <wsse:Security>
                     <wsse:UsernameToken>
                        <wsse:Username>%s</wsse:Username>
                        <wsse:Password
                        Type="http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-username-token-profile-1.0#PasswordText">
                           %s
                        </wsse:Password>
                     </wsse:UsernameToken>
                  </wsse:Security>
               </soapenv:Header>
            
               <soapenv:Body>
                  %s
               </soapenv:Body>
            
            </soapenv:Envelope>
""".formatted(user, password, valCreateXml);

                byte[] body = soapEnvelope.getBytes(StandardCharsets.UTF_8);

                System.out.println("SOAP Request:\n" + soapEnvelope);


                HttpHeaders headers = new HttpHeaders();
                headers.setContentType(MediaType.TEXT_XML);

                HttpEntity<byte[]> entity = new HttpEntity<>(body, headers);

                // INICIO SKIP SSL
                TrustManager[] trustAllCerts = new TrustManager[]{
                        new X509TrustManager() {
                            public X509Certificate[] getAcceptedIssuers() { return new X509Certificate[0]; }
                            public void checkClientTrusted(X509Certificate[] certs, String authType) {}
                            public void checkServerTrusted(X509Certificate[] certs, String authType) {}
                        }
                };

                SSLContext sslContext = SSLContext.getInstance("TLS");
                sslContext.init(null, trustAllCerts, new SecureRandom());

                HttpsURLConnection.setDefaultSSLSocketFactory(sslContext.getSocketFactory());
                HttpsURLConnection.setDefaultHostnameVerifier((hostname, session) -> true);
                // FIN SKIP SSL


                RestTemplate restTemplate = new RestTemplate();

                ResponseEntity<String> response = restTemplate.exchange(
                        EllipseUrl+urlMethod,
                        HttpMethod.POST,
                        entity,
                        String.class
                );

                System.out.println("Response status: " + response.getStatusCode());
                System.out.println("Response body:\n" + response.getBody());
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
    }

    public void multipleModify(JsonNode registro) throws Exception{
        boolean exitoTimeOut = false;

        while(!exitoTimeOut){
            try{
                String urlMethod = "ContractService";

                RunAsMultipleMod runAs = new RunAsMultipleMod();
                runAs.setDistrict("COLL");
                runAs.setPosition(registro.path("CON_POSITION_ID_TX255").asText(null));
                runAs.setUser(registro.path("CON_SIGNON_TX255").asText(null));
                //runAs.setPosition("ADMELLIPSE");
                //runAs.setUser("RFCAMPOS");

                ContextModifyMultiple context = new ContextModifyMultiple();
                context.setDistrict("COLL");
                context.setPosition(registro.path("CON_POSITION_ID_TX255").asText(null));
                //context.setPosition("ADMELLIPSE");
                context.setRunAs(runAs);

                MultipleModRequestParameters dto = new MultipleModRequestParameters();
                dto.setContractNo(registro.path("EP_CONTRATONUM_TB16").asText(null));
                dto.setLOAcceptanceDate(convertirFecha(registro.path("CON_LOA_DP").asText(null)));
                dto.setClassifCode1(getServiceCategory(registro.path("CON_CATEGORIASERV_SPD").asText(null)));
                dto.setClassifCode2(getContractType(registro.path("CON_TIPOCONTELLIP_SPD").asText(null)));
                dto.setClassifCode3(getDeliveryMethod(registro.path("CON_DELIVMETH_SPD").asText(null)));
                dto.setClassifCode4("92");
                dto.setContractBaseDate(convertirFecha(registro.path("CON_FECHA_INICIO_DATE").asText(null)));
                //dto.setContractDesc(registro.path("LP_DESCRIPCION_TX4000").asText(null));
                dto.setAuthorisedBy(registro.path("EP_AUTORIZADO_ELLIPSE_PKBP").asText(null));
                dto.setAuthorisedDate(convertirFecha(registro.path("CON_AUTORIZADO_DP").asText(null)));
                dto.setAuthorityRef(registro.path("").asText(null));
                //dto.setContractLocation(registro.path("CON_UBICACIONCONT_SPD").asText(null));
                dto.setDefCommitFlag("false");
                dto.setContractType("true");
                dto.setCurrencyType(getCurrencyValue(registro.path("CON_MONEDAPAGO_SPD").asText(null)));
                dto.setDistrictCode("COLL");
                dto.setProject(registro.path("CON_SFI_SPD").asText(null));
                dto.setRequestedBy(registro.path("EP_USUARIO_CREACION_PKBP").asText(null));
                dto.setRespCode1("01");
                dto.setRespCode2("02");
                dto.setRespCode3("03");
                //dto.setRespCode4("04");
                dto.setRespEmployee1(registro.path("UE_ADMIN_ID_TX255").asText(null));
                dto.setRespEmployee2(registro.path("UE_ADMIN_ID_TX255").asText(null));
                dto.setRespEmployee3(registro.path("UE_IngenieroContra_ID_TX255").asText(null));
                dto.setRespEmployee4(registro.path("").asText(null));
                if(registro.path("CON_RETENCION_RDB").asText().equals("Si")){
                    dto.setRetentPercent1(registro.path("CON_RETENCION_IPD").asText(null).replace('%',' ').trim());
                }
                dto.setStatus384("10");
                dto.setSupplier(registro.path("CE_SUPPLIER_TB16").asText(null));
                //dto.setInvProcessType("1");

                // Wrapper que contiene la lista de DTOs
                RequestParametersWrapper requestParamsWrapper = new RequestParametersWrapper();
                requestParamsWrapper.setContractServiceModifyRequestDTO(List.of(dto));

                // Root
                MultipleModify contractMulti = new MultipleModify();
                contractMulti.setContext(context);
                contractMulti.setRequestParameters(requestParamsWrapper);

                JAXBContext jaxbContext = JAXBContext.newInstance(MultipleModify.class);
                Marshaller marshaller = jaxbContext.createMarshaller();
                marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, false);
                marshaller.setProperty(Marshaller.JAXB_FRAGMENT, true);

                StringWriter writer = new StringWriter();
                marshaller.marshal(contractMulti, writer);
                String valCreateXml = writer.toString();

                String soapEnvelope = """
    <soapenv:Envelope 
        xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                     xmlns:con="http://contract.ellipse.enterpriseservice.mincom.com"
                     xmlns:con1="http://connectivity.service.ews.mincom.com"
                     xmlns:ell="http://ellipse.enterpriseservice.mincom.com"
                     xmlns:att="http://attribute.ellipse.mincom.com"
        
        xmlns:wsse="http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-secext-1.0.xsd">
    
       <soapenv:Header>
          <wsse:Security>
             <wsse:UsernameToken>
                <wsse:Username>%s</wsse:Username>
                <wsse:Password
                Type="http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-username-token-profile-1.0#PasswordText">
                   %s
                </wsse:Password>
             </wsse:UsernameToken>
          </wsse:Security>
       </soapenv:Header>
    
       <soapenv:Body>
          %s
       </soapenv:Body>
    
    </soapenv:Envelope>
    """.formatted(user, password, valCreateXml);

                byte[] body = soapEnvelope.getBytes(StandardCharsets.UTF_8);

                System.out.println("SOAP Request:\n" + soapEnvelope);

                HttpHeaders headers = new HttpHeaders();
                headers.setContentType(MediaType.TEXT_XML);

                HttpEntity<byte[]> entity = new HttpEntity<>(body, headers);

                TrustManager[] trustAllCerts = new TrustManager[]{
                        new X509TrustManager() {
                            public X509Certificate[] getAcceptedIssuers() { return new X509Certificate[0]; }
                            public void checkClientTrusted(X509Certificate[] certs, String authType) {}
                            public void checkServerTrusted(X509Certificate[] certs, String authType) {}
                        }
                };

                SSLContext sslContext = SSLContext.getInstance("TLS");
                sslContext.init(null, trustAllCerts, new SecureRandom());

                HttpsURLConnection.setDefaultSSLSocketFactory(sslContext.getSocketFactory());
                HttpsURLConnection.setDefaultHostnameVerifier((hostname, session) -> true);

                RestTemplate restTemplate = new RestTemplate();

                ResponseEntity<String> response = restTemplate.exchange(
                        EllipseUrl + urlMethod,
                        HttpMethod.POST,
                        entity,
                        String.class
                );

                System.out.println("Response status: " + response.getStatusCode());
                System.out.println("Response body:\n" + response.getBody());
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

    }

    public void multipleModifyRefCodes(JsonNode registro) throws Exception{
        boolean exitoTimeOut = false;

        while(!exitoTimeOut){
            try{
                String urlMethod = "RefCodesService";

                RunAsRefCodes runAs = new RunAsRefCodes();
                runAs.setDistrict("COLL");
                runAs.setPosition(registro.path("CON_POSITION_ID_TX255").asText(null));
                runAs.setUser(registro.path("CON_SIGNON_TX255").asText(null));
                //runAs.setPosition("ADMELLIPSE");
                //runAs.setUser("RFCAMPOS");

                ContextRefCodes context = new ContextRefCodes();
                context.setDistrict("COLL");
                context.setPosition(registro.path("CON_POSITION_ID_TX255").asText(null));
                //context.setPosition("ADMELLIPSE");
                context.setRunAs(runAs);

// Crear lista para los 3 objetos
                List<RefCodesServiceModifyRequestDTO> listaParams = new ArrayList<>();

// OBJETO 1 - Primer mapeo
                RefCodesServiceModifyRequestDTO params1 = new RefCodesServiceModifyRequestDTO();
                params1.setEntityType("CTR");
                params1.setEntityValue(registro.path("EP_CONTRATONUM_TB16").asText(null));
                params1.setRefCode(getCompetitivo(registro.path("CON_TIPO_ESTRATEGIA_SPD").asText(null)));
                params1.setRefNo("009");
                params1.setSeqNum("001");
                listaParams.add(params1);

// OBJETO 2 - Segundo mapeo
                RefCodesServiceModifyRequestDTO params2 = new RefCodesServiceModifyRequestDTO();
                params2.setEntityType("CTR");
                params2.setEntityValue(registro.path("EP_CONTRATONUM_TB16").asText(null));
                params2.setRefCode("S");
                params2.setRefNo("013");
                params2.setSeqNum("001");
                listaParams.add(params2);

// OBJETO 3 - Tercer mapeo
                RefCodesServiceModifyRequestDTO params3 = new RefCodesServiceModifyRequestDTO();
                params3.setEntityType("CTR");
                params3.setEntityValue(registro.path("EP_CONTRATONUM_TB16").asText(null));
                params3.setRefCode(getCurrencyValue(registro.path("CON_MONEDAPAGO_SPD").asText(null)));
                params3.setRefNo("010");
                params3.setSeqNum("001");
                listaParams.add(params3);

                RefCodesRequestParameters requestParams = new RefCodesRequestParameters();
                requestParams.setRefCodesServiceModifyRequestDTO(listaParams);

                RefCodesMultipleModifyRequest request = new RefCodesMultipleModifyRequest();
                request.setContext(context);
                request.setRequestParameters(requestParams);

                JAXBContext jaxbContext = JAXBContext.newInstance(RefCodesMultipleModifyRequest.class);
                Marshaller marshaller = jaxbContext.createMarshaller();
                marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, false);
                marshaller.setProperty(Marshaller.JAXB_FRAGMENT, true);

                StringWriter writer = new StringWriter();
                marshaller.marshal(request, writer);
                String valCreateXml = writer.toString();

                String soapEnvelope = """
                <soapenv:Envelope\s
                    xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                    xmlns:ref="http://refcodes.ellipse.enterpriseservice.mincom.com"
                    xmlns:con="http://connectivity.service.ews.mincom.com"
                    xmlns:ell="http://ellipse.enterpriseservice.mincom.com"
                    xmlns:att="http://attribute.ellipse.mincom.com"
                    xmlns:wsse="http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-secext-1.0.xsd">
                
                   <soapenv:Header>
                      <wsse:Security>
                         <wsse:UsernameToken>
                            <wsse:Username>%s</wsse:Username>
                            <wsse:Password Type="http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-username-token-profile-1.0#PasswordText">
                               %s
                            </wsse:Password>
                         </wsse:UsernameToken>
                      </wsse:Security>
                   </soapenv:Header>
                
                   <soapenv:Body>
                      %s
                   </soapenv:Body>
                </soapenv:Envelope>
""".formatted(user, password, valCreateXml);

                byte[] body = soapEnvelope.getBytes(StandardCharsets.UTF_8);

                System.out.println("SOAP Request:\n" + soapEnvelope);

                HttpHeaders headers = new HttpHeaders();
                headers.setContentType(MediaType.TEXT_XML);

                HttpEntity<byte[]> entity = new HttpEntity<>(body, headers);

                TrustManager[] trustAllCerts = new TrustManager[]{
                        new X509TrustManager() {
                            public X509Certificate[] getAcceptedIssuers() { return new X509Certificate[0]; }
                            public void checkClientTrusted(X509Certificate[] certs, String authType) {}
                            public void checkServerTrusted(X509Certificate[] certs, String authType) {}
                        }
                };

                SSLContext sslContext = SSLContext.getInstance("TLS");
                sslContext.init(null, trustAllCerts, new SecureRandom());

                HttpsURLConnection.setDefaultSSLSocketFactory(sslContext.getSocketFactory());
                HttpsURLConnection.setDefaultHostnameVerifier((hostname, session) -> true);

                RestTemplate restTemplate = new RestTemplate();

                ResponseEntity<String> response = restTemplate.exchange(
                        EllipseUrl + urlMethod,
                        HttpMethod.POST,
                        entity,
                        String.class
                );

                System.out.println("Response status: " + response.getStatusCode());
                System.out.println("Response body:\n" + response.getBody());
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
    }

    public void boletas(JsonNode registro) throws Exception {
        // Validar si corresponde crear boletas
        String condValue = registro.path("CON_Cond_TB120").asText(null);
        if (!"P1".equals(condValue) && !"P3".equals(condValue)) {
            return; // Silenciosamente no hace nada
        }

        // Buscar TODAS las líneas de garantía (tab_id = 1)
        List<JsonNode> garantiasList = findGarantiasLineItems(registro);

        // Procesar cada boleta encontrada
        for (JsonNode garantia : garantiasList) {
            procesarBoletaIndividual(registro, garantia);
        }
    }

    private void procesarBoletaIndividual(JsonNode registro, JsonNode garantia) throws Exception {
        boolean exitoTimeOut = false;

        while(!exitoTimeOut){
            try{
                String urlMethod = "SecuritiesService";

                // RunAs
                RunAsRefCodes runAs = new RunAsRefCodes();
                runAs.setDistrict("COLL");
                runAs.setPosition(registro.path("CON_POSITION_ID_TX255").asText(null));
                runAs.setUser(registro.path("CON_SIGNON_TX255").asText(null));

                // Context
                ContextRefCodes context = new ContextRefCodes();
                context.setDistrict("COLL");
                context.setPosition(registro.path("CON_POSITION_ID_TX255").asText(null));
                context.setRunAs(runAs);

                // Request Parameters (usando la garantia individual)
                SecuritiesRequestParameters requestParams = new SecuritiesRequestParameters();
                requestParams.setContractNumber(registro.path("EP_CONTRATONUM_TB16").asText(null));
                requestParams.setReleaseDueDate(convertirFecha(garantia.path("CON_FECHA_VENCIMIENTO_DATE").asText(null)));
                requestParams.setSecurDepositType(getGuaranteeTypeValue(garantia.path("CON_TIPO_BOLETA_SPD").asText(null)));
                requestParams.setSecurGuarantor(extractPrefixNumber(garantia.path("CON_BANCO_EMISOR_SPD").asText(null)));
                requestParams.setSecurLogAmt(garantia.path("CON_MONTO_BOLETA_CURR").asText(null));
                requestParams.setSecurityDepForm(getSecurityStatusValue(garantia.path("CON_ESTADOBOLETA_SPD").asText(null)));
                requestParams.setSecurityLogDate(convertirFecha(garantia.path("CON_FECHA_INGRESO_DATE").asText(null)));
                requestParams.setSecurityLogRef(garantia.path("CON_NUMERO_BOLETA_TX120").asText(null));
                requestParams.setSecurityName(getCurrencyValue(registro.path("CON_MONEDAPAGO_SPD").asText(null)));

                // Crear Request
                SecuritiesCreateRequest request = new SecuritiesCreateRequest();
                request.setContext(context);
                request.setRequestParameters(requestParams);

                // JAXB Marshaller
                JAXBContext jaxbContext = JAXBContext.newInstance(SecuritiesCreateRequest.class);
                Marshaller marshaller = jaxbContext.createMarshaller();
                marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, false);
                marshaller.setProperty(Marshaller.JAXB_FRAGMENT, true);

                StringWriter writer = new StringWriter();
                marshaller.marshal(request, writer);
                String valCreateXml = writer.toString();

                // SOAP Envelope (igual que tenías)
                String soapEnvelope = """
            <soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                                  xmlns:sec="http://securities.ellipse.enterpriseservice.mincom.com"
                                  xmlns:con="http://connectivity.service.ews.mincom.com"
                                  xmlns:ell="http://ellipse.enterpriseservice.mincom.com"
                                  xmlns:att="http://attribute.ellipse.mincom.com"
                                  xmlns:ref="http://refcodes.ellipse.enterpriseservice.mincom.com"
                                  xmlns:wsse="http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-secext-1.0.xsd">
                   <soapenv:Header>
                      <wsse:Security>
                         <wsse:UsernameToken>
                            <wsse:Username>%s</wsse:Username>
                            <wsse:Password Type="http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-username-token-profile-1.0#PasswordText">
                               %s
                            </wsse:Password>
                         </wsse:UsernameToken>
                      </wsse:Security>
                   </soapenv:Header>
                   <soapenv:Body>
                      %s
                   </soapenv:Body>
                </soapenv:Envelope>
    """.formatted(user, password, valCreateXml);

                byte[] body = soapEnvelope.getBytes(StandardCharsets.UTF_8);

                HttpHeaders headers = new HttpHeaders();
                headers.setContentType(MediaType.TEXT_XML);

                HttpEntity<byte[]> entity = new HttpEntity<>(body, headers);

                // SSL Context (igual que tenías)
                TrustManager[] trustAllCerts = new TrustManager[]{
                        new X509TrustManager() {
                            public X509Certificate[] getAcceptedIssuers() { return new X509Certificate[0]; }
                            public void checkClientTrusted(X509Certificate[] certs, String authType) {}
                            public void checkServerTrusted(X509Certificate[] certs, String authType) {}
                        }
                };

                SSLContext sslContext = SSLContext.getInstance("TLS");
                sslContext.init(null, trustAllCerts, new SecureRandom());

                HttpsURLConnection.setDefaultSSLSocketFactory(sslContext.getSocketFactory());
                HttpsURLConnection.setDefaultHostnameVerifier((hostname, session) -> true);

                RestTemplate restTemplate = new RestTemplate();

                ResponseEntity<String> response = restTemplate.exchange(
                        EllipseUrl + urlMethod,
                        HttpMethod.POST,
                        entity,
                        String.class
                );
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


        logger.info("Boleta creada: {}", garantia.path("CON_NUMERO_BOLETA_TX120").asText(null));
    }

     /*
    ##############################
                 UTIL
    ##############################
     */

    public String convertirFecha(String fechaOriginal) {

        // Si viene null o vacío, devolver exactamente lo mismo
        if (fechaOriginal == null || fechaOriginal.trim().isEmpty()) {
            return fechaOriginal;
        }

        DateTimeFormatter inputFormatter =
                DateTimeFormatter.ofPattern("MM-dd-yyyy HH:mm:ss");

        DateTimeFormatter outputFormatter =
                DateTimeFormatter.ofPattern("yyyyMMdd");

        LocalDateTime fecha = LocalDateTime.parse(fechaOriginal, inputFormatter);

        return fecha.format(outputFormatter);
    }

    private String getProjectValue(String label) {
        switch (label) {
            case "J2516801 - ESTUDIOS": return "J2516801";
            case "J2516802 - ENTORNO": return "J2516802";
            case "J2516803 - SERVICIOS TÉCNICOS": return "J2516803";
            case "J2516804 - OWNER TEAM": return "J2516804";
            default: return null;
        }
    }

    private String getSecurityStatusValue(String label) {
        switch (label) {
            case "Boleta de Garantia": return "01";
            case "Aprobado": return "A";
            case "Devuelto": return "D";
            case "Ingresado": return "I";
            case "Prorroga": return "P";
            case "Rechazado": return "R";
            case "Solicitud Devolucion": return "S";
            default: return null;
        }
    }

    private String extractPrefixNumber(String text) {
        if (text == null || text.isEmpty()) {
            return null;
        }
        // Busca el patrón de uno o más dígitos al inicio
        java.util.regex.Pattern pattern = java.util.regex.Pattern.compile("^(\\d+)");
        java.util.regex.Matcher matcher = pattern.matcher(text.trim());
        if (matcher.find()) {
            return matcher.group(1);
        }
        return null;
    }

    private String getCompetitivo(String label) {
        switch (label) {
            case "Competitiva": return "M";
            case "No Competitiva": return "D";
            default: return null;
        }
    }

    private String getCurrencyValue(String label) {
        switch (label) {
            case "Chile Peso (CLP)": return "CLP";
            case "Chile UF (CLF)": return "CLF";
            case "United States Dollar (USD)": return "USD";
            case "Canada Dollar (CAD)": return "CAD";
            default: return null;
        }
    }

    private String getTipoServicioValue(String label) {
        switch (label) {
            case "Servicios Ingeniería": return "SI";
            case "Servicios Consultoría": return "SC";
            case "Servicios Terceros": return "ST";
            case "Servicios Faena": return "SF";
            case "Orden de Servicio": return "OS";
            case "Servicios Técnicos": return "TS";
            default: return null;
        }
    }

    private String getServiceCategory(String label) {
        switch (label) {//numero 1
            case "CONTRATO REMOTO": return "01";
            case "CONTRATO REPARACIONES": return "02";
            case "CONTRATO SUMINISTROS": return "03";
            case "CONTRATO TRANSPORTE": return "04";
            case "CONTRATO MENOR": return "05";
            case "CONTRATO MAYOR": return "06";
            case "CONTRATO ESTRATEGICO": return "07";
            default: return null;
        }
    }

    private String getContractType(String label) {
        switch (label) {// este es el 2
            case "Ing. y Construcción": return "01";
            case "Mant. y Reparación": return "02";
            case "Arriendo": return "03";
            case "Serv.Operacionales": return "04";
            case "Serv.Profesionales": return "05";
            case "Sum.Estratégicos": return "06";
            case "Repuestos": return "07";
            case "Consumibles": return "08";
            case "Servicio TI": return "09";
            default: return null;
        }
    }

    private String getDeliveryMethod(String label) {
        switch (label) {// 3
            case "No Reajusta": return "01";
            case "Mensual": return "02";
            case "Trimestral": return "03";
            case "Semestral": return "04";
            case "Anual": return "05";
            default: return null;
        }
    }



    private String getGuaranteeTypeValue(String label) {
        switch (label) {
            case "01 - Fiel Cumplimiento y Ejecución": return "01";
            case "02 - Seriedad de la Oferta": return "02";
            case "03 - Devolución de Anticipos": return "03";
            case "04 - Retenciones": return "04";
            case "05 - Oblig. Laborales": return "05";
            default: return null;
        }
    }

    private List<JsonNode> findGarantiasLineItems(JsonNode registro) {
        List<JsonNode> garantias = new ArrayList<>();
        JsonNode lineItems = registro.get("_bp_lineitems");
        if (lineItems != null && lineItems.isArray()) {
            for (JsonNode item : lineItems) {
                if (item.path("tab_id").asInt() == 1) {
                    garantias.add(item);
                }
            }
        }
        return garantias;
    }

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