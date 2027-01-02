package Prueba;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

import DataAccess.DataHelperSqlite;
import Infrastructure.GymException;
import UserInterface.GymStyle;

/** Abre un solo panel en una ventana, para verlo sin esperar al menú. */
public class Ventana {

    /** Cómo se crea el panel. Se llama cuando la base y el estilo ya están listos. */
    public interface Creador {
        JPanel crear();
    }

    public static void abrir(Creador creador) throws GymException {
        GymStyle.aplicar();
        DataHelperSqlite.inicializar();
        SwingUtilities.invokeLater(() -> {
            JFrame ventana = new JFrame("Prueba de pantalla");
            ventana.add(creador.crear());
            ventana.setSize(960, 720);
            ventana.setLocationRelativeTo(null);
            ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            ventana.setVisible(true);
        });
    }
}