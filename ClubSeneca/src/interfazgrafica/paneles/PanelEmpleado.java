package interfazgrafica.paneles;

import controladores.ControladorEmpleado;
import interfazgrafica.pantallas.PantallaOpcionesEmpleado;
import interfazgrafica.principal.VentanaPrincipal;

public class PanelEmpleado extends PanelUsuario {

	private PantallaOpcionesEmpleado opcionesEmpleado;

	public PanelEmpleado(VentanaPrincipal ventana, ControladorEmpleado controlador) {
		super(ventana, controlador);
	}

	@Override
	protected void crearOpciones() {
		super.crearOpciones();
		opcionesEmpleado = new PantallaOpcionesEmpleado(this, (ControladorEmpleado) controlador);
		opcionesEmpleado.putClientProperty("Compartir código", (Runnable) opcionesEmpleado::mostrarCompartirCodigoDescuento);
		agregarOpcion("Compartir código", "Comparte tu código de tienda con un socio", opcionesEmpleado);
		opcionesEmpleado.putClientProperty("Cambio de turno", (Runnable) opcionesEmpleado::mostrarSolicitarCambioTurno);
		agregarOpcion("Cambio de turno", "Indica el nuevo turno para la fecha", opcionesEmpleado);
		opcionesEmpleado.putClientProperty("Sugerir artículo", (Runnable) opcionesEmpleado::mostrarSugerirArticulo);
		agregarOpcion("Sugerir artículo", "Propón un artículo nuevo para la tienda o la cafetería", opcionesEmpleado);
	}
}
