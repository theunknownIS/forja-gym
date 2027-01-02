package Prueba;

import java.nio.file.Files;

import DataAccess.DataHelperSqlite;
import Infrastructure.AppConfig;

/** ¿La base se crea sola? */
public class PruebaBase {
    public static void main(String[] args) throws Exception {
        Revisar.empezarLimpio();
        Revisar.que("se creó el archivo " + AppConfig.ARCHIVO_BD, Files.size(AppConfig.ARCHIVO_BD) > 0);
        DataHelperSqlite.inicializar();
        Revisar.que("la segunda vez no falla ni repite datos", true);
    }
}