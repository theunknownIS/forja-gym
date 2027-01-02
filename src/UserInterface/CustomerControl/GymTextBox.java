package UserInterface.CustomerControl;

import javax.swing.JTextField;

import UserInterface.GymStyle;

/** Caja de texto con una pista adentro mientras está vacía. */
public class GymTextBox extends JTextField {

    public GymTextBox(String pista, int columnas) {
        super(columnas);
        setFont(GymStyle.NORMAL);
        putClientProperty("JTextField.placeholderText", pista);
        putClientProperty("JComponent.minimumHeight", 38);
    }
}