package cl.apirest.estadoPago.domain.ellipseRefCode;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;

import java.util.List;

@XmlAccessorType(XmlAccessType.FIELD)
public class RefCodesRequestParameters {
    @XmlElement(name = "RefCodesServiceModifyRequestDTO", namespace = "http://refcodes.ellipse.enterpriseservice.mincom.com")
    private List<RefCodesServiceModifyRequestDTO> refCodesServiceModifyRequestDTO;

    public List<RefCodesServiceModifyRequestDTO> getRefCodesServiceModifyRequestDTO() {
        return refCodesServiceModifyRequestDTO;
    }

    public void setRefCodesServiceModifyRequestDTO(List<RefCodesServiceModifyRequestDTO> refCodesServiceModifyRequestDTO) {
        this.refCodesServiceModifyRequestDTO = refCodesServiceModifyRequestDTO;
    }
}
