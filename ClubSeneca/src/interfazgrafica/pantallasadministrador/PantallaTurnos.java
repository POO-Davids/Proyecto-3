package interfazgrafica.pantallasadministrador;

import java.awt.FlowLayout;
import java.time.DateTimeException;
import java.util.List;

import javax.swing.Box;
import javax.swing.JLabel;
import javax.swing.JPanel;

import controladores.ControladorAdministrador;
import excepciones.ClubSenecaException;
import instalaciones.Instalacion;
import interfazgrafica.componentes.BotonPrincipal;
import interfazgrafica.componentes.BotonSecundario;
import interfazgrafica.componentes.CampoTexto;
import interfazgrafica.componentes.GrupoRadio;
import interfazgrafica.componentes.SelectorHoras;
import interfazgrafica.componentes.Tarjeta;
import interfazgrafica.paneles.PanelAdministrador;
import usuarios.SolicitudCambioTurno;

public class PantallaTurnos extends PantallaAdministrador {

	public PantallaTurnos(PanelAdministrador panel, ControladorAdministrador controlador) {
		super(panel, controlador, "Gestionar turnos");
		putClientProperty("Asignar turno", (Runnable) this::mostrarAsignarTurno);
		putClientProperty("Consultar solicitudes de cambio de turno", (Runnable) this::mostrarSolicitudesCambioTurno);
		putClientProperty("Resolver cambio de turno", (Runnable) this::mostrarSolicitudesCambioTurno);
	}

	public void mostrarAsignarTurno() {
		titulo = "Asignar turno";
		Tarjeta formulario = new Tarjeta("Turno");
		mostrarFormulario("Define las horas de un empleado", formulario);
		crearCampo("Username del empleado");
		crearCampo("Fecha (yyyy-MM-dd)");
		formulario.add(new JLabel("Horas del turno"));
		SelectorHoras horas = new SelectorHoras();
		putClientProperty("Horas del turno", horas);
		formulario.add(horas);
		JPanel botones = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 4));
		botones.setOpaque(false);
		botones.add(new BotonSecundario("Limpiar", e -> limpiar()));
		botones.add(Box.createHorizontalStrut(10));
		botones.add(new BotonPrincipal("Asignar turno", e -> ejecutarAsignarTurno()));
		formulario.add(botones);
	}

	private void ejecutarAsignarTurno() {
		try {
			String empleado = ((CampoTexto) getClientProperty("Username del empleado")).getText().trim();
			controlador.asignarTurno(empleado, leerFecha((CampoTexto) getClientProperty("Fecha (yyyy-MM-dd)")),
					((SelectorHoras) getClientProperty("Horas del turno")).getHorario());
			mostrarExito("Turno asignado", "El turno quedó asignado.\nEmpleado: " + empleado);
		} catch (ClubSenecaException e) {
			mostrarError(e);
		} catch (NumberFormatException | DateTimeException e) {
			mostrarErrorFormato(e.getMessage());
		}
	}

	public void mostrarSolicitudesCambioTurno() {
		titulo = "Solicitudes de cambio de turno";
		Tarjeta formulario = new Tarjeta("Resolver solicitud");
		mostrarFormulario("Consulta y resuelve las solicitudes pendientes", formulario);
		crearCampo("Id de la solicitud");
		formulario.add(new JLabel("¿Aprobar la solicitud?"));
		GrupoRadio decision = new GrupoRadio(new String[] { "Aprobar", "Rechazar" });
		putClientProperty("¿Aprobar la solicitud?", decision);
		formulario.add(decision);
		JPanel botones = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 4));
		botones.setOpaque(false);
		botones.add(new BotonSecundario("Limpiar", e -> {
			limpiar();
			ejecutarConsultarSolicitudesCambioTurno();
		}));
		botones.add(Box.createHorizontalStrut(10));
		botones.add(new BotonPrincipal("Resolver", e -> ejecutarResolverCambioTurno()));
		formulario.add(botones);
		ejecutarConsultarSolicitudesCambioTurno();
	}

	private void ejecutarConsultarSolicitudesCambioTurno() {
		List<SolicitudCambioTurno> solicitudes = controlador.consultarSolicitudesCambioTurno();
		if (solicitudes.isEmpty()) {
			mostrarEstadoVacio("No hay solicitudes pendientes", "Las solicitudes de los empleados aparecerán aquí.");
			return;
		}
		StringBuilder texto = new StringBuilder("Solicitud | Empleado | Fecha | Horas\n");
		for (SolicitudCambioTurno solicitud : solicitudes) {
			texto.append(solicitud.getIdSolicitud()).append(" | ").append(solicitud.getEmpleado().getUsername()).append(" (")
					.append(solicitud.getEmpleado().getTipo()).append(") | ").append(solicitud.getFecha()).append(" | ")
					.append(Instalacion.horasComoTexto(solicitud.getTurno())).append("\n");
		}
		mostrarResultado("Solicitudes pendientes", texto.toString());
	}

	private void ejecutarResolverCambioTurno() {
		try {
			String idSolicitud = ((CampoTexto) getClientProperty("Id de la solicitud")).getText().trim();
			boolean aprobar = ((GrupoRadio) getClientProperty("¿Aprobar la solicitud?")).getSeleccion().equals("Aprobar");
			Boolean aprobada = controlador.resolverCambioTurno(idSolicitud, aprobar);
			mostrarExito(Boolean.TRUE.equals(aprobada) ? "Solicitud aprobada" : "Solicitud rechazada",
					"La solicitud fue resuelta.\nSolicitud: " + idSolicitud);
			ejecutarConsultarSolicitudesCambioTurno();
		} catch (ClubSenecaException e) {
			mostrarError(e);
		}
	}

	@Override
	protected String[] getOpciones() {
		return new String[] { "Asignar turno", "Consultar solicitudes de cambio de turno", "Resolver cambio de turno" };
	}
}
