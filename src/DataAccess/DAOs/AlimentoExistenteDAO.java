package DataAccess.DAOs;

import DataAccess.DTOs.AlimentoExistenteDTO;
import DataAccess.Helpers.DataHelperSQLiteDAO;
import Infrastructure.AppException;

public class AlimentoExistenteDAO extends DataHelperSQLiteDAO<AlimentoExistenteDTO> {
    public AlimentoExistenteDAO() throws AppException {
        super(AlimentoExistenteDTO.class, "AlimentoExistente", "IdAlimentoExistente");
    }
}

