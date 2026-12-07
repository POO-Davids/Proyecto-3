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
import javax.swing.JSeparator;
import javax.swing.SwingConstants;

public class DialogoExito extends JDialog {

	public DialogoExito(JFrame padre, String titulo, String mensaje, String[] detalles) {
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
				g2.setColor(new Color(0xDCFCE7));
				g2.fillOval(x, y, 56, 56);
				g2.setColor(Colores.EXITO);
				g2.setStroke(new BasicStroke(2f));
				g2.drawOval(x + 16, y + 16, 24, 24);
				g2.drawPolyline(new int[] { x + 22, x + 27, x + 35 }, new int[] { y + 28, y + 33, y + 23 }, 3);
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
		etiquetaTitulo.setBorder(BorderFactory.createEmptyBorder(14, 0, 6, 0));
		JLabel etiquetaMensaje = new JLabel("<html><div style='text-align:center;width:300px'>"
				+ mensaje.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;") + "</div></html>", SwingConstants.CENTER);
		etiquetaMensaje.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 11));
		etiquetaMensaje.setForeground(Colores.TEXTO);
		for (JLabel etiqueta : new JLabel[] { icono, etiquetaTitulo, etiquetaMensaje }) {
			etiqueta.setAlignmentX(Component.CENTER_ALIGNMENT);
			contenido.add(etiqueta);
		}
		if (detalles != null && detalles.length > 0) {
			JSeparator separador = new JSeparator();
			separador.setForeground(new Color(0xCBD5E1));
			separador.setMaximumSize(new Dimension(Integer.MAX_VALUE, 1));
			contenido.add(Box.createVerticalStrut(10));
			contenido.add(separador);
			JPanel lista = new JPanel();
			lista.setOpaque(false);
			lista.setLayout(new BoxLayout(lista, BoxLayout.Y_AXIS));
			lista.setBorder(BorderFactory.createEmptyBorder(8, 8, 0, 8));
			for (String detalle : detalles) {
				JLabel linea = new JLabel(detalle.isEmpty() ? " " : detalle);
				linea.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 10).deriveFont(10.5f));
				linea.setForeground(new Color(0x475569));
				linea.setBorder(BorderFactory.createEmptyBorder(3, 0, 3, 0));
				lista.add(linea);
			}
			JPanel contenedor = new JPanel(new java.awt.BorderLayout());
			contenedor.setOpaque(false);
			contenedor.add(lista, java.awt.BorderLayout.WEST);
			contenedor.setAlignmentX(Component.CENTER_ALIGNMENT);
			contenido.add(contenedor);
		}
		BotonPrincipal aceptar = new BotonPrincipal("Aceptar", e -> dispose());
		aceptar.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
		aceptar.setAlignmentX(Component.CENTER_ALIGNMENT);
		aceptar.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
		contenido.add(Box.createVerticalStrut(16));
		contenido.add(aceptar);
		setContentPane(contenido);
		getRootPane().setDefaultButton(aceptar);
		pack();
		setSize(new Dimension(400, Math.min(getHeight(), 640)));
		setLocationRelativeTo(padre);
	}

	public void mostrar() {
		setVisible(true);
	}
}
