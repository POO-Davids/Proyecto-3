package interfazgrafica.componentes;

import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class TarjetaResumen extends Tarjeta {

	{
		setLayout(new GridLayout(0, 2, 12, 8));
	}

	public void agregarFila(String etiqueta, String valor) {
		JLabel nombre = new JLabel(etiqueta);
		nombre.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 10));
		nombre.setForeground(Colores.TEXTO_SECUNDARIO);
		JLabel dato = new JLabel(valor);
		dato.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 11));
		dato.setForeground(Colores.TEXTO);
		add(nombre);
		add(dato);
		revalidate();
		repaint();
	}

	public void setEstado(String estado) {
		JLabel nombre = new JLabel("Estado");
		nombre.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 10));
		nombre.setForeground(Colores.TEXTO_SECUNDARIO);
		JLabel insignia = new JLabel(estado);
		insignia.setOpaque(true);
		insignia.setBackground(new Color(0xE2E8F0));
		insignia.setForeground(new Color(0x334155));
		insignia.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 10));
		insignia.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(0x94A3B8)),
				BorderFactory.createEmptyBorder(2, 10, 2, 10)));
		JPanel contenedor = new JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 0, 0));
		contenedor.setOpaque(false);
		contenedor.add(insignia);
		add(nombre);
		add(contenedor);
		revalidate();
		repaint();
	}

	public void limpiar() {
		removeAll();
		revalidate();
		repaint();
	}
}
