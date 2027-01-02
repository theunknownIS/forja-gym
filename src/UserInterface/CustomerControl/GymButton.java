package UserInterface.CustomerControl;

import java.awt.Color;
import java.awt.Cursor;

import javax.swing.JButton;

import UserInterface.GymStyle;

/** Botón del sistema. Quien lo usa no elige colores: ya vienen definidos. */
public class GymButton extends JButton {

    public GymButton(String texto, boolean principal) {
        super(texto);
        setFont(GymStyle.NEGRITA);
        setCursor(new Cursor(Cursor.HAND_CURSOR));
        setFocusPainted(false);
        setBackground(principal ? GymStyle.PRIMARIO : GymStyle.PANEL);
        setForeground(principal ? Color.WHITE : GymStyle.TEXTO);
        putClientProperty("JComponent.minimumHeight", 38);
    }
}