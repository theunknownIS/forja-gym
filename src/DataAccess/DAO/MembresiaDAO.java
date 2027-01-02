package DataAccess.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import DataAccess.DTO.MembresiaDTO;
import DataAccess.DTO.PagoDTO;
import DataAccess.DTO.VencimientoDTO;
import DataAccess.DataHelperSqlite;
import DataAccess.IDAO;
import Infrastructure.GymException;

/** Todo el SQL de Membresia. El pago se guarda aquí porque va siempre con la venta. */
public class MembresiaDAO extends DataHelperSqlite implements IDAO<MembresiaDTO> {

    /** Pasa una fila de la base a un DTO. */
    private MembresiaDTO mapear(ResultSet rs) throws SQLException {
        MembresiaDTO m = new MembresiaDTO();
        m.setIdMembresia(rs.getInt("IdMembresia"));
        m.setIdSocio(rs.getInt("IdSocio"));
        m.setIdPlan(rs.getInt("IdPlan"));
        m.setFechaInicio(LocalDate.parse(rs.getString("FechaInicio")));
        m.setFechaFin(LocalDate.parse(rs.getString("FechaFin")));
        m.setEstado(rs.getString("Estado"));
        return m;
    }

    @Override
    public List<MembresiaDTO> readAll() throws GymException {
        String sql = "SELECT * FROM Membresia WHERE Estado = 'A' ORDER BY FechaFin";
        List<MembresiaDTO> lista = new ArrayList<>();
        try (Connection conexion = openConnection();
             PreparedStatement ps = conexion.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next())
                lista.add(mapear(rs));
            return lista;
        } catch (SQLException e) {
            throw new GymException("No se pudieron leer las membresías", e);
        }
    }

    @Override
    public MembresiaDTO read(int id) throws GymException {
        String sql = "SELECT * FROM Membresia WHERE IdMembresia = ?";
        try (Connection conexion = openConnection();
             PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? mapear(rs) : null;
            }
        } catch (SQLException e) {
            throw new GymException("No se pudo leer la membresía", e);
        }
    }

    /** Guarda solo la membresía, sin cobro. Para vender se usa addConPago. */
    @Override
    public void add(MembresiaDTO m) throws GymException {
        String sql = "INSERT INTO Membresia (IdSocio, IdPlan, FechaInicio, FechaFin) VALUES (?, ?, ?, ?)";
        try (Connection conexion = openConnection();
             PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, m.getIdSocio());
            ps.setInt(2, m.getIdPlan());
            ps.setString(3, m.getFechaInicio().toString());
            ps.setString(4, m.getFechaFin().toString());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new GymException("No se pudo guardar la membresía", e);
        }
    }

    @Override
    public void update(MembresiaDTO m) throws GymException {
        String sql = "UPDATE Membresia SET FechaInicio = ?, FechaFin = ? WHERE IdMembresia = ?";
        try (Connection conexion = openConnection();
             PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setString(1, m.getFechaInicio().toString());
            ps.setString(2, m.getFechaFin().toString());
            ps.setInt(3, m.getIdMembresia());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new GymException("No se pudo corregir la membresía", e);
        }
    }

    @Override
    public void delete(int id) throws GymException {
        String sql = "UPDATE Membresia SET Estado = 'X' WHERE IdMembresia = ?";
        try (Connection conexion = openConnection();
             PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new GymException("No se pudo anular la membresía", e);
        }
    }

    /** Última membresía activa del socio, esté vigente o no. null si nunca compró. */
    public MembresiaDTO readUltima(int idSocio) throws GymException {
        String sql = "SELECT * FROM Membresia WHERE IdSocio = ? AND Estado = 'A'"
                   + " ORDER BY FechaFin DESC LIMIT 1";
        try (Connection conexion = openConnection();
             PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, idSocio);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? mapear(rs) : null;
            }
        } catch (SQLException e) {
            throw new GymException("No se pudo leer la membresía", e);
        }
    }

    /** Cada socio con su plan y los días que le quedan, del que vence primero al último. */
    public List<VencimientoDTO> readVencimientos() throws GymException {
        String sql = "SELECT * FROM vwSocioMembresia ORDER BY DiasRestantes IS NULL, DiasRestantes";
        List<VencimientoDTO> lista = new ArrayList<>();
        try (Connection conexion = openConnection();
             PreparedStatement ps = conexion.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                VencimientoDTO v = new VencimientoDTO();
                v.setSocio(rs.getString("Socio"));
                v.setPlan(rs.getString("Plan"));
                if (rs.getString("FechaFin") != null) {          // null = nunca compró
                    v.setFechaFin(LocalDate.parse(rs.getString("FechaFin")));
                    v.setDiasRestantes(rs.getInt("DiasRestantes"));
                }
                lista.add(v);
            }
            return lista;
        } catch (SQLException e) {
            throw new GymException("No se pudieron leer los vencimientos", e);
        }
    }

    /** Membresía y pago se guardan juntos: si uno falla, no queda ninguno (transacción). */
    public void addConPago(MembresiaDTO m, PagoDTO pago) throws GymException {
        String sqlM = "INSERT INTO Membresia (IdSocio, IdPlan, FechaInicio, FechaFin) VALUES (?, ?, ?, ?)";
        String sqlP = "INSERT INTO Pago (IdMembresia, IdUsuario, Monto, Metodo) VALUES (?, ?, ?, ?)";
        try (Connection conexion = openConnection()) {
            conexion.setAutoCommit(false);
            try (PreparedStatement psM = conexion.prepareStatement(sqlM, Statement.RETURN_GENERATED_KEYS);
                 PreparedStatement psP = conexion.prepareStatement(sqlP)) {
                psM.setInt(1, m.getIdSocio());
                psM.setInt(2, m.getIdPlan());
                psM.setString(3, m.getFechaInicio().toString());
                psM.setString(4, m.getFechaFin().toString());
                psM.executeUpdate();
                try (ResultSet llaves = psM.getGeneratedKeys()) {
                    llaves.next();
                    m.setIdMembresia(llaves.getInt(1));
                }
                psP.setInt(1, m.getIdMembresia());
                psP.setObject(2, pago.getIdUsuario());
                psP.setDouble(3, pago.getMonto());
                psP.setString(4, pago.getMetodo());
                psP.executeUpdate();
                conexion.commit();
            } catch (SQLException e) {
                conexion.rollback();
                throw e;
            }
        } catch (SQLException e) {
            throw new GymException("No se pudo registrar la venta. No se cobró nada.", e);
        }
    }
    
}