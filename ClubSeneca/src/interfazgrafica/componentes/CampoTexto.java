package interfazgrafica.componentes;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Insets;
import java.awt.RenderingHints;

import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

public class CampoTexto extends JTextField {

	private String placeholder;

	public CampoTexto(String placeholder) {
		super(12);
		this.placeholder = placeholder == null ? "" : placeholder;
		setOpaque(false);
		setFont(new java.awt.Font(java.awt.Font.SANS_SERIF, java.awt.Font.PLAIN, 11));
		setForeground(Colores.TEXTO);
		setBorder(new EmptyBorder(6, 14, 6, 14));
	}

	public boolean estaVacio() {
		return getText().trim().isEmpty();
	}

	@Override
	protected void paintComponent(Graphics g) {
		Graphics2D g2 = (Graphics2D) g.create();
		g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		int alto = getHeight() - 1;
		g2.setColor(new Color(0xF8FAFC));
		g2.fillRoundRect(0, 0, getWidth() - 1, alto, alto, alto);
		g2.setColor(new Color(0xD0D8E4));
		g2.drawRoundRect(0, 0, getWidth() - 1, alto, alto, alto);
		g2.dispose();
		super.paintComponent(g);
		if (getText().isEmpty() && !placeholder.isEmpty()) {
			Graphics2D g3 = (Graphics2D) g.create();
			g3.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
			g3.setColor(Colores.TEXTO_SECUNDARIO);
			g3.setFont(getFont());
			Insets margen = getInsets();
			int base = (getHeight() - g3.getFontMetrics().getHeight()) / 2 + g3.getFontMetrics().getAscent();
			g3.drawString(placeholder, margen.left, base);
			g3.dispose();
		}
	}
}
