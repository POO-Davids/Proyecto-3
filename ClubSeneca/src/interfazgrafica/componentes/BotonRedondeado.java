package interfazgrafica.componentes;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.border.EmptyBorder;

public abstract class BotonRedondeado extends JButton {

	protected Color fondo;
	protected Color borde;
	protected Color colorTexto;

	public BotonRedondeado(String texto, ActionListener accion) {
		super(texto);
		setFont(Fuentes.BOTON);
		setContentAreaFilled(false);
		setBorderPainted(false);
		setFocusPainted(false);
		setOpaque(false);
		setBorder(new EmptyBorder(8, 22, 8, 22));
		setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		if (accion != null) {
			addActionListener(accion);
		}
	}

	@Override
	protected void paintComponent(Graphics g) {
		Graphics2D g2 = (Graphics2D) g.create();
		g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		int alto = getHeight() - 1;
		g2.setColor(getModel().isPressed() ? fondo.darker() : fondo);
		g2.fillRoundRect(0, 0, getWidth() - 1, alto, alto, alto);
		g2.setColor(borde);
		g2.drawRoundRect(0, 0, getWidth() - 1, alto, alto, alto);
		g2.dispose();
		super.paintComponent(g);
	}
}
