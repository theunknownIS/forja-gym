package DataAccess.DTO;

/** Una fila de la tabla Socio. */
public class SocioDTO {
    private Integer idSocio;   // null = todavía no existe en la base
    private String  cedula;
    private String  nombre;
    private String  apellido;
    private String  telefono;
    private String  correo;
    private String  estado;    // A activo, X eliminado

    public Integer getIdSocio()                 { return idSocio; }
    public void    setIdSocio(Integer idSocio)  { this.idSocio = idSocio; }
    public String  getCedula()                  { return cedula; }
    public void    setCedula(String cedula)     { this.cedula = cedula; }
    public String  getNombre()                  { return nombre; }
    public void    setNombre(String nombre)     { this.nombre = nombre; }
    public String  getApellido()                { return apellido; }
    public void    setApellido(String apellido) { this.apellido = apellido; }
    public String  getTelefono()                { return telefono; }
    public void    setTelefono(String telefono) { this.telefono = telefono; }
    public String  getCorreo()                  { return correo; }
    public void    setCorreo(String correo)     { this.correo = correo; }
    public String  getEstado()                  { return estado; }
    public void    setEstado(String estado)     { this.estado = estado; }

    public String getNombreCompleto() {
        return nombre + " " + apellido;
    }

    @Override
    public String toString() {                  // lo que se ve en un JComboBox
        return getNombreCompleto();
    }
}