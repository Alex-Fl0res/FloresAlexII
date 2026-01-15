package BusinessLogic.Interfaces;

import DataAccess.DTOs.AlimentoExistenteDTO;

public interface IHormiga {
    Boolean comer(AlimentoExistenteDTO alimento);
    String comer(IIngestaNativa ingesta);
}