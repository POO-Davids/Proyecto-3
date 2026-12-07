package interfazgrafica.pantallas;

import java.awt.FlowLayout;
import java.time.DateTimeException;
import java.util.ArrayList;
import java.util.List;

import javax.swing.Box;
import javax.swing.JLabel;
import javax.swing.JPanel;

import controladores.ControladorSocio;
import estadisticas.Estadistica;
import estadisticas.EstadisticaTenisMesa;
import estadisticas.EstadisticaTenisPadel;
import excepciones.ClubSenecaException;
import interfazgrafica.componentes.BotonDestructivo;
import interfazgrafica.componentes.BotonPrincipal;
import interfazgrafica.componentes.BotonSecundario;
import interfazgrafica.componentes.CampoTexto;
import interfazgrafica.componentes.GrupoRadio;
import interfazgrafica.componentes.Tarjeta;
import interfazgrafica.paneles.PanelRol;

public class PantallaReservasSocio extends Pantalla {

	private ControladorSocio controlador;

	public PantallaReservasSocio(PanelRol panel, ControladorSocio controlador) {
		super(panel, "Reservas");
		this.controlador = controlador;
	}

	public void mostrarConsultarDisponibilidadInstalaciones() {
		titulo = "Consultar disponibilidad de instalaciones";
		Tarjeta formulario = new Tarjeta("Búsqueda");
		mostrarFormulario("Revisa las horas libres de una instalación", formulario);
		crearCampo("Tipo (tenis, padel, mesa, grupal)");
		crearCampo("Fecha (yyyy-MM-dd)");
		JPanel botones = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 4));
		botones.setOpaque(false);
		botones.add(new BotonSecundario("Limpiar", e -> limpiar()));
		botones.add(Box.createHorizontalStrut(10));
		botones.add(new BotonPrincipal("Consultar", e -> ejecutarConsultarDisponibilidadInstalaciones()));
		formulario.add(botones);
	}

	private void ejecutarConsultarDisponibilidadInstalaciones() {
		CampoTexto campoTipo = (CampoTexto) getClientProperty("Tipo (tenis, padel, mesa, grupal)");
		CampoTexto campoFecha = (CampoTexto) getClientProperty("Fecha (yyyy-MM-dd)");
		try {
			mostrarResultado("Disponibilidad", controlador.consultarDisponibilidadInstalaciones(campoTipo.getText().trim(), leerFecha(campoFecha)));
		} catch (NumberFormatException | DateTimeException e) {
			mostrarErrorFormato(e.getMessage());
		}
	}

	public void mostrarReservarInstalacion() {
		titulo = "Reservar instalación";
		Tarjeta formulario = new Tarjeta("Reserva");
		mostrarFormulario("Reserva para un partido de práctica", formulario);
		crearCampo("Id de la instalación");
		crearCampo("Fecha (yyyy-MM-dd)");
		crearCampo("Horas (ej. 8-11,14)");
		formulario.add(new JLabel("Modalidad"));
		GrupoRadio modalidad = new GrupoRadio(new String[] { "Sencillos", "Dobles" });
		putClientProperty("Modalidad", modalidad);
		formulario.add(modalidad);
		crearCampo("Ids jugadores equipo 1");
		crearCampo("Ids jugadores equipo 2");
		JPanel botones = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 4));
		botones.setOpaque(false);
		botones.add(new BotonSecundario("Limpiar", e -> limpiar()));
		botones.add(Box.createHorizontalStrut(10));
		botones.add(new BotonPrincipal("Reservar", e -> ejecutarReservarInstalacion()));
		formulario.add(botones);
	}

	private void ejecutarReservarInstalacion() {
		try {
			String idInstalacion = ((CampoTexto) getClientProperty("Id de la instalación")).getText().trim();
			controlador.reservarInstalacion(idInstalacion, leerFecha((CampoTexto) getClientProperty("Fecha (yyyy-MM-dd)")),
					leerEnteros((CampoTexto) getClientProperty("Horas (ej. 8-11,14)")),
					((GrupoRadio) getClientProperty("Modalidad")).getSeleccion().toLowerCase(),
					leerLista((CampoTexto) getClientProperty("Ids jugadores equipo 1")),
					leerLista((CampoTexto) getClientProperty("Ids jugadores equipo 2")));
			mostrarExito("Reserva creada", "La reserva quedó registrada.\nInstalación: " + idInstalacion);
		} catch (ClubSenecaException e) {
			mostrarError(e);
		} catch (NumberFormatException | DateTimeException e) {
			mostrarErrorFormato(e.getMessage());
		}
	}

	public void mostrarCancelarReserva() {
		titulo = "Cancelar reserva";
		Tarjeta formulario = new Tarjeta("Reserva");
		mostrarFormulario("Libera una reserva que ya no usarás", formulario);
		crearCampo("Id de la reserva");
		JPanel botones = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 4));
		botones.setOpaque(false);
		botones.add(new BotonSecundario("Limpiar", e -> limpiar()));
		botones.add(Box.createHorizontalStrut(10));
		botones.add(new BotonDestructivo("Cancelar reserva", e -> ejecutarCancelarReserva()));
		formulario.add(botones);
	}

	private void ejecutarCancelarReserva() {
		try {
			String idReserva = ((CampoTexto) getClientProperty("Id de la reserva")).getText().trim();
			controlador.cancelarReserva(idReserva);
			mostrarExito("Reserva cancelada", "La reserva fue cancelada.\nReserva: " + idReserva);
		} catch (ClubSenecaException e) {
			mostrarError(e);
		}
	}

	public void mostrarRegistrarResultadoPartidoPractica() {
		titulo = "Registrar resultado de partido de práctica";
		Tarjeta formulario = new Tarjeta("Partido");
		mostrarFormulario("Estadísticas por jugador", formulario);
		crearCampo("Id del partido");
		formulario.add(new JLabel("Disciplina"));
		GrupoRadio disciplina = new GrupoRadio(new String[] { "Tenis", "Padel", "Mesa" });
		putClientProperty("Disciplina", disciplina);
		formulario.add(disciplina);
		crearCampo("Ids de los jugadores (separados por coma)");
		crearCampo("Sets ganados (uno por jugador)");
		crearCampo("Games ganados o puntos totales en mesa (uno por jugador)");
		crearCampo("Aces (uno por jugador, tenis o padel)");
		crearCampo("Errores no forzados (uno por jugador, tenis o padel)");
		JPanel botones = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 4));
		botones.setOpaque(false);
		botones.add(new BotonSecundario("Limpiar", e -> limpiar()));
		botones.add(Box.createHorizontalStrut(10));
		botones.add(new BotonPrincipal("Registrar resultado", e -> ejecutarRegistrarResultadoPartidoPractica()));
		formulario.add(botones);
	}

	private void ejecutarRegistrarResultadoPartidoPractica() {
		try {
			String idPartido = ((CampoTexto) getClientProperty("Id del partido")).getText().trim();
			boolean mesa = ((GrupoRadio) getClientProperty("Disciplina")).getSeleccion().equals("Mesa");
			String[] jugadores = leerLista((CampoTexto) getClientProperty("Ids de los jugadores (separados por coma)"));
			int[] sets = leerEnteros((CampoTexto) getClientProperty("Sets ganados (uno por jugador)"));
			int[] games = leerEnteros((CampoTexto) getClientProperty("Games ganados o puntos totales en mesa (uno por jugador)"));
			int[] aces = mesa ? new int[jugadores.length] : leerEnteros((CampoTexto) getClientProperty("Aces (uno por jugador, tenis o padel)"));
			int[] errores = mesa ? new int[jugadores.length]
					: leerEnteros((CampoTexto) getClientProperty("Errores no forzados (uno por jugador, tenis o padel)"));
			if (sets.length != jugadores.length || games.length != jugadores.length || aces.length != jugadores.length
					|| errores.length != jugadores.length) {
				mostrarErrorFormato("Debe escribir un valor por cada jugador en cada campo");
				return;
			}
			List<Estadistica> estadisticas = new ArrayList<>();
			for (int i = 0; i < jugadores.length; i++) {
				estadisticas.add(mesa ? new EstadisticaTenisMesa(jugadores[i], sets[i], games[i])
						: new EstadisticaTenisPadel(jugadores[i], sets[i], games[i], aces[i], errores[i]));
			}
			controlador.registrarResultadoPartidoPractica(idPartido, estadisticas);
			mostrarExito("Resultado registrado", "El resultado del partido quedó registrado.\nPartido: " + idPartido);
		} catch (ClubSenecaException e) {
			mostrarError(e);
		} catch (NumberFormatException | DateTimeException e) {
			mostrarErrorFormato(e.getMessage());
		}
	}
}
