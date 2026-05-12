package cl.apirest.estadoPago.domain;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;
import lombok.*;

@Data
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name ="ITEM_CAMPOS")
public class ItemCampos {

    @XmlElement(name="ITEM")
    private String item;

    @XmlElement(name="ID_CAMPO")
    private String idCampo;

    @XmlElement(name="VALOR")
    private String valor;

    public ItemCampos() {
    }

    public ItemCampos(String item, String idCampo, String valor) {
        this.item = item;
        this.idCampo = idCampo;
        this.valor = valor;
    }

    public String getItem() {
        return item;
    }

    public void setItem(String item) {
        this.item = item;
    }

    public String getIdCampo() {
        return idCampo;
    }

    public void setIdCampo(String idCampo) {
        this.idCampo = idCampo;
    }

    public String getValor() {
        return valor;
    }

    public void setValor(String valor) {
        this.valor = valor;
    }
}
