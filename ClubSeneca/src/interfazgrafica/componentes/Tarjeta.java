package interfazgrafica.componentes;

import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.RenderingHints;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

public class Tarjeta extends JPanel {

	private int radio;

	public Tarjeta() {
		radio = 14;
		setOpaque(false);
		setBorder(new EmptyBorder(14, 16, 18, 19));
		setLayout(new GridBagLayout() {
			@Override
			public void addLayoutComponent(Component componente, Object restricciones) {
				if (componente.getClass() == JLabel.class && ((JLabel) componente).getClientProperty("estilo") == null) {
					componente.setFont(Fuentes.ETIQUETA);
					componente.setForeground(new Color(0x475569));
				}
				GridBagConstraints c = new GridBagConstraints();
				c.gridx = 0;
				c.gridy = GridBagConstraints.RELATIVE;
				c.weightx = 1;
				c.fill = GridBagConstraints.HORIZONTAL;
				c.anchor = GridBagConstraints.NORTHWEST;
				c.insets = new Insets(0, 0, 6, 0);
				super.addLayoutComponent(componente, restricciones instanceof GridBagConstraints ? restricciones : c);
			}
		});
	}

	public Tarjeta(String titulo) {
		this();
		JLabel etiqueta = new JLabel(titulo);
		etiqueta.putClientProperty("estilo", Boolean.TRUE);
		etiqueta.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
		etiqueta.setForeground(Colores.TEXTO);
		etiqueta.setBorder(new EmptyBorder(0, 0, 6, 0));
		add(etiqueta);
	}

	@Override
	protected void paintComponent(Graphics g) {
		Graphics2D g2 = (Graphics2D) g.create();
		g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		int ancho = getWidth() - 4;
		int alto = getHeight() - 5;
		g2.setColor(new Color(15, 23, 42, 28));
		g2.fillRoundRect(2, 3, ancho, alto, radio, radio);
		g2.setColor(Color.WHITE);
		g2.fillRoundRect(0, 0, ancho, alto, radio, radio);
		g2.setColor(this instanceof TarjetaOpcion ? new Color(0xE2E8F0) : new Color(0x1E293B));
		g2.drawRoundRect(0, 0, ancho, alto, radio, radio);
		g2.dispose();
	}
}
