package DataAccess.DTO;
/** Una fila de la tabla Plan, convertida en objeto. Solo transporta datos. */
public class PlanDTO {
    private Integer idPlan;
    private String nombre;
    private int duracionDias;
    private double precio;
    private String estado;

    public PlanDTO(){}
    public PlanDTO(Integer idPlan, String nombre, int duracionDias, double precio, String estado) {
        this.idPlan = idPlan;
        this.nombre = nombre;
        this.duracionDias = duracionDias;
        this.precio = precio;
        this.estado = estado;
    }
    public Integer getIdPlan() {
        return idPlan;
    }
    public void setIdPlan(Integer idPlan) {
        this.idPlan = idPlan;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public int getDuracionDias() {
        return duracionDias;
    }
    public void setDuracionDias(int dias) {
        this.duracionDias = dias;
    }
    public double getPrecio() {
        return precio;
    }
    public void setPrecio(double precio) {
        this.precio = precio;
    }
    public String getEstado() {
        return estado;
    }
    public void setEstado(String estado) {
        this.estado = estado;
    }

    @Override
    public String toString(){
        return nombre;
    }

}
