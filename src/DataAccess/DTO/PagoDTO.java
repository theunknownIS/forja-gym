package DataAccess.DTO;

/** Una fila de la tabla Pago. */
public class PagoDTO {
    private Integer idPago;
    private int     idMembresia;
    private Integer idUsuario;
    private double  monto;
    private String  metodo;
    private String  fechaPago;
    public Integer getIdPago() {
        return idPago;
    }
    public void setIdPago(Integer idPago) {
        this.idPago = idPago;
    }
    public int getIdMembresia() {
        return idMembresia;
    }
    public void setIdMembresia(int idMembresia) {
        this.idMembresia = idMembresia;
    }
    public Integer getIdUsuario() {
        return idUsuario;
    }
    public void setIdUsuario(Integer idUsuario) {
        this.idUsuario = idUsuario;
    }
    public double getMonto() {
        return monto;
    }
    public void setMonto(double monto) {
        this.monto = monto;
    }
    public String getMetodo() {
        return metodo;
    }
    public void setMetodo(String metodo) {
        this.metodo = metodo;
    }
    public String getFechaPago() {
        return fechaPago;
    }
    public void setFechaPago(String fechaPago) {
        this.fechaPago = fechaPago;
    }
}