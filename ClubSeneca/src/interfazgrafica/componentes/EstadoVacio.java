package interfazgrafica.componentes;

import java.awt.Component;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

import javax.swing.BoxLayout;
import javax.swing.Icon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

public class EstadoVacio extends JPanel {

	public EstadoVacio(String titulo, String texto) {
		setOpaque(false);
		setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
		setBorder(new EmptyBorder(6, 0, 6, 0));
		JLabel icono = new JLabel(new Icon() {
			@Override
			public void paintIcon(Component c, Graphics g, int x, int y) {
				Graphics2D g2 = (Graphics2D) g.create();
				g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
				g2.setColor(Colores.TEXTO_SECUNDARIO);
				g2.setStroke(new java.awt.BasicStroke(2f));
				g2.drawOval(x + 2, y + 2, 13, 13);
				g2.drawLine(x + 13, y + 13, x + 19, y + 19);
				g2.dispose();
			}

			@Override
			public int getIconWidth() {
				return 22;
			}

			@Override
			public int getIconHeight() {
				return 22;
			}
		});
		JLabel etiquetaTitulo = new JLabel(titulo);
		etiquetaTitulo.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 12));
		etiquetaTitulo.setForeground(Colores.TEXTO);
		etiquetaTitulo.setBorder(new EmptyBorder(8, 0, 6, 0));
		JLabel etiquetaTexto = new JLabel(texto);
		etiquetaTexto.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 10));
		etiquetaTexto.setForeground(Colores.TEXTO_SECUNDARIO);
		for (JLabel etiqueta : new JLabel[] { icono, etiquetaTitulo, etiquetaTexto }) {
			etiqueta.setAlignmentX(Component.CENTER_ALIGNMENT);
			add(etiqueta);
		}
	}
}
