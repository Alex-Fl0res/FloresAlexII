package BusinessLogic.Entities;

import BusinessLogic.Interfaces.IIngestaNativa;

public class EntomologoGenetista implements IIngestaNativa {

    @Override
    public boolean inyectar(GenoAlimento genoAlimento) {
        if (genoAlimento == null) return false;

        String tipo = genoAlimento.tipo(); 
        System.out.println("Se ha inyectado un genoma de tipo: " + tipo);

        return true;
    }
}

