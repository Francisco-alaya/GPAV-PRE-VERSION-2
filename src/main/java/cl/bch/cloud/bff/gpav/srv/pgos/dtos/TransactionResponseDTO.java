package cl.bch.cloud.bff.gpav.srv.pgos.dtos;

public class TransactionResponseDTO {

    private String idTransaccionOrigen;
    private String idTransacionGPAV;
    private String estado;
    private String glosaError;


    public String getIdTransaccionOrigen() {
        return idTransaccionOrigen;
    }

    public void setIdTransaccionOrigen(String idTransaccionOrigen) {
        this.idTransaccionOrigen = idTransaccionOrigen;
    }

    public String getIdTransacionGPAV() {
        return idTransacionGPAV;
    }

    public void setIdTransacionGPAV(String idTransacionGPAV) {
        this.idTransacionGPAV = idTransacionGPAV;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getGlosaError() {
        return glosaError;
    }

    public void setGlosaError(String glosaError) {
        this.glosaError = glosaError;
    }

    @Override
    public String toString() {
        return "EstadoTransaccion{" +
                "idTransaccionOrigen='" + idTransaccionOrigen + '\'' +
                ", idTransacionGPAV='" + idTransacionGPAV + '\'' +
                ", estado='" + estado + '\'' +
                ", glosaError='" + glosaError + '\'' +
                '}';
    }
}

