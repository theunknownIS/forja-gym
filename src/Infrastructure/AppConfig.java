package Infrastructure;

import java.nio.file.Path;

/** Configuración central: lo que puede cambiar se cambia solo aquí. */
public abstract class AppConfig {
    public static final String APP_NAME          = "Forja";
    public static final Path   ARCHIVO_BD        = Path.of(System.getProperty("forja.bd", "database/forja.sqlite"));
    public static final Path   SCRIPT_DDL        = Path.of("script", "01_ddl.sql");
    public static final Path   SCRIPT_DML        = Path.of("script", "02_dml.sql");
    public static final int    PUERTO_LECTOR     = 8080;
    public static final String TOKEN_LECTOR      = "forja-lector";
    public static final int    MINUTOS_REINGRESO = 2;
}