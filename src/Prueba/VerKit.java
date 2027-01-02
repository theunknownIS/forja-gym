package Prueba;

import java.awt.FlowLayout;

import javax.swing.JPanel;
import javax.swing.JScrollPane;

import UserInterface.CustomerControl.GymButton;
import UserInterface.CustomerControl.GymTable;
import UserInterface.CustomerControl.GymTextBox;

/** Muestra los controles del sistema juntos. */
public class VerKit {
    public static void main(String[] args) throws Exception {
        Ventana.abrir(() -> {
            JPanel panel = new JPanel(new FlowLayout());
            panel.add(new GymTextBox("Escribe aquí", 14));
            panel.add(new GymButton("Principal", true));
            panel.add(new GymButton("Normal", false));
            GymTable tabla = new GymTable("Código", "Nombre");
            tabla.agregar(1, "Primera fila");
            tabla.agregar(2, "Segunda fila");
            panel.add(new JScrollPane(tabla));
            return panel;
        });
    }
}
