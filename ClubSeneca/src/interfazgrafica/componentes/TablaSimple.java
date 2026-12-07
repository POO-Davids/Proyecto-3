package interfazgrafica.componentes;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class TablaSimple extends JScrollPane {

	private JTable tabla;

	public TablaSimple(String[] columnas) {
		tabla = new JTable(new DefaultTableModel(columnas, 0) {
			@Override
			public boolean isCellEditable(int fila, int columna) {
				return false;
			}
		});
		tabla.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 10));
		tabla.setForeground(Colores.TEXTO);
		tabla.setRowHeight(24);
		tabla.setShowVerticalLines(false);
		tabla.setGridColor(new Color(0xE2E8F0));
		tabla.setFillsViewportHeight(true);
		tabla.getTableHeader().setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 10));
		tabla.getTableHeader().setForeground(Colores.TEXTO_SECUNDARIO);
		tabla.getTableHeader().setBackground(Color.WHITE);
		tabla.getTableHeader().setReorderingAllowed(false);
		setViewportView(tabla);
		setBorder(BorderFactory.createEmptyBorder());
		getViewport().setBackground(Color.WHITE);
		setFilas(List.of());
	}

	public void setFilas(List<String[]> filas) {
		DefaultTableModel modelo = (DefaultTableModel) tabla.getModel();
		modelo.setRowCount(0);
		for (String[] fila : filas) {
			modelo.addRow(fila);
		}
		int alto = tabla.getTableHeader().getPreferredSize().height + Math.max(1, filas.size()) * tabla.getRowHeight() + 4;
		setPreferredSize(new Dimension(120, alto));
		revalidate();
	}

	public int getFilaSeleccionada() {
		return tabla.getSelectedRow();
	}
}
