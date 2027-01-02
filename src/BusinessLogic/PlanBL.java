package BusinessLogic;

import java.util.List;

import DataAccess.DAO.PlanDAO;
import DataAccess.DTO.PlanDTO;
import Infrastructure.GymException;

/** Reglas del negocio sobre los planes. No sabe de SQL ni de ventanas. */
public class PlanBL {
    private final PlanDAO planDAO = new PlanDAO();

    /** Valida y decide: sin id es nuevo, con id es una edición. */
    public void guardar(PlanDTO plan) throws GymException {
        if (plan.getNombre() == null || plan.getNombre().isBlank())
            throw new GymException("El nombre del plan es obligatorio");
        if (plan.getDuracionDias() < 1)
            throw new GymException("La duración debe ser de al menos 1 día");
        if (plan.getPrecio() < 0)
            throw new GymException("El precio no puede ser negativo");

        if (plan.getIdPlan() == null)
            planDAO.add(plan);
        else
            planDAO.update(plan);
    }

    public List<PlanDTO> listar() throws GymException {
        return planDAO.readAll();
    }

    public PlanDTO buscar(int id) throws GymException {
        return planDAO.read(id);
    }

    public void eliminar(int id) throws GymException {
        planDAO.delete(id);
    }
}