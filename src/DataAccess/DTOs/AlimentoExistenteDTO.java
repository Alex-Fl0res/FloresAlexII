package DataAccess.DTOs;

public class AlimentoExistenteDTO {
    private Integer IdAlimentoExistente;
    private Integer IdAlimentoTipo;
    private Integer IdEstadoAlimento;

    private String  Descripcion;
    private String  Estado;
    private String  FechaCreacion;
    private String  FechaModifica;

    
    private String Genoma;

    public AlimentoExistenteDTO() {}

    public AlimentoExistenteDTO(Integer idAlimentoTipo, Integer idEstadoAlimento) {
        IdAlimentoExistente = 0;
        IdAlimentoTipo      = idAlimentoTipo;
        IdEstadoAlimento    = idEstadoAlimento;
        Descripcion         = "Alimento existente";
        Genoma              = ""; 
    }

    public AlimentoExistenteDTO(Integer idAlimentoExistente, Integer idAlimentoTipo,
                                Integer idEstadoAlimento, String descripcion,
                                String estado, String fechaCreacion, String fechaModifica) {
        IdAlimentoExistente = idAlimentoExistente;
        IdAlimentoTipo      = idAlimentoTipo;
        IdEstadoAlimento    = idEstadoAlimento;
        Descripcion         = descripcion;
        Estado              = estado;
        FechaCreacion       = fechaCreacion;
        FechaModifica       = fechaModifica;
        Genoma              = ""; 
    }

    // Getters y Setters existentes...
    public Integer getIdAlimentoExistente() { return IdAlimentoExistente; }
    public void setIdAlimentoExistente(Integer idAlimentoExistente) { IdAlimentoExistente = idAlimentoExistente; }
    public Integer getIdAlimentoTipo() { return IdAlimentoTipo; }
    public void setIdAlimentoTipo(Integer idAlimentoTipo) { IdAlimentoTipo = idAlimentoTipo; }
    public Integer getIdEstadoAlimento() { return IdEstadoAlimento; }
    public void setIdEstadoAlimento(Integer idEstadoAlimento) { IdEstadoAlimento = idEstadoAlimento; }
    public String getDescripcion() { return Descripcion; }
    public void setDescripcion(String descripcion) { Descripcion = descripcion; }
    public String getEstado() { return Estado; }
    public void setEstado(String estado) { Estado = estado; }
    public String getFechaCreacion() { return FechaCreacion; }
    public void setFechaCreacion(String fechaCreacion) { FechaCreacion = fechaCreacion; }
    public String getFechaModifica() { return FechaModifica; }
    public void setFechaModifica(String fechaModifica) { FechaModifica = fechaModifica; }

    // NUEVOS GETTER Y SETTER PARA GENOMA
    public String getGenoma() { return Genoma; }
    public void setGenoma(String genoma) { Genoma = genoma; }

    @Override
    public String toString() {
        return getClass().getName()
        + "\n IdAlimentoExistente: " + getIdAlimentoExistente()
        + "\n IdAlimentoTipo     : " + getIdAlimentoTipo()
        + "\n IdEstadoAlimento   : " + getIdEstadoAlimento()
        + "\n Descripcion        : " + getDescripcion()
        + "\n Estado             : " + getEstado()
        + "\n Genoma             : " + getGenoma()
        + "\n FechaCreacion      : " + getFechaCreacion()
        + "\n FechaModifica      : " + getFechaModifica()
        + "\n --------------------------- ";
    }
}
