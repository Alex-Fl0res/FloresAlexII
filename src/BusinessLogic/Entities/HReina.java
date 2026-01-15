package BusinessLogic.Entities;

import DataAccess.DTOs.AlimentoExistenteDTO;

public class HReina extends Hormiga {

    private boolean superReproductora = false;

    public HReina() {
        super();
    }

    public boolean SuperReproductora() {
        return superReproductora;
    }

    public boolean vivir() {
        return data.getIdEstado() == 1; 
    }

    public void transformarse(AlimentoExistenteDTO alimento) {
        
        if (alimento.getIdEstadoAlimento() == 2) { 
            data.setIdEstado(2); 
            return;
        }

        if (alimento.getIdAlimentoTipo() == 4) {
            superReproductora = true;
        }
    }

    public void cambiarSexo(AlimentoExistenteDTO alimento) {
     
        if (alimento.getIdAlimentoTipo() == 4) {
            data.setIdSexo(3); 
        }
    }

}
