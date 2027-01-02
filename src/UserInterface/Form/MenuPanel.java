package UserInterface.Form;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

import Infrastructure.AppConfig;
import UserInterface.GymStyle;

/** Menú lateral. Solo dibuja botones; quién hace qué lo decide MainForm. */
public class MenuPanel extends JPanel {
    private JButton activo;

    public MenuPanel() {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(GymStyle.MENU);
        setBorder(GymStyle.margen(18));
        setPreferredSize(new Dimension(220, 0));

        JLabel marca = new JLabel(AppConfig.APP_NAME);
        marca.setFont(GymStyle.TITULO);
        marca.setForeground(Color.WHITE);
        add(marca);
        add(Box.createVerticalStrut(28));
    }

    public void agregar(String texto, Runnable accion) {
        JButton boton = new JButton(texto);
        boton.setHorizontalAlignment(SwingConstants.LEFT);
        boton.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        boton.setBorderPainted(false);
        boton.setFocusPainted(false);
        boton.setForeground(new Color(0xC9CCD3));
        boton.setBackground(GymStyle.MENU);
        boton.addActionListener(e -> {
            marcar(boton);
            accion.run();
        });
        add(boton);
        add(Box.createVerticalStrut(4));
    }

    private void marcar(JButton boton) {
        if (activo != null) {
            activo.setBackground(GymStyle.MENU);
            activo.setFont(activo.getFont().deriveFont(Font.PLAIN));
        }
        boton.setBackground(new Color(0x2B2F38));
        boton.setFont(boton.getFont().deriveFont(Font.BOLD));
        activo = boton;
    }

    /** Abre la primera opción como si alguien hubiera hecho clic. */
    public void abrir(int posicion) {
        int i = 0;
        for (java.awt.Component c : getComponents())
            if (c instanceof JButton b && i++ == posicion) b.doClick(0);
    }
}