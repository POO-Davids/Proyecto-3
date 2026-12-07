package graficas;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import controladores.CentralClubSeneca;
import entrenamientos.CentralSesionesEntrenamiento;
import entrenamientos.SesionEntrenamiento;
import equipos.CentralEquipos;
import equipos.Equipo;
import estadisticas.Estadistica;
import excepciones.ElementoNoEncontradoException;
import excepciones.ValorInvalidoException;
import jugadores.CentralJugadores;
import jugadores.Jugador;
import jugadores.JugadorIndividual;
import partidos.Partido;
import partidos.Partidos;
import tiendas.Cafeteria;
import tiendas.PagoMensualidad;
import tiendas.Tienda;
import tiendas.Venta;
import tiendas.VentaCafeteria;
import tiendas.VentaTienda;
import torneos.CentralTorneos;
import torneos.Torneo;
import torneos.TorneoCompetitivo;

public class CentralGraficas {

	private CentralClubSeneca club;

	public CentralGraficas(CentralClubSeneca club) {
		this.club = club;
	}

	public DatosGrafica calcularResultadosEquipo(String idEquipo, LocalDate inicio, LocalDate fin, String tipoCompetencia)
			throws ValorInvalidoException, ElementoNoEncontradoException {
		verificarFiltros(inicio, fin);
		CentralEquipos equipos = club.getEquipos();
		Equipo equipo = equipos.getEquipo(idEquipo);
		if (equipo == null) {
			throw new ElementoNoEncontradoException("No existe el equipo " + idEquipo);
		}
		Partidos partidos = club.getPartidos();
		List<Partido> lista = partidos.getPartidosEntre(inicio, fin);
		int victorias = 0;
		int derrotas = 0;
		int empates = 0;
		for (Partido partido : lista) {
			String tipo = partido.getTipoCompetencia();
			if (tipoCompetencia == null || tipoCompetencia.isBlank() || tipoCompetencia.equalsIgnoreCase("todos")
					|| tipoCompetencia.equalsIgnoreCase(tipo)) {
				String resultado = partido.getResultadoParaEquipo(idEquipo);
				if ("victoria".equals(resultado)) {
					victorias++;
				} else if ("derrota".equals(resultado)) {
					derrotas++;
				} else if ("empate".equals(resultado)) {
					empates++;
				}
			}
		}
		DatosGrafica datos = new DatosGrafica("Resultados de " + equipo.getNombre() + " (" + inicio + " a " + fin + ")", "Resultado",
				"Partidos");
		if (victorias + derrotas + empates > 0) {
			String[] resultados = { "Victorias", "Derrotas", "Empates" };
			int[] cantidades = { victorias, derrotas, empates };
			for (int i = 0; i < resultados.length; i++) {
				datos.agregarCategoria(resultados[i]);
				datos.agregarValor("Partidos", cantidades[i]);
			}
		}
		return datos;
	}

	public DatosGrafica calcularResultadosJugador(String idJugador, LocalDate inicio, LocalDate fin, String tipoCompetencia)
			throws ValorInvalidoException, ElementoNoEncontradoException {
		verificarFiltros(inicio, fin);
		CentralJugadores jugadores = club.getJugadores();
		Jugador jugador = jugadores.getJugadorPorId(idJugador);
		if (jugador == null) {
			throw new ElementoNoEncontradoException("No existe el jugador " + idJugador);
		}
		Partidos partidos = club.getPartidos();
		List<Partido> lista = partidos.getPartidosEntre(inicio, fin);
		int victorias = 0;
		int derrotas = 0;
		int empates = 0;
		for (Partido partido : lista) {
			String tipo = partido.getTipoCompetencia();
			if (tipoCompetencia == null || tipoCompetencia.isBlank() || tipoCompetencia.equalsIgnoreCase("todos")
					|| tipoCompetencia.equalsIgnoreCase(tipo)) {
				String resultado = partido.getResultadoParaJugador(jugador);
				if ("victoria".equals(resultado)) {
					victorias++;
				} else if ("derrota".equals(resultado)) {
					derrotas++;
				} else if ("empate".equals(resultado)) {
					empates++;
				}
			}
		}
		String nombre = jugador.getUsuario() == null ? idJugador : jugador.getUsuario().getUsername();
		DatosGrafica datos = new DatosGrafica("Resultados de " + nombre + " (" + inicio + " a " + fin + ")", "Resultado", "Partidos");
		if (victorias + derrotas + empates > 0) {
			String[] resultados = { "Victorias", "Derrotas", "Empates" };
			int[] cantidades = { victorias, derrotas, empates };
			for (int i = 0; i < resultados.length; i++) {
				datos.agregarCategoria(resultados[i]);
				datos.agregarValor("Partidos", cantidades[i]);
			}
		}
		return datos;
	}

