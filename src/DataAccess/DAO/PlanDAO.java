package DataAccess.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import DataAccess.DTO.PlanDTO;
import DataAccess.DataHelperSqlite;
import DataAccess.IDAO;
import Infrastructure.GymException;

/** Único lugar del proyecto donde se escribe SQL de la tabla Plan. */
public class PlanDAO extends DataHelperSqlite implements IDAO<PlanDTO> {

    /** Pasa una fila de la base a un DTO. */
    private PlanDTO mapear(ResultSet rs) throws SQLException {
        return new PlanDTO(rs.getInt("IdPlan"),
                           rs.getString("Nombre"),
                           rs.getInt("DuracionDias"),
                           rs.getDouble("Precio"),
                           rs.getString("Estado"));
    }

     @Override
    public List<PlanDTO> readAll() throws GymException {
        String sql = "SELECT * FROM Plan WHERE Estado = 'A' ORDER BY DuracionDias";
        List<PlanDTO> planes = new ArrayList<>();
        try (Connection conexion = openConnection();
             PreparedStatement ps = conexion.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next())
                planes.add(mapear(rs));
            return planes;
        } catch (SQLException e) {
            throw new GymException("No se pudieron leer los planes", e);
        }
    }

    @Override
    public PlanDTO read(int id) throws GymException {
        String sql = "SELECT * FROM Plan WHERE IdPlan = ?";
        try (Connection conexion = openConnection();
             PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? mapear(rs) : null;
            }
        } catch (SQLException e) {
            throw new GymException("No se pudo leer el plan", e);
        }
    }

    @Override
    public void add(PlanDTO plan) throws GymException {
        String sql = "INSERT INTO Plan (Nombre, DuracionDias, Precio) VALUES (?, ?, ?)";
        try (Connection conexion = openConnection();
             PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setString(1, plan.getNombre());
            ps.setInt(2, plan.getDuracionDias());
            ps.setDouble(3, plan.getPrecio());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new GymException("No se pudo guardar el plan. ¿Ya existe ese nombre?", e);
        }
    }

    @Override
    public void update(PlanDTO plan) throws GymException {
        String sql = "UPDATE Plan SET Nombre = ?, DuracionDias = ?, Precio = ? WHERE IdPlan = ?";
        try (Connection conexion = openConnection();
             PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setString(1, plan.getNombre());
            ps.setInt(2, plan.getDuracionDias());
            ps.setDouble(3, plan.getPrecio());
            ps.setInt(4, plan.getIdPlan());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new GymException("No se pudo actualizar el plan", e);
        }
    }

    /** Borrado lógico: la fila se queda para no romper membresías antiguas. */
    @Override
    public void delete(int id) throws GymException {
        String sql = "UPDATE Plan SET Estado = 'X' WHERE IdPlan = ?";
        try (Connection conexion = openConnection();
             PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new GymException("No se pudo eliminar el plan", e);
        }
    }


}