package UserInterface.CustomerControl;

import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

/** Tabla de solo lectura con el estilo del sistema. */
public class GymTable extends JTable {

    public GymTable(String... columnas) {
        super(new DefaultTableModel(columnas, 0));
        setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        ((DefaultTableCellRenderer) getTableHeader().getDefaultRenderer())
                .setHorizontalAlignment(SwingConstants.LEFT);
    }

    @Override
    public boolean isCellEditable(int fila, int columna) {
        return false;                       // se edita en el formulario, no en la celda
    }

    public void limpiar() {
        ((DefaultTableModel) getModel()).setRowCount(0);
    }

    public void agregar(Object... fila) {
        ((DefaultTableModel) getModel()).addRow(fila);
    }
}