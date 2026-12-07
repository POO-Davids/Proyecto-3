package interfazgrafica.componentes;

import java.awt.Cursor;
import java.awt.Font;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

public class TarjetaOpcion extends Tarjeta {

	private String titulo;
	private String descripcion;
	private String icono;

	public TarjetaOpcion(String titulo, String descripcion, Runnable accion) {
		this(titulo, descripcion, null, accion);
	}

	public TarjetaOpcion(String titulo, String descripcion, String icono, Runnable accion) {
		super();
		this.titulo = titulo;
		this.descripcion = descripcion;
		this.icono = icono;
		if (this.icono != null) {
			JLabel imagen = new JLabel(Iconos.crear(this.icono, 16, Colores.TEXTO));
			imagen.setName("icono:" + this.icono);
			imagen.setHorizontalAlignment(SwingConstants.LEFT);
			imagen.setBorder(new EmptyBorder(4, 2, 0, 0));
			add(imagen);
		}
		JLabel etiqueta = new JLabel(this.titulo);
		etiqueta.putClientProperty("estilo", Boolean.TRUE);
		etiqueta.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 11));
		etiqueta.setForeground(Colores.TEXTO);
		etiqueta.setBorder(new EmptyBorder(this.icono == null ? 30 : 10, 2, 4, 0));
		add(etiqueta);
		if (this.descripcion != null && !this.descripcion.isEmpty()) {
			setToolTipText(this.descripcion);
		}
		setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				accion.run();
			}
		});
	}
}