	public DatosGrafica calcularEstadisticaEquipo(String idEquipo, String nombreEstadistica, LocalDate inicio, LocalDate fin,
			String tipoCompetencia) throws ValorInvalidoException, ElementoNoEncontradoException {
		verificarFiltros(inicio, fin);
		CentralEquipos equipos = club.getEquipos();
		Equipo equipo = equipos.getEquipo(idEquipo);
		if (equipo == null) {
			throw new ElementoNoEncontradoException("No existe el equipo " + idEquipo);
		}
		String deporte = equipo.getDeporte();
		String[] nombres = getEstadisticasDeDeporte(deporte);
		if (nombreEstadistica == null || !Arrays.asList(nombres).contains(nombreEstadistica)) {
			throw new ValorInvalidoException("La estadística " + nombreEstadistica + " no existe para el deporte " + deporte);
		}
		String[] ids = equipo.getJugadoresIds();
		DatosGrafica datos = new DatosGrafica(nombreEstadistica + " por jugador · " + equipo.getNombre(), "Jugador", nombreEstadistica);
		boolean hayRegistros = false;
		for (Partido partido : club.getPartidos().getPartidosEntre(inicio, fin)) {
			String tipo = partido.getTipoCompetencia();
			if (tipoCompetencia == null || tipoCompetencia.isBlank() || tipoCompetencia.equalsIgnoreCase("todos")
					|| tipoCompetencia.equalsIgnoreCase(tipo)) {
				for (Estadistica estadistica : partido.getEstadisticas()) {
					if (Arrays.asList(ids).contains(estadistica.getUsuarioUsername())) {
						hayRegistros = true;
					}
				}
			}
		}
		if (!hayRegistros) {
			return datos;
		}
		for (String idJugador : ids) {
			int total = club.getPartidos().sumarEstadistica(idJugador, nombreEstadistica, inicio, fin, tipoCompetencia);
			datos.agregarCategoria(idJugador);
			datos.agregarValor(nombreEstadistica, total);
		}
		return datos;
	}

	public String[] getEquiposDeDeporte(String deporte) {
		CentralEquipos equipos = club.getEquipos();
		List<Equipo> lista = deporte == null || deporte.isBlank() || deporte.equalsIgnoreCase("todos") ? equipos.getEquipos()
				: equipos.getEquiposPorDeporte(deporte);
		String[] ids = new String[lista.size()];
		for (int i = 0; i < lista.size(); i++) {
			ids[i] = lista.get(i).getIdEquipo();
		}
		return ids;
	}

	public String[] getEstadisticasDeDeporte(String deporte) {
		return Estadistica.crear(deporte == null ? "" : deporte, "").getNombresEstadisticas();
	}

	public DatosGrafica calcularIngresosPorRubro(LocalDate inicio) throws ValorInvalidoException {
		LocalDate fin = inicio == null ? null : inicio.plusDays(4);
		verificarFiltros(inicio, fin);
		Tienda tienda = club.getTienda();
		List<VentaTienda> ventasTienda = tienda.getVentasEntre(inicio, fin);
		double sumaTienda = 0;
		for (Venta venta : ventasTienda) {
			sumaTienda += venta.calcularIngresoSinImpuestos();
		}
		Cafeteria cafeteria = club.getCafeteria();
		List<VentaCafeteria> ventasCafeteria = cafeteria.getVentasEntre(inicio, fin);
		double sumaCafeteria = 0;
		for (Venta venta : ventasCafeteria) {
			sumaCafeteria += venta.calcularIngresoSinImpuestos();
		}
		List<PagoMensualidad> pagos = club.getMensualidades();
		double sumaMensualidades = 0;
		boolean hayPagos = false;
		for (PagoMensualidad pago : pagos) {
			LocalDate fecha = pago.getFecha();
			if (!fecha.isBefore(inicio) && !fecha.isAfter(fin)) {
				sumaMensualidades += pago.calcularIngresoSinImpuestos();
				hayPagos = true;
			}
		}
		DatosGrafica datos = new DatosGrafica("Ingresos netos de " + inicio + " a " + fin, "Rubro", "Ingresos netos");
		if (ventasTienda.isEmpty() && ventasCafeteria.isEmpty() && !hayPagos) {
			return datos;
		}
		String[] rubros = { "Tienda", "Cafetería", "Mensualidades" };
		double[] sumas = { sumaTienda, sumaCafeteria, sumaMensualidades };
		for (int i = 0; i < rubros.length; i++) {
			datos.agregarCategoria(rubros[i]);
			datos.agregarValor("Ingresos netos", sumas[i]);
		}
		return datos;
	}

