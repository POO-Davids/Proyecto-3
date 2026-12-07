package interfazgrafica.componentes;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.Icon;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class DialogoError extends JDialog {

	public DialogoError(JFrame padre, String titulo, String mensaje) {
		super(padre, titulo, true);
		setUndecorated(true);
		JPanel contenido = new JPanel();
		contenido.setBackground(Color.WHITE);
		contenido.setLayout(new BoxLayout(contenido, BoxLayout.Y_AXIS));
		contenido.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(0x1E293B)),
				BorderFactory.createEmptyBorder(22, 28, 22, 28)));
		JLabel icono = new JLabel(new Icon() {
			@Override
			public void paintIcon(Component c, Graphics g, int x, int y) {
				Graphics2D g2 = (Graphics2D) g.create();
				g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
				g2.setColor(new Color(0xF2D4D6));
				g2.fillOval(x, y, 56, 56);
				g2.setColor(Colores.ERROR);
				g2.setStroke(new BasicStroke(2.5f));
				g2.drawLine(x + 18, y + 18, x + 38, y + 38);
				g2.drawLine(x + 38, y + 18, x + 18, y + 38);
				g2.dispose();
			}

			@Override
			public int getIconWidth() {
				return 56;
			}

			@Override
			public int getIconHeight() {
				return 56;
			}
		});
		JLabel etiquetaTitulo = new JLabel(titulo, SwingConstants.CENTER);
		etiquetaTitulo.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 17));
		etiquetaTitulo.setForeground(Colores.TEXTO);
		etiquetaTitulo.setBorder(BorderFactory.createEmptyBorder(14, 0, 10, 0));
		JLabel caja = new JLabel("<html><div style='width:250px'>"
				+ String.valueOf(mensaje).replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\n", "<br>")
				+ "</div></html>");
		caja.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 11));
		caja.setForeground(new Color(0xB91C1C));
		caja.setOpaque(true);
		caja.setBackground(new Color(0xF0D8DA));
		caja.setBorder(BorderFactory.createEmptyBorder(12, 16, 12, 16));
		for (JLabel etiqueta : new JLabel[] { icono, etiquetaTitulo, caja }) {
			etiqueta.setAlignmentX(Component.CENTER_ALIGNMENT);
			contenido.add(etiqueta);
		}
		BotonPrincipal aceptar = new BotonPrincipal("Aceptar", e -> dispose());
		aceptar.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
		aceptar.setAlignmentX(Component.CENTER_ALIGNMENT);
		aceptar.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
		contenido.add(Box.createVerticalStrut(18));
		contenido.add(aceptar);
		setContentPane(contenido);
		getRootPane().setDefaultButton(aceptar);
		pack();
		setSize(new Dimension(400, getHeight()));
		setLocationRelativeTo(padre);
	}

	public void mostrar() {
		setVisible(true);
	}
}
