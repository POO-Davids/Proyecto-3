package interfazgrafica.componentes;

import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSeparator;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

public class BarraLateral extends JPanel {

	private JLabel titulo;
	private List<JButton> opciones;
	private JButton opcionActiva;

	{
		setPreferredSize(new Dimension(220, 0));
		setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
		setBorder(new EmptyBorder(14, 8, 12, 8));
		titulo = new JLabel();
		titulo.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 12));
		titulo.setForeground(new Color(0x8CA4CF));
		titulo.setBorder(new EmptyBorder(0, 8, 10, 0));
		titulo.setAlignmentX(Component.LEFT_ALIGNMENT);
		opciones = new ArrayList<>();
	}

	public void setMenu(String titulo, String[] opciones, Consumer<String> alElegir) {
		removeAll();
		this.opciones.clear();
		opcionActiva = null;
		this.titulo.setText(titulo);
		add(this.titulo);
		for (String opcion : opciones) {
			JButton boton = new JButton(opcion);
			boton.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 12).deriveFont(12.5f));
			boton.setForeground(Color.WHITE);
			boton.setHorizontalAlignment(SwingConstants.LEFT);
			boton.setContentAreaFilled(false);
			boton.setBorderPainted(false);
			boton.setFocusPainted(false);
			boton.setOpaque(false);
			boton.setBorder(new EmptyBorder(6, 12, 6, 8));
			boton.setAlignmentX(Component.LEFT_ALIGNMENT);
			boton.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
			boton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
			boton.addActionListener(e -> alElegir.accept(opcion));
			this.opciones.add(boton);
			add(boton);
			add(Box.createVerticalStrut(2));
		}
		revalidate();
		repaint();
	}

	public void marcarActiva(String opcion) {
		opcionActiva = null;
		for (JButton boton : opciones) {
			if (boton.getText().equals(opcion)) {
				opcionActiva = boton;
			}
		}
		repaint();
	}

	public void setAlCerrarSesion(Runnable accion) {
		add(Box.createVerticalGlue());
		JSeparator separador = new JSeparator();
		separador.setForeground(new Color(0x47516E));
		separador.setBackground(Colores.BARRA_LATERAL);
		separador.setMaximumSize(new Dimension(Integer.MAX_VALUE, 1));
		separador.setAlignmentX(Component.LEFT_ALIGNMENT);
		add(separador);
		add(Box.createVerticalStrut(8));
		JButton cerrar = new JButton("Cerrar sesión");
		cerrar.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 12).deriveFont(12.5f));
		cerrar.setForeground(Color.WHITE);
		cerrar.setHorizontalAlignment(SwingConstants.LEFT);
		cerrar.setContentAreaFilled(false);
		cerrar.setBorderPainted(false);
		cerrar.setFocusPainted(false);
		cerrar.setOpaque(false);
		cerrar.setBorder(new EmptyBorder(8, 12, 8, 8));
		cerrar.setAlignmentX(Component.LEFT_ALIGNMENT);
		cerrar.setMaximumSize(new Dimension(Integer.MAX_VALUE, 34));
		cerrar.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		cerrar.addActionListener(e -> accion.run());
		add(cerrar);
		revalidate();
		repaint();
	}

	public void limpiar() {
		removeAll();
		opciones.clear();
		opcionActiva = null;
		titulo.setText("");
		revalidate();
		repaint();
	}

	@Override
	protected void paintComponent(Graphics g) {
		Graphics2D g2 = (Graphics2D) g.create();
		g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		g2.setColor(Colores.BARRA_LATERAL);
		g2.fillRect(0, 0, getWidth(), getHeight());
		if (opcionActiva != null) {
			Rectangle zona = opcionActiva.getBounds();
			g2.setColor(Colores.OPCION_ACTIVA);
			g2.fillRoundRect(zona.x, zona.y, zona.width, zona.height, 10, 10);
		}
		g2.dispose();
	}
}
