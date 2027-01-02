package DataAccess.DTO;

import java.time.LocalDate;

/** Una fila de la tabla Membresia: quién compró qué plan y hasta cuándo. */
public class MembresiaDTO {
    private Integer   idMembresia;
    private int       idSocio;
    private int       idPlan;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private String    estado;
    public Integer getIdMembresia() {
        return idMembresia;
    }
    public void setIdMembresia(Integer idMembresia) {
        this.idMembresia = idMembresia;
    }
    public int getIdSocio() {
        return idSocio;
    }
    public void setIdSocio(int idSocio) {
        this.idSocio = idSocio;
    }
    public int getIdPlan() {
        return idPlan;
    }
    public void setIdPlan(int idPlan) {
        this.idPlan = idPlan;
    }
    public LocalDate getFechaInicio() {
        return fechaInicio;
    }
    public void setFechaInicio(LocalDate fechaInicio) {
        this.fechaInicio = fechaInicio;
    }
    public LocalDate getFechaFin() {
        return fechaFin;
    }
    public void setFechaFin(LocalDate fechaFin) {
        this.fechaFin = fechaFin;
    }
    public String getEstado() {
        return estado;
    }
    public void setEstado(String estado) {
        this.estado = estado;
    }
}