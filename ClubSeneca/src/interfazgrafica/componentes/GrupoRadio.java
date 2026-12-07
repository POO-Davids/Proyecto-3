package interfazgrafica.componentes;

import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

import javax.swing.ButtonGroup;
import javax.swing.Icon;
import javax.swing.JPanel;
import javax.swing.JRadioButton;

public class GrupoRadio extends JPanel {

	private ButtonGroup grupo;

	public GrupoRadio(String[] opciones) {
		super(new FlowLayout(FlowLayout.LEFT, 0, 0));
		setOpaque(false);
		grupo = new ButtonGroup();
		Icon vacio = new Icon() {
			@Override
			public void paintIcon(Component c, Graphics g, int x, int y) {
				Graphics2D g2 = (Graphics2D) g.create();
				g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
				g2.setColor(Colores.TEXTO);
				g2.drawOval(x + 1, y + 1, 14, 14);
				g2.dispose();
			}

			@Override
			public int getIconWidth() {
				return 17;
			}

			@Override
			public int getIconHeight() {
				return 17;
			}
		};
		Icon lleno = new Icon() {
			@Override
			public void paintIcon(Component c, Graphics g, int x, int y) {
				Graphics2D g2 = (Graphics2D) g.create();
				g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
				g2.setColor(Colores.TEXTO);
				g2.fillOval(x + 1, y + 1, 15, 15);
				g2.setColor(java.awt.Color.WHITE);
				g2.fillOval(x + 6, y + 6, 5, 5);
				g2.dispose();
			}

			@Override
			public int getIconWidth() {
				return 17;
			}

			@Override
			public int getIconHeight() {
				return 17;
			}
		};
		for (int i = 0; i < opciones.length; i++) {
			JRadioButton radio = new JRadioButton(opciones[i]);
			radio.setActionCommand(opciones[i]);
			radio.setOpaque(false);
			radio.setFocusPainted(false);
			radio.setIcon(vacio);
			radio.setSelectedIcon(lleno);
			radio.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 11));
			radio.setForeground(Colores.TEXTO);
			radio.setIconTextGap(6);
			radio.setBorder(new javax.swing.border.EmptyBorder(2, 0, 2, 26));
			radio.setSelected(i == 0);
			grupo.add(radio);
			add(radio);
		}
	}

	public String getSeleccion() {
		return grupo.getSelection() == null ? "" : grupo.getSelection().getActionCommand();
	}
}
