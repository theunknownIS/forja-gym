package DataAccess.DTO;

import java.time.LocalDate;

/** Una fila de la vista SocioMembresia. Solo sirve para mostrar. */
public class VencimientoDTO {
    private String    socio;
    private String    plan;
    private LocalDate fechaFin;
    private Integer   diasRestantes;
    public String getSocio() {
        return socio;
    }
    public void setSocio(String socio) {
        this.socio = socio;
    }
    public String getPlan() {
        return plan;
    }
    public void setPlan(String plan) {
        this.plan = plan;
    }
    public LocalDate getFechaFin() {
        return fechaFin;
    }
    public void setFechaFin(LocalDate fechaFin) {
        this.fechaFin = fechaFin;
    }
    public Integer getDiasRestantes() {
        return diasRestantes;
    }
    public void setDiasRestantes(Integer diasRestantes) {
        this.diasRestantes = diasRestantes;
    }
}