package UserInterface;

import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.awt.Insets;

import javax.swing.BorderFactory;
import javax.swing.JOptionPane;
import javax.swing.UIManager;
import javax.swing.border.Border;

import com.formdev.flatlaf.FlatLightLaf;

import Infrastructure.AppConfig;

/** Toda la apariencia del programa en un solo archivo: colores, letras, mensajes. */
public abstract class GymStyle {
    public static final Color FONDO    = new Color(0xF4F4F5);
    public static final Color PANEL    = Color.WHITE;
    public static final Color MENU     = new Color(0x17191E);
    public static final Color TEXTO    = new Color(0x17191E);
    public static final Color SUAVE    = new Color(0x6B7280);
    public static final Color BORDE    = new Color(0xE2E3E6);
    public static final Color PRIMARIO = new Color(0x1F4FD8);
    public static final Color PERMITIDO = new Color(0x148C48);
    public static final Color DENEGADO  = new Color(0xC81E2D);

    public static final Font TITULO  = new Font("Segoe UI", Font.BOLD, 26);
    public static final Font NORMAL  = new Font("Segoe UI", Font.PLAIN, 14);
    public static final Font NEGRITA = new Font("Segoe UI", Font.BOLD, 14);

    /** Se llama una sola vez, antes de crear la primera ventana. */
    public static void aplicar() {
        FlatLightLaf.setup();
        UIManager.put("defaultFont", NORMAL);
        UIManager.put("Component.arc", 10);
        UIManager.put("Button.arc", 10);
        UIManager.put("TextComponent.arc", 10);
        UIManager.put("Component.focusColor", new Color(0xB8C8F5));
        UIManager.put("Table.rowHeight", 36);
        UIManager.put("Table.showHorizontalLines", true);
        UIManager.put("Table.gridColor", BORDE);
        UIManager.put("Table.selectionBackground", new Color(0xDCE5FD));
        UIManager.put("Table.selectionForeground", TEXTO);
        UIManager.put("Table.cellMargins", new Insets(2, 12, 2, 12));
        UIManager.put("TableHeader.cellMargins", new Insets(2, 12, 2, 12));
        UIManager.put("TableHeader.font", NEGRITA);
    }

    public static Border margen(int px) {
        return BorderFactory.createEmptyBorder(px, px, px, px);
    }

    public static void mostrarMensaje(Component padre, String texto) {
        JOptionPane.showMessageDialog(padre, texto, AppConfig.APP_NAME, JOptionPane.INFORMATION_MESSAGE);
    }

    public static void mostrarError(Component padre, String texto) {
        JOptionPane.showMessageDialog(padre, texto, AppConfig.APP_NAME, JOptionPane.ERROR_MESSAGE);
    }

    public static boolean confirmar(Component padre, String pregunta) {
        return JOptionPane.showConfirmDialog(padre, pregunta, AppConfig.APP_NAME, JOptionPane.YES_NO_OPTION)
                == JOptionPane.YES_OPTION;
    }
}