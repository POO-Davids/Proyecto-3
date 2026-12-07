package interfazgrafica.pantallasadministrador;

import java.awt.GridLayout;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JPanel;

import controladores.ControladorAdministrador;
import interfazgrafica.componentes.TarjetaOpcion;
import interfazgrafica.paneles.PanelAdministrador;
import interfazgrafica.pantallas.Pantalla;

public abstract class PantallaAdministrador extends Pantalla {

	protected String seccion;
	protected ControladorAdministrador controlador;
	private List<TarjetaOpcion> opcionesSeccion;

	public PantallaAdministrador(PanelAdministrador panel, ControladorAdministrador controlador, String seccion) {
		super(panel, seccion);
		this.controlador = controlador;
		this.seccion = seccion;
		opcionesSeccion = new ArrayList<>();
		setName(seccion);
	}

	public void mostrarSeccion() {
		titulo = seccion;
		Object descripcion = getClientProperty("descripcion:" + seccion);
		mostrarFormulario(descripcion == null ? "" : descripcion.toString(), null);
		opcionesSeccion.clear();
		JPanel rejilla = new JPanel(new GridLayout(0, 2, 14, 14));
		rejilla.setOpaque(false);
		String[] opciones = getOpciones();
		String[] iconos = getIconos();
		for (int i = 0; i < opciones.length; i++) {
			String opcion = opciones[i];
			String icono = iconos != null && i < iconos.length ? iconos[i] : null;
			TarjetaOpcion tarjeta = new TarjetaOpcion(opcion, "", icono, () -> {
				limpiar();
				((Runnable) getClientProperty(opcion)).run();
			});
			opcionesSeccion.add(tarjeta);
			rejilla.add(tarjeta);
		}
		add(rejilla);
		revalidate();
		repaint();
	}

	protected abstract String[] getOpciones();

	protected String[] getIconos() {
		return new String[0];
	}
}
