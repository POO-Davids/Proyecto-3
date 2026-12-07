package interfazgrafica.pantallasadministrador;

import java.awt.FlowLayout;
import java.time.DateTimeException;

import javax.swing.Box;
import javax.swing.JLabel;
import javax.swing.JPanel;

import controladores.ControladorAdministrador;
import excepciones.ClubSenecaException;
import interfazgrafica.componentes.BotonDestructivo;
import interfazgrafica.componentes.BotonPrincipal;
import interfazgrafica.componentes.BotonSecundario;
import interfazgrafica.componentes.CampoTexto;
import interfazgrafica.componentes.GrupoRadio;
import interfazgrafica.componentes.Tarjeta;
import interfazgrafica.paneles.PanelAdministrador;
import jugadores.Jugador;
import jugadores.JugadorConjunto;
import jugadores.JugadorIndividual;
import usuarios.Administrador;
import usuarios.Entrenador;
import usuarios.Fisioterapeuta;
import usuarios.Socio;
import usuarios.Usuario;

public class PantallaEquiposJugadores extends PantallaAdministrador {

	public PantallaEquiposJugadores(PanelAdministrador panel, ControladorAdministrador controlador) {
		super(panel, controlador, "Equipos y jugadores");
		putClientProperty("Registrar usuario", (Runnable) this::mostrarRegistrarUsuario);
		putClientProperty("Crear equipo", (Runnable) this::mostrarCrearEquipo);
		putClientProperty("Dar de baja equipo", (Runnable) this::mostrarDarDeBajaEquipo);
		putClientProperty("Crear jugador", (Runnable) this::mostrarCrearJugador);
		putClientProperty("Dar de baja jugador", (Runnable) this::mostrarDarDeBajaJugador);
	}

