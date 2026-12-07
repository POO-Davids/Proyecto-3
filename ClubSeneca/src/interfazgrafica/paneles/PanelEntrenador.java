package interfazgrafica.paneles;

import controladores.ControladorEntrenador;
import interfazgrafica.pantallas.PantallaSesionesEntrenador;
import interfazgrafica.principal.VentanaPrincipal;

public class PanelEntrenador extends PanelEmpleado {

	private PantallaSesionesEntrenador sesiones;

	public PanelEntrenador(VentanaPrincipal ventana, ControladorEntrenador controlador) {
		super(ventana, controlador);
	}

	@Override
	protected void crearOpciones() {
		super.crearOpciones();
		sesiones = new PantallaSesionesEntrenador(this, (ControladorEntrenador) controlador);
		sesiones.putClientProperty("Crear sesión", (Runnable) sesiones::mostrarCrearSesionEntrenamiento);
		agregarOpcion("Crear sesión", "Convoca a un equipo o a jugadores de raqueta", sesiones);
		sesiones.putClientProperty("Registrar asistencia", (Runnable) sesiones::mostrarRegistrarAsistencia);
		agregarOpcion("Registrar asistencia", "Marca la asistencia de un jugador convocado", sesiones);
		sesiones.putClientProperty("Registrar evaluación", (Runnable) sesiones::mostrarRegistrarEvaluacion);
		agregarOpcion("Registrar evaluación", "Evalúa a un jugador que asistió a la sesión", sesiones);
	}
}
