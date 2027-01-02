package DataAccess.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import DataAccess.DTO.SocioDTO;
import DataAccess.DataHelperSqlite;
import DataAccess.IDAO;
import Infrastructure.GymException;

/** Todo el SQL de la tabla Socio. */
public class SocioDAO extends DataHelperSqlite implements IDAO<SocioDTO> {

    @Override
    public void add(SocioDTO socio) throws GymException {
        String sql = "INSERT INTO Socio (Cedula, Nombre, Apellido, Telefono, Correo) VALUES (?, ?, ?, ?, ?)";
        try (Connection conexion = openConnection();
             PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setString(1, socio.getCedula());
            ps.setString(2, socio.getNombre());
            ps.setString(3, socio.getApellido());
            ps.setString(4, socio.getTelefono());
            ps.setString(5, socio.getCorreo());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new GymException("No se pudo guardar el socio. ¿La cédula ya está registrada?", e);
        }
    }

    @Override
    public void update(SocioDTO socio) throws GymException {
        String sql = "UPDATE Socio SET Cedula = ?, Nombre = ?, Apellido = ?, Telefono = ?, Correo = ?,"
                   + " Estado = ? WHERE IdSocio = ?";
        try (Connection conexion = openConnection();
             PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setString(1, socio.getCedula());
            ps.setString(2, socio.getNombre());
            ps.setString(3, socio.getApellido());
            ps.setString(4, socio.getTelefono());
            ps.setString(5, socio.getCorreo());
            ps.setString(6, socio.getEstado());
            ps.setInt(7, socio.getIdSocio());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new GymException("No se pudo actualizar el socio", e);
        }
    }

    @Override
    public List<SocioDTO> readAll() throws GymException {
        String sql = "SELECT * FROM Socio WHERE Estado = 'A' ORDER BY Apellido, Nombre";
        List<SocioDTO> lista = new ArrayList<>();
        try (Connection conexion = openConnection();
             PreparedStatement ps = conexion.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next())
                lista.add(mapear(rs));
            return lista;
        } catch (SQLException e) {
            throw new GymException("No se pudieron leer los socios", e);
        }
    }

    @Override
    public SocioDTO read(int id) throws GymException {
        String sql = "SELECT * FROM Socio WHERE IdSocio = ?";
        try (Connection conexion = openConnection();
             PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? mapear(rs) : null;
            }
        } catch (SQLException e) {
            throw new GymException("No se pudo leer el socio", e);
        }
    }

    /** Busca también entre los eliminados, para reactivar a quien vuelve. */
    public SocioDTO readByCedula(String cedula) throws GymException {
        String sql = "SELECT * FROM Socio WHERE Cedula = ?";
        try (Connection conexion = openConnection();
             PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setString(1, cedula);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? mapear(rs) : null;
            }
        } catch (SQLException e) {
            throw new GymException("No se pudo buscar la cédula", e);
        }
    }

    @Override
    public void delete(int id) throws GymException {
        String sql = "UPDATE Socio SET Estado = 'X' WHERE IdSocio = ?";
        try (Connection conexion = openConnection();
             PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new GymException("No se pudo eliminar el socio", e);
        }
    }

    /** Pasa una fila de la base a un DTO. */
    private SocioDTO mapear(ResultSet rs) throws SQLException {
        SocioDTO socio = new SocioDTO();
        socio.setIdSocio(rs.getInt("IdSocio"));
        socio.setCedula(rs.getString("Cedula"));
        socio.setNombre(rs.getString("Nombre"));
        socio.setApellido(rs.getString("Apellido"));
        socio.setTelefono(rs.getString("Telefono"));
        socio.setCorreo(rs.getString("Correo"));
        socio.setEstado(rs.getString("Estado"));
        return socio;
    }
}