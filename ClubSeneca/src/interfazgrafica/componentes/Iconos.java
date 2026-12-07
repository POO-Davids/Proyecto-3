package interfazgrafica.componentes;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Component;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.Arc2D;
import java.awt.geom.Path2D;

import javax.swing.Icon;

public class Iconos {

	public static Icon crear(String nombre, int tamano, Color color) {
		return new Icon() {
			@Override
			public void paintIcon(Component c, Graphics g, int x, int y) {
				Graphics2D g2 = (Graphics2D) g.create();
				g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
				g2.setRenderingHint(RenderingHints.KEY_STROKE_CONTROL, RenderingHints.VALUE_STROKE_PURE);
				g2.translate(x, y);
				g2.scale(tamano / 16.0, tamano / 16.0);
				g2.setColor(color);
				g2.setStroke(new BasicStroke(1.7f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
				switch (nombre == null ? "" : nombre) {
				case "pastel":
					g2.drawOval(1, 1, 14, 14);
					g2.fill(new Arc2D.Double(1, 1, 14, 14, 90, -90, Arc2D.PIE));
					break;
				case "barras":
					g2.fillRect(1, 8, 3, 7);
					g2.fillRect(6, 3, 3, 12);
					g2.fillRect(11, 6, 3, 9);
					g2.drawLine(0, 15, 15, 15);
					break;
				case "lineas":
					Path2D linea = new Path2D.Double();
					linea.moveTo(1, 13);
					linea.lineTo(6, 7);
					linea.lineTo(9, 10);
					linea.lineTo(15, 3);
					g2.draw(linea);
					g2.drawLine(11, 3, 15, 3);
					g2.drawLine(15, 3, 15, 7);
					break;
				case "trofeo":
					g2.drawArc(4, -5, 8, 14, 180, 180);
					g2.drawLine(4, 2, 12, 2);
					g2.drawArc(1, 2, 4, 4, 90, 180);
					g2.drawArc(11, 2, 4, 4, 270, 180);
					g2.drawLine(8, 9, 8, 12);
					g2.fillRect(4, 12, 8, 3);
					break;
				case "filtro":
					for (int i = 0; i < 3; i++) {
						g2.fillRect(1, 3 + i * 5, 2, 2);
						g2.fillRect(5, 3 + i * 5, 10, 2);
					}
					break;
				default:
					g2.drawRoundRect(1, 1, 14, 14, 4, 4);
				}
				g2.dispose();
			}

			@Override
			public int getIconWidth() {
				return tamano;
			}

			@Override
			public int getIconHeight() {
				return tamano;
			}
		};
	}
}
