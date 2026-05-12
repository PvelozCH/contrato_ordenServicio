package cl.apirest.estadoPago.domain.ellipseMultipleMod;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;

import java.util.List;

@XmlAccessorType(XmlAccessType.FIELD)
public class RequestParametersWrapper {
    @XmlElement(name = "ContractServiceModifyRequestDTO", namespace = "http://contract.ellipse.enterpriseservice.mincom.com")
    private List<MultipleModRequestParameters> contractServiceModifyRequestDTO;

    public List<MultipleModRequestParameters> getContractServiceModifyRequestDTO() {
        return contractServiceModifyRequestDTO;
    }

    public void setContractServiceModifyRequestDTO(List<MultipleModRequestParameters> contractServiceModifyRequestDTO) {
        this.contractServiceModifyRequestDTO = contractServiceModifyRequestDTO;
    }
}
