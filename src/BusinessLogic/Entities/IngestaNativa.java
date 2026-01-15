package BusinessLogic.Entities;

import BusinessLogic.Interfaces.IIngestaNativa;
import BusinessLogic.Entities.GenoAlimento;

public abstract class IngestaNativa implements IIngestaNativa {
    protected String tipo;

    public IngestaNativa(String tipo) {
        this.tipo = tipo;
    }

    public String getTipo() {
        return tipo;
    }
}

