package BusinessLogic.Entities;

import BusinessLogic.FactoryBL;
import DataAccess.DAOs.HormigaDAO;
import DataAccess.DTOs.HormigaDTO;
import DataAccess.DTOs.AlimentoExistenteDTO;
import BusinessLogic.Interfaces.IHormiga;
import BusinessLogic.Interfaces.IIngestaNativa;

public abstract class Hormiga implements IHormiga {

    protected FactoryBL<HormigaDTO> factory = new FactoryBL<>(HormigaDAO.class);
    public HormigaDTO data = new HormigaDTO();
    protected boolean superReproductora = false;

    public Hormiga() {}

    @Override
    public Boolean comer(AlimentoExistenteDTO alimento) {
        if (alimento.getIdEstadoAlimento() == 2) {
            this.data.setIdEstado(2);
            return false;
        }
        if (alimento.getIdAlimentoTipo() == 4) {
            this.superReproductora = true;
            cambiarSexo(alimento);
        }
        return true;
    }

    @Override
    public String comer(IIngestaNativa ingesta) {
        return "La hormiga ha ingerido la ingesta nativa";
    }

    public void transformarse(AlimentoExistenteDTO alimento) {
        comer(alimento);
    }

    protected void cambiarSexo(AlimentoExistenteDTO alimento) {
        if (!superReproductora) return;
        if (data.getIdSexo() == 1) data.setIdSexo(2);
        else if (data.getIdSexo() == 2) data.setIdSexo(1);
    }

    public void superReproductora() {
        this.superReproductora = true;
    }

    public boolean vivir() {
        return data.getIdEstado() != 2;
    }
}
