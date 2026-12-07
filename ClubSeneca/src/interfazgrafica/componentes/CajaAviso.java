package interfazgrafica.componentes;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

public class CajaAviso extends JLabel {

	public CajaAviso(String texto) {
		super(texto, SwingConstants.CENTER);
		setOpaque(false);
		setFont(new Font(Font.SANS_SERIF, Font.BOLD, 11));
		setForeground(new Color(0x8B5A14));
		setBorder(new EmptyBorder(9, 12, 9, 12));
	}

	public void setTexto(String texto) {
		setText(texto);
	}

	@Override
	protected void paintComponent(Graphics g) {
		Graphics2D g2 = (Graphics2D) g.create();
		g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		g2.setColor(new Color(0xEBDCC8));
		g2.fillRoundRect(0, 0, getWidth(), getHeight(), 6, 6);
		g2.dispose();
		super.paintComponent(g);
	}
}
