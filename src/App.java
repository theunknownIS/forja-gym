import DataAccess.DataHelperSqlite;
import Infrastructure.GymException;

/** Punto de arranque. Por ahora solo prepara la base; las ventanas llegan el sábado. */
public class App {
    public static void main(String[] args) throws GymException {
        DataHelperSqlite.inicializar();
        System.out.println("Base lista");
    }
}