	public DatosGrafica calcularEvolucionElo(String idJugador, LocalDate inicio, LocalDate fin)
			throws ValorInvalidoException, ElementoNoEncontradoException {
		verificarFiltros(inicio, fin);
		CentralJugadores jugadores = club.getJugadores();
		Jugador jugador = jugadores.getJugadorPorId(idJugador);
		if (jugador == null) {
			throw new ElementoNoEncontradoException("No existe el jugador " + idJugador);
		}
		if (!(jugador instanceof JugadorIndividual individual)) {
			throw new ValorInvalidoException("El jugador " + idJugador + " no es de disciplina individual");
		}
		List<LocalDate> semanas = getSemanas(inicio, fin);
		String nombre = jugador.getUsuario() == null ? idJugador : jugador.getUsuario().getUsername();
		DatosGrafica datos = new DatosGrafica("Evolución del ELO de " + nombre, "Semana", "ELO");
		DateTimeFormatter formato = DateTimeFormatter.ofPattern("MM-dd");
		for (LocalDate semana : semanas) {
			LocalDate finDeSemana = semana.plusDays(6);
			float elo = individual.getEloAl(finDeSemana);
			datos.agregarCategoria(semana.format(formato));
			datos.agregarValor(idJugador, elo);
		}
		return datos;
	}

	public DatosGrafica calcularAsistenciaSemanal(String idEquipo, LocalDate inicio, LocalDate fin)
			throws ValorInvalidoException, ElementoNoEncontradoException {
		verificarFiltros(inicio, fin);
		CentralEquipos equipos = club.getEquipos();
		Equipo equipo = equipos.getEquipo(idEquipo);
		if (equipo == null) {
			throw new ElementoNoEncontradoException("No existe el equipo " + idEquipo);
		}
		List<LocalDate> semanas = getSemanas(inicio, fin);
		CentralSesionesEntrenamiento centralSesiones = club.getSesionesEntrenamiento();
		List<SesionEntrenamiento> sesiones = centralSesiones.getSesionesDeEquipo(idEquipo, inicio, fin);
		DatosGrafica datos = new DatosGrafica("Asistencia semanal · " + equipo.getNombre(), "Semana", "Asistencia (%)");
		int totalRegistros = 0;
		for (SesionEntrenamiento sesion : sesiones) {
			totalRegistros += sesion.contarRegistros();
		}
		if (totalRegistros == 0) {
			return datos;
		}
		DateTimeFormatter formato = DateTimeFormatter.ofPattern("MM-dd");
		for (LocalDate semana : semanas) {
			int asistentes = 0;
			int registros = 0;
			for (SesionEntrenamiento sesion : sesiones) {
				LocalDate fecha = sesion.getFecha();
				if (!fecha.isBefore(semana) && !fecha.isAfter(semana.plusDays(6))) {
					asistentes += sesion.contarAsistentes();
					registros += sesion.contarRegistros();
				}
			}
			double porcentaje = registros == 0 ? 0 : asistentes * 100.0 / registros;
			datos.agregarCategoria(semana.format(formato));
			datos.agregarValor("Asistencia (%)", porcentaje);
		}
		return datos;
	}

