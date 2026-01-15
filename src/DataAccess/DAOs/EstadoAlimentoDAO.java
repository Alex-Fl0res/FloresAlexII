package DataAccess.DAOs;

import DataAccess.DTOs.EstadoAlimentoDTO;
import DataAccess.Helpers.DataHelperSQLiteDAO;
import Infrastructure.AppException;

public class EstadoAlimentoDAO extends DataHelperSQLiteDAO<EstadoAlimentoDTO> {
    public EstadoAlimentoDAO() throws AppException {
        super(EstadoAlimentoDTO.class, "EstadoAlimento", "IdEstadoAlimento");
    }
}


