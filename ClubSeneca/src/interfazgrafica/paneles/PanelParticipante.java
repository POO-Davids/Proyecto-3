package interfazgrafica.paneles;

import controladores.ControladorParticipante;
import interfazgrafica.pantallas.PantallaTorneosParticipante;
import interfazgrafica.principal.VentanaPrincipal;

public class PanelParticipante extends PanelRol {

	private PantallaTorneosParticipante torneos;

	public PanelParticipante(VentanaPrincipal ventana, ControladorParticipante controlador) {
		super(ventana, controlador, "Menu " + controlador.getRol());
	}

	@Override
	protected void crearOpciones() {
		torneos = new PantallaTorneosParticipante(this, (ControladorParticipante) controlador);
		torneos.putClientProperty("Consultar torneos", (Runnable) torneos::mostrarConsultarTorneos);
		agregarOpcion("Consultar torneos", "Encuentra los torneos del Club Seneca", torneos);
		torneos.putClientProperty("Consultar Detalle", (Runnable) torneos::mostrarConsultarDetalleTorneo);
		agregarOpcion("Consultar Detalle", "Consulta la información de un torneo", torneos);
		torneos.putClientProperty("Inscribirme en un torneo", (Runnable) torneos::mostrarInscribirse);
		agregarOpcion("Inscribirme en un torneo", "Completa los datos para participar en un torneo", torneos);
		torneos.putClientProperty("Retirarme de un torneo", (Runnable) torneos::mostrarRetirarse);
		agregarOpcion("Retirarme de un torneo", "Gestiona la cancelación de tu inscripción", torneos);
	}
}