	public List<FinanzasTorneo> calcularFinanzasTorneos(String deporte, String tipoTorneo, LocalDate inicio, LocalDate fin)
			throws ValorInvalidoException {
		verificarFiltros(inicio, fin);
		CentralTorneos centralTorneos = club.getTorneos();
		List<Torneo> torneos = centralTorneos.getTorneos();
		Tienda tienda = club.getTienda();
		List<VentaTienda> ventasTienda = tienda.getVentasEntre(inicio, fin);
		Cafeteria cafeteria = club.getCafeteria();
		List<VentaCafeteria> ventasCafeteria = cafeteria.getVentasEntre(inicio, fin);
		List<Venta> ventas = new ArrayList<>(ventasTienda);
		ventas.addAll(ventasCafeteria);
		List<FinanzasTorneo> finanzas = new ArrayList<>();
		for (Torneo torneo : torneos) {
			String deporteTorneo = torneo.getDeporte();
			LocalDate fecha = torneo.getFecha();
			String tipo = torneo instanceof TorneoCompetitivo ? "competitivo" : "recreativo";
			boolean cumpleDeporte = deporte == null || deporte.isBlank() || deporte.equalsIgnoreCase("todos")
					|| deporte.equalsIgnoreCase(deporteTorneo);
			boolean cumpleTipo = tipoTorneo == null || tipoTorneo.isBlank() || tipoTorneo.equalsIgnoreCase("todos")
					|| tipoTorneo.equalsIgnoreCase(tipo);
			boolean cumpleFecha = fecha != null && !fecha.isBefore(inicio) && !fecha.isAfter(fin);
			if (cumpleDeporte && cumpleTipo && cumpleFecha) {
				String idTorneo = torneo.getIdTorneo();
				String nombre = torneo.getNombre();
				float recaudo = torneo.calcularRecaudo();
				float premiosEfectivo = torneo.calcularPremiosEfectivo();
				List<String> idsBonos = torneo.getIdsBonos();
				float descuentosBonos = 0;
				for (Venta venta : ventas) {
					String idBono = venta.getIdBono();
					if (idBono != null && idsBonos.contains(idBono)) {
						descuentosBonos += venta.getDescuentoPorBono();
					}
				}
				finanzas.add(new FinanzasTorneo(idTorneo, nombre, recaudo, premiosEfectivo, descuentosBonos));
			}
		}
		return finanzas;
	}

	public DatosGrafica calcularGraficaFinanzasTorneos(String deporte, String tipoTorneo, LocalDate inicio, LocalDate fin)
			throws ValorInvalidoException {
		List<FinanzasTorneo> finanzas = calcularFinanzasTorneos(deporte, tipoTorneo, inicio, fin);
		DatosGrafica datos = new DatosGrafica("Finanzas por torneo (" + inicio + " a " + fin + ")", "Torneo", "Pesos");
		for (FinanzasTorneo finanza : finanzas) {
			String nombre = finanza.getNombre();
			float recaudo = finanza.getRecaudo();
			float premios = finanza.getPremiosEfectivo();
			float descuentos = finanza.getDescuentosBonos();
			float impactoNeto = finanza.getImpactoNeto();
			datos.agregarCategoria(nombre);
			datos.agregarValor("Recaudo", recaudo);
			datos.agregarValor("Premios en efectivo", premios);
			datos.agregarValor("Descuentos de bonos", descuentos);
			datos.agregarValor("Impacto neto", impactoNeto);
		}
		return datos;
	}

	private void verificarFiltros(LocalDate inicio, LocalDate fin) throws ValorInvalidoException {
		if (inicio == null || fin == null) {
			throw new ValorInvalidoException("Las fechas de inicio y de fin son obligatorias");
		}
		if (inicio.isAfter(fin)) {
			throw new ValorInvalidoException("La fecha final no puede ser anterior a la inicial");
		}
	}

	private LocalDate inicioDeSemana(LocalDate fecha) {
		LocalDate lunes = fecha;
		while (lunes.getDayOfWeek() != DayOfWeek.MONDAY) {
			lunes = lunes.minusDays(1);
		}
		return lunes;
	}

	private List<LocalDate> getSemanas(LocalDate inicio, LocalDate fin) {
		List<LocalDate> semanas = new ArrayList<>();
		for (LocalDate semana = inicioDeSemana(inicio); !semana.isAfter(fin); semana = semana.plusDays(7)) {
			semanas.add(semana);
		}
		return semanas;
	}
}
