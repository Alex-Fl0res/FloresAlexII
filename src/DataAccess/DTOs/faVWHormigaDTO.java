package DataAccess.DTOs;

public class faVWHormigaDTO {
    private String faIdHormiga;
    private String faTipo;
    private String faSexo;
    private String faEstadoHormiga;
    private String faNombre;
    private String faDescripcion;
    private String faEstado;
    private String faFechaCreacion;
    private String faFechaModifica;

    public faVWHormigaDTO(String faIdHormiga, String faTipo, String faSexo, String faEstadoHormiga, String faNombre,
                           String faDescripcion, String faEstado, String faFechaCreacion, String faFechaModifica) {
        this.faIdHormiga = faIdHormiga;
        this.faTipo = faTipo;
        this.faSexo = faSexo;
        this.faEstadoHormiga = faEstadoHormiga;
        this.faNombre = faNombre;
        this.faDescripcion = faDescripcion;
        this.faEstado = faEstado;
        this.faFechaCreacion = faFechaCreacion;
        this.faFechaModifica = faFechaModifica;
    }

    public String getFaIdHormiga() { return faIdHormiga; }
    public void setFaIdHormiga(String faIdHormiga) { this.faIdHormiga = faIdHormiga; }

    public String getFaTipo() { return faTipo; }
    public void setFaTipo(String faTipo) { this.faTipo = faTipo; }

    public String getFaSexo() { return faSexo; }
    public void setFaSexo(String faSexo) { this.faSexo = faSexo; }

    public String getFaEstadoHormiga() { return faEstadoHormiga; }
    public void setFaEstadoHormiga(String faEstadoHormiga) { this.faEstadoHormiga = faEstadoHormiga; }

    public String getFaNombre() { return faNombre; }
    public void setFaNombre(String faNombre) { this.faNombre = faNombre; }

    public String getFaDescripcion() { return faDescripcion; }
    public void setFaDescripcion(String faDescripcion) { this.faDescripcion = faDescripcion; }

    public String getFaEstado() { return faEstado; }
    public void setFaEstado(String faEstado) { this.faEstado = faEstado; }

    public String getFaFechaCreacion() { return faFechaCreacion; }
    public void setFaFechaCreacion(String faFechaCreacion) { this.faFechaCreacion = faFechaCreacion; }

    public String getFaFechaModifica() { return faFechaModifica; }
    public void setFaFechaModifica(String faFechaModifica) { this.faFechaModifica = faFechaModifica; }

    @Override
    public String toString() {
        return getClass().getName()
                + "\n  IdHormiga      : " + getFaIdHormiga()
                + "\n  Tipo           : " + getFaTipo()
                + "\n  Sexo           : " + getFaSexo()
                + "\n  EstadoHormiga  : " + getFaEstadoHormiga()
                + "\n  Nombre         : " + getFaNombre()
                + "\n  Descripcion    : " + getFaDescripcion()
                + "\n  Estado         : " + getFaEstado()
                + "\n  FechaCreacion  : " + getFaFechaCreacion()
                + "\n  FechaModifica  : " + getFaFechaModifica()
                + "\n-----------------------------------";
    }
}
