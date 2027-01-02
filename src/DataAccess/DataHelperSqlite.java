package DataAccess;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import Infrastructure.AppConfig;
import Infrastructure.GymException;

/** Sabe dónde está la base y cómo abrirla. Todos los DAO heredan de aquí. */
public abstract class DataHelperSqlite {

    /** Abre una conexión nueva. Quien la pide la cierra con try-with-resources. */
    protected static Connection openConnection() throws SQLException {
        Connection conexion = DriverManager.getConnection("jdbc:sqlite:" + AppConfig.ARCHIVO_BD);
        try (Statement st = conexion.createStatement()) {
            st.execute("PRAGMA foreign_keys = ON");    
            st.execute("PRAGMA busy_timeout = 3000");  
        }
        return conexion;
    }

    /** Crea tablas y datos iniciales solo la primera vez que se abre el programa. */
    public static void inicializar() throws GymException {
        try {
            Files.createDirectories(AppConfig.ARCHIVO_BD.getParent());
            try (Connection conexion = openConnection()) {
                if (existeTabla(conexion, "Plan"))
                    return;
                conexion.setAutoCommit(false);         
                ejecutarScript(conexion, AppConfig.SCRIPT_DDL);
                ejecutarScript(conexion, AppConfig.SCRIPT_DML);
                conexion.commit();
            }
        } catch (SQLException | IOException e) {
            throw new GymException("No se pudo preparar la base de datos", e);
        }
    }

    private static boolean existeTabla(Connection conexion, String tabla) throws SQLException {
        try (ResultSet rs = conexion.getMetaData().getTables(null, null, tabla, null)) {
            return rs.next();
        }
    }

    private static void ejecutarScript(Connection conexion, Path archivo) throws SQLException, IOException {
        try (Statement st = conexion.createStatement()) {
            st.executeUpdate(Files.readString(archivo));
        }
    }
}