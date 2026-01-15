package DataAccess.DTOs;

public class EstadoAlimentoDTO {
    private Integer IdEstadoAlimento;
    private String  Nombre;
    private String  Descripcion;
    private String  Estado;
    private String  FechaCreacion;
    private String  FechaModifica;

    public EstadoAlimentoDTO() {}

    public EstadoAlimentoDTO(String nombre, String descripcion) {
        IdEstadoAlimento = 0;
        Nombre           = nombre;
        Descripcion      = descripcion;
    }

    public EstadoAlimentoDTO(Integer idEstadoAlimento, String nombre, String descripcion,
                             String estado, String fechaCreacion, String fechaModifica) {
        IdEstadoAlimento = idEstadoAlimento;
        Nombre           = nombre;
        Descripcion      = descripcion;
        Estado           = estado;
        FechaCreacion    = fechaCreacion;
        FechaModifica    = fechaModifica;
    }

    public Integer getIdEstadoAlimento() {
        return IdEstadoAlimento;
    }
    public void setIdEstadoAlimento(Integer idEstadoAlimento) {
        IdEstadoAlimento = idEstadoAlimento;
    }
    public String getNombre() {
        return Nombre;
    }
    public void setNombre(String nombre) {
        Nombre = nombre;
    }
    public String getDescripcion() {
        return Descripcion;
    }
    public void setDescripcion(String descripcion) {
        Descripcion = descripcion;
    }
    public String getEstado() {
        return Estado;
    }
    public void setEstado(String estado) {
        Estado = estado;
    }
    public String getFechaCreacion() {
        return FechaCreacion;
    }
    public void setFechaCreacion(String fechaCreacion) {
        FechaCreacion = fechaCreacion;
    }
    public String getFechaModifica() {
        return FechaModifica;
    }
    public void setFechaModifica(String fechaModifica) {
        FechaModifica = fechaModifica;
    }

    @Override
    public String toString() {
        return getClass().getName()
        + "\n IdEstadoAlimento: " + getIdEstadoAlimento()
        + "\n Nombre          : " + getNombre()
        + "\n Descripcion     : " + getDescripcion()
        + "\n Estado          : " + getEstado()
        + "\n FechaCreacion   : " + getFechaCreacion()
        + "\n FechaModifica   : " + getFechaModifica()
        + "\n --------------------------- ";
    }
}