	public void mostrarRegistrarUsuario() {
		titulo = "Registrar usuario";
		Tarjeta formulario = new Tarjeta("Datos del usuario");
		mostrarFormulario("Crea un socio, entrenador, fisioterapeuta o administrador", formulario);
		formulario.add(new JLabel("Tipo"));
		GrupoRadio tipo = new GrupoRadio(new String[] { "Socio", "Entrenador", "Fisioterapeuta", "Administrador" });
		putClientProperty("Tipo", tipo);
		formulario.add(tipo);
		crearCampo("Username");
		crearCampo("Password");
		crearCampo("Nombre (socio)");
		crearCampo("Edad (socio)");
		crearCampo("Código de descuento de tienda (entrenador o fisioterapeuta)");
		JPanel botones = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 4));
		botones.setOpaque(false);
		botones.add(new BotonSecundario("Limpiar", e -> limpiar()));
		botones.add(Box.createHorizontalStrut(10));
		botones.add(new BotonPrincipal("Registrar", e -> ejecutarRegistrarUsuario()));
		formulario.add(botones);
	}

	private void ejecutarRegistrarUsuario() {
		try {
			String tipo = ((GrupoRadio) getClientProperty("Tipo")).getSeleccion();
			String username = ((CampoTexto) getClientProperty("Username")).getText().trim();
			String password = ((CampoTexto) getClientProperty("Password")).getText();
			String codigo = ((CampoTexto) getClientProperty("Código de descuento de tienda (entrenador o fisioterapeuta)")).getText().trim();
			Usuario usuario = switch (tipo) {
			case "Socio" -> new Socio(username, password, ((CampoTexto) getClientProperty("Nombre (socio)")).getText().trim(),
					String.valueOf(leerEntero((CampoTexto) getClientProperty("Edad (socio)"))));
			case "Entrenador" -> new Entrenador(username, password, codigo);
			case "Fisioterapeuta" -> new Fisioterapeuta(username, password, codigo);
			default -> new Administrador(username, password);
			};
			controlador.registrarUsuario(usuario);
			mostrarExito("Usuario registrado", "El usuario quedó registrado.\nUsername: " + username + "\nTipo: " + tipo);
		} catch (ClubSenecaException e) {
			mostrarError(e);
		} catch (NumberFormatException | DateTimeException e) {
			mostrarErrorFormato(e.getMessage());
		}
	}

	public void mostrarCrearEquipo() {
		titulo = "Crear equipo";
		Tarjeta formulario = new Tarjeta("Datos del equipo");
		mostrarFormulario("Crea un equipo de conjunto", formulario);
		crearCampo("Nombre");
		crearCampo("Deporte (Fútbol, Baloncesto, Voleibol)");
		crearCampo("Categoría (Sub-13, Sub-15, Sub-17, Mayores)");
		crearCampo("Cupo");
		JPanel botones = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 4));
		botones.setOpaque(false);
		botones.add(new BotonSecundario("Limpiar", e -> limpiar()));
		botones.add(Box.createHorizontalStrut(10));
		botones.add(new BotonPrincipal("Crear equipo", e -> ejecutarCrearEquipo()));
		formulario.add(botones);
	}

	private void ejecutarCrearEquipo() {
		try {
			String nombre = ((CampoTexto) getClientProperty("Nombre")).getText().trim();
			controlador.crearEquipo(nombre, ((CampoTexto) getClientProperty("Deporte (Fútbol, Baloncesto, Voleibol)")).getText().trim(),
					((CampoTexto) getClientProperty("Categoría (Sub-13, Sub-15, Sub-17, Mayores)")).getText().trim(),
					leerEntero((CampoTexto) getClientProperty("Cupo")));
			mostrarExito("Equipo creado", "El equipo quedó registrado.\nNombre: " + nombre);
		} catch (ClubSenecaException e) {
			mostrarError(e);
		} catch (NumberFormatException | DateTimeException e) {
			mostrarErrorFormato(e.getMessage());
		}
	}

	public void mostrarDarDeBajaEquipo() {
		titulo = "Dar de baja equipo";
		Tarjeta formulario = new Tarjeta("Equipo");
		mostrarFormulario("Retira un equipo del club", formulario);
		crearCampo("Id del equipo");
		JPanel botones = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 4));
		botones.setOpaque(false);
		botones.add(new BotonSecundario("Limpiar", e -> limpiar()));
		botones.add(Box.createHorizontalStrut(10));
		botones.add(new BotonDestructivo("Dar de baja", e -> ejecutarDarDeBajaEquipo()));
		formulario.add(botones);
	}

	private void ejecutarDarDeBajaEquipo() {
		try {
			String idEquipo = ((CampoTexto) getClientProperty("Id del equipo")).getText().trim();
			controlador.darDeBajaEquipo(idEquipo);
			mostrarExito("Equipo dado de baja", "El equipo fue retirado del club.\nEquipo: " + idEquipo);
		} catch (ClubSenecaException e) {
			mostrarError(e);
		}
	}

	public void mostrarCrearJugador() {
		titulo = "Crear jugador";
		Tarjeta formulario = new Tarjeta("Jugador");
		mostrarFormulario("Asocia un jugador a un socio", formulario);
		crearCampo("Username del socio");
		formulario.add(new JLabel("Tipo"));
		GrupoRadio tipo = new GrupoRadio(new String[] { "Individual", "Conjunto" });
		putClientProperty("Tipo", tipo);
		formulario.add(tipo);
		crearCampo("Disciplina (tenis, padel, tenis de mesa)");
		crearCampo("Nivel (Principiante, Intermedio, Avanzado)");
		crearCampo("ELO inicial");
		crearCampo("Posición (conjunto)");
		crearCampo("Camiseta (conjunto)");
		crearCampo("Id del equipo (conjunto)");
		JPanel botones = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 4));
		botones.setOpaque(false);
		botones.add(new BotonSecundario("Limpiar", e -> limpiar()));
		botones.add(Box.createHorizontalStrut(10));
		botones.add(new BotonPrincipal("Crear jugador", e -> ejecutarCrearJugador()));
		formulario.add(botones);
	}

	private void ejecutarCrearJugador() {
		try {
			String usernameSocio = ((CampoTexto) getClientProperty("Username del socio")).getText().trim();
			Jugador jugador;
			if (((GrupoRadio) getClientProperty("Tipo")).getSeleccion().equals("Individual")) {
				jugador = new JugadorIndividual(null, null, ((CampoTexto) getClientProperty("Disciplina (tenis, padel, tenis de mesa)")).getText().trim(),
						((CampoTexto) getClientProperty("Nivel (Principiante, Intermedio, Avanzado)")).getText().trim(),
						leerDecimal((CampoTexto) getClientProperty("ELO inicial")));
			} else {
				jugador = new JugadorConjunto(null, null, ((CampoTexto) getClientProperty("Posición (conjunto)")).getText().trim(),
						leerEntero((CampoTexto) getClientProperty("Camiseta (conjunto)")),
						((CampoTexto) getClientProperty("Id del equipo (conjunto)")).getText().trim(), "");
			}
			controlador.crearJugador(usernameSocio, jugador);
			mostrarExito("Jugador creado", "El jugador quedó asociado al socio.\nSocio: " + usernameSocio);
		} catch (ClubSenecaException e) {
			mostrarError(e);
		} catch (NumberFormatException | DateTimeException e) {
			mostrarErrorFormato(e.getMessage());
		}
	}

	public void mostrarDarDeBajaJugador() {
		titulo = "Dar de baja jugador";
		Tarjeta formulario = new Tarjeta("Jugador");
		mostrarFormulario("Retira un jugador", formulario);
		crearCampo("Id del jugador");
		JPanel botones = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 4));
		botones.setOpaque(false);
		botones.add(new BotonSecundario("Limpiar", e -> limpiar()));
		botones.add(Box.createHorizontalStrut(10));
		botones.add(new BotonDestructivo("Dar de baja", e -> ejecutarDarDeBajaJugador()));
		formulario.add(botones);
	}

	private void ejecutarDarDeBajaJugador() {
		try {
			String idJugador = ((CampoTexto) getClientProperty("Id del jugador")).getText().trim();
			controlador.darDeBajaJugador(idJugador);
			mostrarExito("Jugador dado de baja", "El jugador fue retirado.\nJugador: " + idJugador);
		} catch (ClubSenecaException e) {
			mostrarError(e);
		}
	}

	@Override
	protected String[] getOpciones() {
		return new String[] { "Registrar usuario", "Crear equipo", "Dar de baja equipo", "Crear jugador", "Dar de baja jugador" };
	}
}
