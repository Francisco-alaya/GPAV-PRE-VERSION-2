package cl.bch.cloud.bff.gpav.srv.pgos.dtos;

import java.time.LocalDateTime;

public class TransactionDTO {
    private String idTransaccionOrigen;
    private String canalOrigen;
    private String tipoMt;
    private String oficinaTrx;
    private String monedaTrx;
    private Double montoTrx;
    private String codBcoDestino;
    private String referenciaExt;
    private String referenciaRelTrx;
    private LocalDateTime fechaPagoTrx;
    private String ordenanteRut;
    private String ordenanteCta;
    private String ordenanteDcvcode;
    private String ordenanteNombre;
    private String benefRut;
    private String benefCta;
    private String benefDcvcode;
    private String benefNombre;
    private String claveDcv;
    private String observacionMtTrx;
    private String codigoExtendido;
    private String numReferenciaBanco;
    private String numReferenciaCliente;


    public String getIdTransaccionOrigen() {
        return idTransaccionOrigen;
    }

    public void setIdTransaccionOrigen(String idTransaccionOrigen) {
        this.idTransaccionOrigen = idTransaccionOrigen;
    }

    public String getCanalOrigen() {
        return canalOrigen;
    }

    public void setCanalOrigen(String canalOrigen) {
        this.canalOrigen = canalOrigen;
    }

    public String getTipoMt() {
        return tipoMt;
    }

    public void setTipoMt(String tipoMt) {
        this.tipoMt = tipoMt;
    }

    public String getOficinaTrx() {
        return oficinaTrx;
    }

    public void setOficinaTrx(String oficinaTrx) {
        this.oficinaTrx = oficinaTrx;
    }

    public String getMonedaTrx() {
        return monedaTrx;
    }

    public void setMonedaTrx(String monedaTrx) {
        this.monedaTrx = monedaTrx;
    }

    public Double getMontoTrx() {
        return montoTrx;
    }

    public void setMontoTrx(Double montoTrx) {
        this.montoTrx = montoTrx;
    }

    public String getCodBcoDestino() {
        return codBcoDestino;
    }

    public void setCodBcoDestino(String codBcoDestino) {
        this.codBcoDestino = codBcoDestino;
    }

    public String getReferenciaExt() {
        return referenciaExt;
    }

    public void setReferenciaExt(String referenciaExt) {
        this.referenciaExt = referenciaExt;
    }

    public String getReferenciaRelTrx() {
        return referenciaRelTrx;
    }

    public void setReferenciaRelTrx(String referenciaRelTrx) {
        this.referenciaRelTrx = referenciaRelTrx;
    }

    public LocalDateTime getFechaPagoTrx() {
        return fechaPagoTrx;
    }

    public void setFechaPagoTrx(LocalDateTime fechaPagoTrx) {
        this.fechaPagoTrx = fechaPagoTrx;
    }

    public String getOrdenanteRut() {
        return ordenanteRut;
    }

    public void setOrdenanteRut(String ordenanteRut) {
        this.ordenanteRut = ordenanteRut;
    }

    public String getOrdenanteCta() {
        return ordenanteCta;
    }

    public void setOrdenanteCta(String ordenanteCta) {
        this.ordenanteCta = ordenanteCta;
    }

    public String getOrdenanteDcvcode() {
        return ordenanteDcvcode;
    }

    public void setOrdenanteDcvcode(String ordenanteDcvcode) {
        this.ordenanteDcvcode = ordenanteDcvcode;
    }

    public String getOrdenanteNombre() {
        return ordenanteNombre;
    }

    public void setOrdenanteNombre(String ordenanteNombre) {
        this.ordenanteNombre = ordenanteNombre;
    }

    public String getBenefRut() {
        return benefRut;
    }

    public void setBenefRut(String benefRut) {
        this.benefRut = benefRut;
    }

    public String getBenefCta() {
        return benefCta;
    }

    public void setBenefCta(String benefCta) {
        this.benefCta = benefCta;
    }

    public String getBenefDcvcode() {
        return benefDcvcode;
    }

    public void setBenefDcvcode(String benefDcvcode) {
        this.benefDcvcode = benefDcvcode;
    }

    public String getBenefNombre() {
        return benefNombre;
    }

    public void setBenefNombre(String benefNombre) {
        this.benefNombre = benefNombre;
    }

    public String getClaveDcv() {
        return claveDcv;
    }

    public void setClaveDcv(String claveDcv) {
        this.claveDcv = claveDcv;
    }

    public String getObservacionMtTrx() {
        return observacionMtTrx;
    }

    public void setObservacionMtTrx(String observacionMtTrx) {
        this.observacionMtTrx = observacionMtTrx;
    }

    public String getCodigoExtendido() {
        return codigoExtendido;
    }

    public void setCodigoExtendido(String codigoExtendido) {
        this.codigoExtendido = codigoExtendido;
    }

    public String getNumReferenciaBanco() {
        return numReferenciaBanco;
    }

    public void setNumReferenciaBanco(String numReferenciaBanco) {
        this.numReferenciaBanco = numReferenciaBanco;
    }

    public String getNumReferenciaCliente() {
        return numReferenciaCliente;
    }

    public void setNumReferenciaCliente(String numReferenciaCliente) {
        this.numReferenciaCliente = numReferenciaCliente;
    }

    @Override
    public String toString() {
        return "TransaccionMt{" +
                "idTransaccionOrigen='" + idTransaccionOrigen + '\'' +
                ", canalOrigen='" + canalOrigen + '\'' +
                ", tipoMt='" + tipoMt + '\'' +
                ", oficinaTrx='" + oficinaTrx + '\'' +
                ", monedaTrx='" + monedaTrx + '\'' +
                ", montoTrx=" + montoTrx +
                ", codBcoDestino='" + codBcoDestino + '\'' +
                ", referenciaExt='" + referenciaExt + '\'' +
                ", referenciaRelTrx='" + referenciaRelTrx + '\'' +
                ", fechaPagoTrx=" + fechaPagoTrx +
                ", ordenanteRut='" + ordenanteRut + '\'' +
                ", ordenanteCta='" + ordenanteCta + '\'' +
                ", ordenanteDcvcode='" + ordenanteDcvcode + '\'' +
                ", ordenanteNombre='" + ordenanteNombre + '\'' +
                ", benefRut='" + benefRut + '\'' +
                ", benefCta='" + benefCta + '\'' +
                ", benefDcvcode='" + benefDcvcode + '\'' +
                ", benefNombre='" + benefNombre + '\'' +
                ", claveDcv='" + claveDcv + '\'' +
                ", observacionMtTrx='" + observacionMtTrx + '\'' +
                ", codigoExtendido='" + codigoExtendido + '\'' +
                ", numReferenciaBanco='" + numReferenciaBanco + '\'' +
                ", numReferenciaCliente='" + numReferenciaCliente + '\'' +
                '}';
    }
}





