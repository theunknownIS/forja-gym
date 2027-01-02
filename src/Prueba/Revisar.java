package Prueba;

import java.io.IOException;
import java.nio.file.Files;

import DataAccess.DataHelperSqlite;
import Infrastructure.AppConfig;
import Infrastructure.GymException;

/** Ayuda para las pruebas: cada revisión imprime [OK] o [FALLA]. */
public class Revisar {

    /** Lo que se intenta hacer cuando se espera que una regla lo rechace. */
    public interface Accion {
        void hacer() throws GymException;
    }

    /** Usa otra base, prueba.sqlite, y la crea de nuevo. Nunca toca los datos del programa. */
    public static void empezarLimpio() throws GymException, IOException {
        System.setProperty("forja.bd", "database/prueba.sqlite");
        Files.deleteIfExists(AppConfig.ARCHIVO_BD);
        DataHelperSqlite.inicializar();
    }

    public static void que(String texto, boolean bien) {
        System.out.println((bien ? "[OK]    " : "[FALLA] ") + texto);
    }

    /** Pasa si la acción lanza GymException. Si no la lanza, la regla no está funcionando. */
    public static void rechaza(String texto, Accion accion) {
        try {
            accion.hacer();
            que(texto + " (debía rechazarlo)", false);
        } catch (GymException e) {
            que(texto + ": " + e.getMessage(), true);
        }
    }
}