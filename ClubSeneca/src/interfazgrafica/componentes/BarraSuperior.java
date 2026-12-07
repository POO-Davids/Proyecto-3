package interfazgrafica.componentes;

import java.awt.BasicStroke;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

import javax.swing.Icon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

public class BarraSuperior extends JPanel {

	private JLabel etiquetaUsuario;

	public BarraSuperior() {
		super(new BorderLayout());
		setPreferredSize(new Dimension(0, 48));
		setBorder(new EmptyBorder(0, 16, 0, 60));
		JLabel marca = new JLabel("Club Séneca", new Icon() {
			@Override
			public void paintIcon(Component c, Graphics g, int x, int y) {
				Graphics2D g2 = (Graphics2D) g.create();
				g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
				g2.setColor(Color.WHITE);
				g2.setStroke(new BasicStroke(1.8f));
				g2.drawArc(x + 4, y - 6, 12, 18, 180, 180);
				g2.drawLine(x + 4, y + 3, x + 16, y + 3);
				g2.drawArc(x, y + 3, 6, 6, 90, 180);
				g2.drawArc(x + 14, y + 3, 6, 6, 270, 180);
				g2.drawLine(x + 10, y + 12, x + 10, y + 16);
				g2.fillRect(x + 5, y + 16, 11, 3);
				g2.dispose();
			}

			@Override
			public int getIconWidth() {
				return 21;
			}

			@Override
			public int getIconHeight() {
				return 19;
			}
		}, SwingConstants.LEFT);
		marca.setFont(Fuentes.BARRA);
		marca.setForeground(Color.WHITE);
		marca.setIconTextGap(9);
		etiquetaUsuario = new JLabel("", new Icon() {
			@Override
			public void paintIcon(Component c, Graphics g, int x, int y) {
				Graphics2D g2 = (Graphics2D) g.create();
				g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
				g2.setColor(Color.WHITE);
				g2.setStroke(new BasicStroke(1.8f));
				g2.drawOval(x + 5, y + 1, 8, 8);
				g2.drawRoundRect(x + 2, y + 11, 14, 8, 8, 8);
				g2.dispose();
			}

			@Override
			public int getIconWidth() {
				return 18;
			}

			@Override
			public int getIconHeight() {
				return 20;
			}
		}, SwingConstants.RIGHT);
		etiquetaUsuario.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
		etiquetaUsuario.setForeground(Color.WHITE);
		etiquetaUsuario.setIconTextGap(7);
		add(marca, BorderLayout.WEST);
		add(etiquetaUsuario, BorderLayout.EAST);
	}

	public void setUsuario(String nombre) {
		etiquetaUsuario.setText(nombre);
	}

	@Override
	protected void paintComponent(Graphics g) {
		g.setColor(Colores.BARRA_SUPERIOR);
		g.fillRect(0, 0, getWidth(), getHeight());
	}
}
