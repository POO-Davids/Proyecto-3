package interfazgrafica.paneles;

import controladores.ControladorSocio;
import interfazgrafica.pantallas.PantallaReservasSocio;
import interfazgrafica.principal.VentanaPrincipal;

public class PanelSocio extends PanelUsuario {

	private PantallaReservasSocio reservas;

	public PanelSocio(VentanaPrincipal ventana, ControladorSocio controlador) {
		super(ventana, controlador);
	}

	@Override
	protected void crearOpciones() {
		super.crearOpciones();
		reservas = new PantallaReservasSocio(this, (ControladorSocio) controlador);
		reservas.putClientProperty("Disponibilidad", (Runnable) reservas::mostrarConsultarDisponibilidadInstalaciones);
		agregarOpcion("Disponibilidad", "Revisa las horas libres de una instalación", reservas);
		reservas.putClientProperty("Reservar instalación", (Runnable) reservas::mostrarReservarInstalacion);
		agregarOpcion("Reservar instalación", "Reserva para un partido de práctica", reservas);
		reservas.putClientProperty("Cancelar reserva", (Runnable) reservas::mostrarCancelarReserva);
		agregarOpcion("Cancelar reserva", "Libera una reserva que ya no usarás", reservas);
		reservas.putClientProperty("Resultado de práctica", (Runnable) reservas::mostrarRegistrarResultadoPartidoPractica);
		agregarOpcion("Resultado de práctica", "Estadísticas por jugador", reservas);
	}
}
