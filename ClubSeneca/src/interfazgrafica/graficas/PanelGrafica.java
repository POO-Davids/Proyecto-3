package interfazgrafica.graficas;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;

import interfazgrafica.componentes.Colores;
import interfazgrafica.componentes.EstadoVacio;
import interfazgrafica.componentes.Iconos;
import interfazgrafica.componentes.Tarjeta;

public class PanelGrafica extends JPanel {

	private ChartPanel panelGrafica;

	public PanelGrafica() {
		super(new BorderLayout());
		setOpaque(false);
		setVisible(false);
	}

	public void mostrar(JFreeChart grafica) {
		removeAll();
		panelGrafica = new ChartPanel(grafica);
		panelGrafica.setPreferredSize(new Dimension(620, 340));
		panelGrafica.setMinimumDrawWidth(300);
		panelGrafica.setMinimumDrawHeight(200);
		panelGrafica.setMaximumDrawWidth(2400);
		panelGrafica.setMaximumDrawHeight(1600);
		panelGrafica.setPopupMenu(null);
		panelGrafica.setDomainZoomable(false);
		panelGrafica.setRangeZoomable(false);
		panelGrafica.setOpaque(false);
		String titulo = grafica.getTitle() == null || grafica.getTitle().getText().isBlank() ? String.valueOf(getClientProperty("titulo"))
				: grafica.getTitle().getText();
		int parentesis = titulo.indexOf(" (");
		JLabel encabezado = new JLabel(parentesis > 0 ? titulo.substring(0, parentesis) : titulo);
		if (getClientProperty("icono") instanceof String icono) {
			encabezado.setIcon(Iconos.crear(icono, 16, Colores.TEXTO));
			encabezado.setIconTextGap(8);
		}
		encabezado.setName("encabezado");
		encabezado.putClientProperty("estilo", Boolean.TRUE);
		encabezado.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
		encabezado.setForeground(Colores.TEXTO);
		encabezado.setBorder(new EmptyBorder(0, 0, 4, 0));
		Tarjeta tarjeta = new Tarjeta();
		tarjeta.add(encabezado);
		tarjeta.add(panelGrafica);
		add(tarjeta, BorderLayout.CENTER);
		setVisible(true);
		revalidate();
		repaint();
	}

	public void setEncabezado(String titulo, String icono) {
		putClientProperty("titulo", titulo);
		putClientProperty("icono", icono);
	}

	public void mostrarVacio(String mensaje) {
		removeAll();
		panelGrafica = null;
		Tarjeta tarjeta = new Tarjeta();
		tarjeta.add(new EstadoVacio(mensaje, "Intenta cambiar los filtros."));
		add(tarjeta, BorderLayout.CENTER);
		setVisible(true);
		revalidate();
		repaint();
	}
}
