package interfazgrafica.pantallas;

import java.awt.FlowLayout;
import java.time.DateTimeException;
import java.time.LocalDate;

import javax.swing.Box;
import javax.swing.JLabel;
import javax.swing.JPanel;

import controladores.ControladorEntrenador;
import excepciones.ClubSenecaException;
import interfazgrafica.componentes.BotonPrincipal;
import interfazgrafica.componentes.BotonSecundario;
import interfazgrafica.componentes.CampoTexto;
import interfazgrafica.componentes.GrupoRadio;
import interfazgrafica.componentes.Tarjeta;
import interfazgrafica.paneles.PanelRol;

public class PantallaSesionesEntrenador extends Pantalla {

	private ControladorEntrenador controlador;

	public PantallaSesionesEntrenador(PanelRol panel, ControladorEntrenador controlador) {
		super(panel, "Sesiones");
		this.controlador = controlador;
	}

	public void mostrarCrearSesionEntrenamiento() {
		titulo = "Crear sesión de entrenamiento";
		Tarjeta formulario = new Tarjeta("Sesión");
		mostrarFormulario("Convoca a un equipo o a jugadores de raqueta", formulario);
		formulario.add(new JLabel("Tipo"));
		GrupoRadio tipo = new GrupoRadio(new String[] { "Equipo", "Raqueta" });
		putClientProperty("Tipo", tipo);
		formulario.add(tipo);
		crearCampo("Id de la instalación");
		crearCampo("Id del equipo convocado o ids de los jugadores (coma)");
		crearCampo("Fecha");
		crearCampo("Hora de inicio (0-23)");
		crearCampo("Duración (minutos)");
		JPanel botones = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 4));
		botones.setOpaque(false);
		botones.add(new BotonSecundario("Limpiar", e -> limpiar()));
		botones.add(Box.createHorizontalStrut(10));
		botones.add(new BotonPrincipal("Crear sesión", e -> ejecutarCrearSesionEntrenamiento()));
		formulario.add(botones);
	}

	private void ejecutarCrearSesionEntrenamiento() {
		try {
			String tipo = ((GrupoRadio) getClientProperty("Tipo")).getSeleccion().toLowerCase();
			LocalDate fecha = leerFecha((CampoTexto) getClientProperty("Fecha"));
			int horaInicio = leerEntero((CampoTexto) getClientProperty("Hora de inicio (0-23)"));
			int duracion = leerEntero((CampoTexto) getClientProperty("Duración (minutos)"));
			String[] convocados = leerLista((CampoTexto) getClientProperty("Id del equipo convocado o ids de los jugadores (coma)"));
			String idInstalacion = ((CampoTexto) getClientProperty("Id de la instalación")).getText().trim();
			controlador.crearSesionEntrenamiento(tipo, fecha, horaInicio, duracion, idInstalacion, convocados);
			mostrarExito("Sesión creada", "La sesión de entrenamiento quedó programada.\nFecha: " + fecha + "\nHora de inicio: " + horaInicio
					+ "\nInstalación: " + idInstalacion);
		} catch (ClubSenecaException e) {
			mostrarError(e);
		} catch (NumberFormatException | DateTimeException e) {
			mostrarErrorFormato(e.getMessage());
		}
	}

	public void mostrarRegistrarAsistencia() {
		titulo = "Registrar asistencia";
		Tarjeta formulario = new Tarjeta("Asistencia");
		mostrarFormulario("Marca la asistencia de un jugador convocado", formulario);
		crearCampo("Id de la sesión");
		crearCampo("Id del jugador");
		formulario.add(new JLabel("Estado"));
		GrupoRadio estado = new GrupoRadio(new String[] { "Asistió", "Llegó tarde", "Faltó" });
		putClientProperty("Estado", estado);
		formulario.add(estado);
		JPanel botones = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 4));
		botones.setOpaque(false);
		botones.add(new BotonSecundario("Limpiar", e -> limpiar()));
		botones.add(Box.createHorizontalStrut(10));
		botones.add(new BotonPrincipal("Registrar", e -> ejecutarRegistrarAsistencia()));
		formulario.add(botones);
	}

	private void ejecutarRegistrarAsistencia() {
		try {
			String idSesion = ((CampoTexto) getClientProperty("Id de la sesión")).getText().trim();
			String idJugador = ((CampoTexto) getClientProperty("Id del jugador")).getText().trim();
			String estado = ((GrupoRadio) getClientProperty("Estado")).getSeleccion().toLowerCase();
			controlador.registrarAsistencia(idSesion, idJugador, estado);
			mostrarExito("Asistencia registrada", "La asistencia quedó registrada.\nJugador: " + idJugador + "\nEstado: " + estado);
		} catch (ClubSenecaException e) {
			mostrarError(e);
		}
	}

	public void mostrarRegistrarEvaluacion() {
		titulo = "Registrar evaluación";
		Tarjeta formulario = new Tarjeta("Evaluación");
		mostrarFormulario("Evalúa a un jugador que asistió a la sesión", formulario);
		crearCampo("Id de la sesión");
		crearCampo("Id del jugador");
		crearCampo("Evaluación (1 a 5)");
		crearCampo("Comentario");
		JPanel botones = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 4));
		botones.setOpaque(false);
		botones.add(new BotonSecundario("Limpiar", e -> limpiar()));
		botones.add(Box.createHorizontalStrut(10));
		botones.add(new BotonPrincipal("Registrar", e -> ejecutarRegistrarEvaluacion()));
		formulario.add(botones);
	}

	private void ejecutarRegistrarEvaluacion() {
		try {
			String idSesion = ((CampoTexto) getClientProperty("Id de la sesión")).getText().trim();
			String idJugador = ((CampoTexto) getClientProperty("Id del jugador")).getText().trim();
			int evaluacion = leerEntero((CampoTexto) getClientProperty("Evaluación (1 a 5)"));
			controlador.registrarEvaluacion(idSesion, idJugador, evaluacion, ((CampoTexto) getClientProperty("Comentario")).getText().trim());
			mostrarExito("Evaluación registrada", "La evaluación quedó registrada.\nJugador: " + idJugador + "\nEvaluación: " + evaluacion);
		} catch (ClubSenecaException e) {
			mostrarError(e);
		} catch (NumberFormatException | DateTimeException e) {
			mostrarErrorFormato(e.getMessage());
		}
	}
}
