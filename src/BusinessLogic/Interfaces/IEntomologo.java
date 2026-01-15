package BusinessLogic.Interfaces;

import java.util.List;

import BusinessLogic.Entities.Hormiga;
import DataAccess.DTOs.AlimentoExistenteDTO;

public interface IEntomologo {
    List<Hormiga> etlAntNest();
    List<AlimentoExistenteDTO> etlAntFood();
    Hormiga alimentarAnt(Hormiga hormiga, AlimentoExistenteDTO alimento);
}