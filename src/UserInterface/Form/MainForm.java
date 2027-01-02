package UserInterface.Form;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

import Infrastructure.AppConfig;
import UserInterface.GymStyle;

/** Ventana principal. Versión del viernes: dos paneles vacíos para probar el cambio. */
public class MainForm extends JFrame {
    private final MenuPanel pnlMenu = new MenuPanel();
    private JPanel pnlMain = new JPanel();

    public MainForm() {
        customizeComponent();
        pnlMenu.agregar("Panel claro",  () -> setPanel(vacio(GymStyle.FONDO)));
        pnlMenu.agregar("Panel verde",  () -> setPanel(vacio(GymStyle.PERMITIDO)));
        pnlMenu.abrir(0);
    }

    private void customizeComponent() {
        setTitle(AppConfig.APP_NAME);
        setMinimumSize(new Dimension(1180, 720));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        add(pnlMenu, BorderLayout.WEST);
        add(pnlMain, BorderLayout.CENTER);
    }

    /** Quita el panel del centro, pone el nuevo y pide que se vuelva a dibujar. */
    public void setPanel(JPanel nuevo) {
        remove(pnlMain);
        pnlMain = nuevo;
        add(pnlMain, BorderLayout.CENTER);
        revalidate();
        repaint();
    }

    private JPanel vacio(Color color) {
        JPanel panel = new JPanel();
        panel.setBackground(color);
        return panel;
    }

    /** Solo para probar hoy. El sábado, App abre esta ventana. */
    public static void main(String[] args) {
        GymStyle.aplicar();
        SwingUtilities.invokeLater(() -> new MainForm().setVisible(true));
    }
}