package graficas;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import competencia.EquipoAfueraCompetencia;
import competencia.EquipoPropioCompetencia;
import controladores.CentralClubSeneca;
import controladores.ControladorAdministrador;
import entrenamientos.AsistenciaJugador;
import entrenamientos.SesionEntrenamientoConjunto;
import equipos.Equipo;
import estadisticas.EstadisticaFutbol;
import estadisticas.EstadisticaTenisPadel;
import excepciones.ElementoNoEncontradoException;
import excepciones.ValorInvalidoException;
import jugadores.JugadorConjunto;
import jugadores.JugadorIndividual;
import partidos.PartidoCompetencia;
import partidos.PartidoInterno;
import partidos.PartidoPractica;
import partidos.PartidoTorneo;
import premios.BonoDescuento;
import premios.PremioEfectivo;
import tiendas.ArticuloTienda;
import tiendas.Bebida;
import tiendas.PagoMensualidad;
import tiendas.VentaCafeteria;
import tiendas.VentaTienda;
import torneos.InscripcionTorneo;
import torneos.ParticipanteIndividual;
import torneos.TorneoCompetitivo;
import torneos.TorneoRecreativo;
import usuarios.Socio;

class CentralGraficasTest {

	private static final LocalDate OCT_1 = LocalDate.of(2026, 10, 1);
	private static final LocalDate OCT_31 = LocalDate.of(2026, 10, 31);

	private CentralClubSeneca club;
	private CentralGraficas graficas;
	private Socio ana;
	private Socio luis;
	private Socio sofia;
	private Socio pedro;

	@BeforeEach
	void preparar() throws Exception {
		club = new CentralClubSeneca("sin-datos-graficas");
		graficas = club.getGraficas();
		ana = new Socio("ana", "pw", "Ana", "20");
		luis = new Socio("luis", "pw", "Luis", "21");
		sofia = new Socio("sofia", "pw", "Sofía", "22");
		pedro = new Socio("pedro", "pw", "Pedro", "23");
		Equipo a = new Equipo("EQ-1", "Fútbol A", "Fútbol", "Mayores", 20);
		Equipo b = new Equipo("EQ-2", "Fútbol B", "Fútbol", "Mayores", 20);
		Equipo vacio = new Equipo("EQ-9", "Básquet", "Baloncesto", "Mayores", 20);
		club.getEquipos().agregarEquipo(a);
		club.getEquipos().agregarEquipo(b);
		club.getEquipos().agregarEquipo(vacio);
		JugadorConjunto jug1 = new JugadorConjunto("JUG-1", ana, "Delantera", 9, a);
		JugadorConjunto jug2 = new JugadorConjunto("JUG-2", luis, "Volante", 8, a);
		a.inscribirJugador(jug1);
		a.inscribirJugador(jug2);
		club.getJugadores().agregarJugador(jug1);
		club.getJugadores().agregarJugador(jug2);
		JugadorIndividual jug3 = new JugadorIndividual("JUG-3", sofia, "tenis", "Intermedio", 1000);
		JugadorIndividual jug4 = new JugadorIndividual("JUG-4", pedro, "tenis", "Intermedio", 1000);
		club.getJugadores().agregarJugador(jug3);
		club.getJugadores().agregarJugador(jug4);

		String[] hab1 = { "JUG-1", "JUG-2" };
		String[] hab2 = {};
		PartidoInterno p1 = new PartidoInterno("P1", a, b, LocalDateTime.of(2026, 10, 5, 10, 0), hab1, hab2);
		p1.registrarMarcador(3, 1);
		p1.setCerrado();
		p1.agregarEstadistica(new EstadisticaFutbol("JUG-1", 2, 1));
		p1.agregarEstadistica(new EstadisticaFutbol("JUG-2", 1, 0));
		PartidoInterno p2 = new PartidoInterno("P2", b, a, LocalDateTime.of(2026, 10, 12, 10, 0), hab2, hab1);
		p2.registrarMarcador(2, 2);
		p2.setCerrado();
		PartidoInterno p3 = new PartidoInterno("P3", a, b, LocalDateTime.of(2026, 10, 19, 10, 0), hab1, hab2);
		p3.registrarMarcador(0, 1);
		p3.setCerrado();
		PartidoInterno p4 = new PartidoInterno("P4", a, b, LocalDateTime.of(2026, 10, 26, 10, 0), hab1, hab2);
		PartidoInterno p5 = new PartidoInterno("P5", a, b, LocalDateTime.of(2026, 9, 1, 10, 0), hab1, hab2);
		p5.registrarMarcador(5, 0);
		p5.setCerrado();
		p5.agregarEstadistica(new EstadisticaFutbol("JUG-1", 10, 0));
		PartidoCompetencia p6 = new PartidoCompetencia("P6", "COMP-1", LocalDateTime.of(2026, 10, 20, 15, 0), "Fútbol", "Mayores",
				new EquipoPropioCompetencia(a, hab1), new EquipoAfueraCompetencia("Rival"), "Cancha", hab1, 3);
		p6.registrarMarcador(4, 0);
		p6.setCerrado();
		p6.agregarEstadistica(new EstadisticaFutbol("JUG-1", 3, 0));
		PartidoPractica p7 = new PartidoPractica("P7", LocalDateTime.of(2026, 10, 10, 9, 0), "sofia", null, new String[] { "JUG-3" },
				new String[] { "JUG-4" }, "tenis");
		p7.registrarResultado(List.of(new EstadisticaTenisPadel("JUG-3", 2, 12, 3, 1), new EstadisticaTenisPadel("JUG-4", 1, 9, 0, 4)));
		PartidoPractica p8 = new PartidoPractica("P8", LocalDateTime.of(2026, 10, 15, 9, 0), "sofia", null, new String[] { "JUG-3" },
				new String[] { "JUG-4" }, "tenis");
		p8.registrarResultado(List.of(new EstadisticaTenisPadel("JUG-3", 0, 5, 1, 6), new EstadisticaTenisPadel("JUG-4", 2, 12, 2, 1)));
		PartidoTorneo p9 = new PartidoTorneo("P9", "T-1", new ParticipanteIndividual("PA-1", "sofia", "Intermedio", false),
				new ParticipanteIndividual("PA-2", "pedro", "Intermedio", false), LocalDateTime.of(2026, 10, 20, 8, 0), "tenis",
				"Intermedio");
		p9.registrarMarcador(3, 1);
		for (var partido : List.of(p1, p2, p3, p4, p5, p6, p7, p8, p9)) {
			club.getPartidos().agregarPartido(partido);
		}
	}

	private List<Double> valores(DatosGrafica datos, String serie) {
		return datos.getSeries().get(serie);
	}

	@Test
	void resultadosDeEquipoCuentaVictoriasDerrotasYEmpatesDelRango() throws Exception {
		DatosGrafica datos = graficas.calcularResultadosEquipo("EQ-1", OCT_1, OCT_31, "todos");
		assertEquals(List.of("Victorias", "Derrotas", "Empates"), datos.getCategorias());
		assertEquals(List.of(2.0, 1.0, 1.0), valores(datos, "Partidos"));
		assertEquals("Resultado", datos.getEtiquetaEjeX());
		assertEquals("Partidos", datos.getEtiquetaEjeY());
		assertFalse(datos.estaVacia());
	}

	@Test
	void resultadosDeEquipoFiltranPorTipoDeCompetencia() throws Exception {
		assertEquals(List.of(1.0, 1.0, 1.0), valores(graficas.calcularResultadosEquipo("EQ-1", OCT_1, OCT_31, "interno"), "Partidos"));
		assertEquals(List.of(1.0, 0.0, 0.0),
				valores(graficas.calcularResultadosEquipo("EQ-1", OCT_1, OCT_31, "competencia"), "Partidos"));
		assertEquals(List.of(1.0, 1.0, 1.0), valores(graficas.calcularResultadosEquipo("EQ-2", OCT_1, OCT_31, null), "Partidos"));
	}

	@Test
	void resultadosDeEquipoSinPartidosQuedanVacios() throws Exception {
		DatosGrafica datos = graficas.calcularResultadosEquipo("EQ-9", OCT_1, OCT_31, "todos");
		assertTrue(datos.estaVacia());
		assertTrue(datos.getCategorias().isEmpty());
		assertTrue(graficas.calcularResultadosEquipo("EQ-1", LocalDate.of(2025, 1, 1), LocalDate.of(2025, 12, 31), "todos").estaVacia());
	}

	@Test
	void resultadosDeEquipoValidanFechasYExistencia() {
		ValorInvalidoException e = assertThrows(ValorInvalidoException.class,
				() -> graficas.calcularResultadosEquipo("EQ-1", OCT_31, OCT_1, "todos"));
		assertEquals("La fecha final no puede ser anterior a la inicial", e.getMessage());
		ElementoNoEncontradoException noExiste = assertThrows(ElementoNoEncontradoException.class,
				() -> graficas.calcularResultadosEquipo("EQ-404", OCT_1, OCT_31, "todos"));
		assertEquals("No existe el equipo EQ-404", noExiste.getMessage());
	}

	@Test
	void resultadosDeJugadorIncluyenPracticasYTorneos() throws Exception {
		DatosGrafica datos = graficas.calcularResultadosJugador("JUG-3", OCT_1, OCT_31, "todos");
		assertEquals(List.of("Victorias", "Derrotas", "Empates"), datos.getCategorias());
		assertEquals(List.of(2.0, 1.0, 0.0), valores(datos, "Partidos"));
		assertEquals(List.of(1.0, 1.0, 0.0), valores(graficas.calcularResultadosJugador("JUG-3", OCT_1, OCT_31, "práctica"), "Partidos"));
		assertEquals(List.of(1.0, 0.0, 0.0), valores(graficas.calcularResultadosJugador("JUG-3", OCT_1, OCT_31, "torneo"), "Partidos"));
		assertEquals(List.of(1.0, 2.0, 0.0), valores(graficas.calcularResultadosJugador("JUG-4", OCT_1, OCT_31, "todos"), "Partidos"));
		assertThrows(ElementoNoEncontradoException.class, () -> graficas.calcularResultadosJugador("JUG-404", OCT_1, OCT_31, "todos"));
		assertThrows(ValorInvalidoException.class, () -> graficas.calcularResultadosJugador("JUG-3", OCT_31, OCT_1, "todos"));
	}

	@Test
	void estadisticaDeEquipoSumaPorJugadorEnElRangoYTipo() throws Exception {
		DatosGrafica goles = graficas.calcularEstadisticaEquipo("EQ-1", "goles", OCT_1, OCT_31, "todos");
		assertEquals(List.of("JUG-1", "JUG-2"), goles.getCategorias());
		assertEquals(List.of(5.0, 1.0), valores(goles, "goles"));
		assertEquals("Jugador", goles.getEtiquetaEjeX());
		assertEquals("goles", goles.getEtiquetaEjeY());
		assertEquals(List.of(2.0, 1.0), valores(graficas.calcularEstadisticaEquipo("EQ-1", "goles", OCT_1, OCT_31, "interno"), "goles"));
		assertEquals(List.of(1.0, 0.0),
				valores(graficas.calcularEstadisticaEquipo("EQ-1", "asistencias", OCT_1, OCT_31, "todos"), "asistencias"));
	}

	@Test
	void estadisticaDeEquipoValidaElNombreYQuedaVaciaSinJugadores() throws Exception {
		ValorInvalidoException e = assertThrows(ValorInvalidoException.class,
				() -> graficas.calcularEstadisticaEquipo("EQ-1", "aces", OCT_1, OCT_31, "todos"));
		assertEquals("La estadística aces no existe para el deporte Fútbol", e.getMessage());
		assertTrue(graficas.calcularEstadisticaEquipo("EQ-9", "puntos", OCT_1, OCT_31, "todos").estaVacia());
		assertTrue(graficas.calcularEstadisticaEquipo("EQ-1", "goles", OCT_1, OCT_31, "torneo").estaVacia());
		assertThrows(ElementoNoEncontradoException.class, () -> graficas.calcularEstadisticaEquipo("EQ-404", "goles", OCT_1, OCT_31, "todos"));
	}

	@Test
	void valoresEnCeroConDatosRealesSeMuestranEnCero() throws Exception {
		SesionEntrenamientoConjunto sesion = new SesionEntrenamientoConjunto("S5", LocalDate.of(2026, 10, 14), 8, 60, "mario", null, "EQ-1");
		sesion.agregarAsistencia(new AsistenciaJugador("JUG-1", "faltó", sesion));
		sesion.agregarAsistencia(new AsistenciaJugador("JUG-2", "faltó", sesion));
		club.getSesionesEntrenamiento().agregarSesion(sesion);
		DatosGrafica asistencia = graficas.calcularAsistenciaSemanal("EQ-1", LocalDate.of(2026, 10, 12), LocalDate.of(2026, 10, 25));
		assertFalse(asistencia.estaVacia());
		assertEquals(List.of("10-12", "10-19"), asistencia.getCategorias());
		assertEquals(List.of(0.0, 0.0), valores(asistencia, "Asistencia (%)"));
		DatosGrafica asistencias = graficas.calcularEstadisticaEquipo("EQ-1", "asistencias", OCT_1, OCT_31, "competencia");
		assertFalse(asistencias.estaVacia());
		assertEquals(List.of("JUG-1", "JUG-2"), asistencias.getCategorias());
		assertEquals(List.of(0.0, 0.0), valores(asistencias, "asistencias"));
	}

	@Test
	void sinDatosEnElRangoLaGraficaQuedaVacia() throws Exception {
		DatosGrafica asistencia = graficas.calcularAsistenciaSemanal("EQ-1", LocalDate.of(2026, 11, 2), LocalDate.of(2026, 11, 15));
		assertTrue(asistencia.estaVacia());
		assertTrue(asistencia.getCategorias().isEmpty());
		DatosGrafica goles = graficas.calcularEstadisticaEquipo("EQ-1", "goles", LocalDate.of(2026, 11, 1), LocalDate.of(2026, 11, 30), "todos");
		assertTrue(goles.estaVacia());
		assertTrue(goles.getCategorias().isEmpty());
		DatosGrafica ingresos = graficas.calcularIngresosPorRubro(LocalDate.of(2026, 1, 1));
		assertTrue(ingresos.estaVacia());
		assertTrue(ingresos.getCategorias().isEmpty());
	}

	@Test
	void estadisticasDeDeporteSegunLaDisciplina() {
		assertEquals(List.of("goles", "asistencias"), List.of(graficas.getEstadisticasDeDeporte("Fútbol")));
		assertEquals(List.of("puntos", "rebotes"), List.of(graficas.getEstadisticasDeDeporte("Baloncesto")));
		assertEquals(List.of("aces", "bloqueos"), List.of(graficas.getEstadisticasDeDeporte("Voleibol")));
		assertEquals(List.of("setGanados", "gamesGanados", "aces", "erroresNoForzados"), List.of(graficas.getEstadisticasDeDeporte("tenis")));
		assertEquals(List.of("setGanados", "puntosTotales"), List.of(graficas.getEstadisticasDeDeporte("tenis de mesa")));
	}

	@Test
	void ingresosPorRubroDescuentanImpuestosYUsanCincoDias() throws Exception {
		ArticuloTienda raqueta = new ArticuloTienda("Raqueta", 100000, "Tenis");
		ArticuloTienda grip = new ArticuloTienda("Grip", 50000, "Tenis");
		Bebida jugo = new Bebida("Jugo", 20000, false);
		club.getTienda().agregarVenta(new VentaTienda("VT-1", ana, List.of(raqueta), new int[] { 1 }, LocalDate.of(2026, 11, 1), 10000,
				5000, 16150));
		club.getTienda().agregarVenta(new VentaTienda("VT-2", ana, List.of(grip), new int[] { 1 }, LocalDate.of(2026, 11, 3), 0, 0, 9500));
		club.getTienda().agregarVenta(new VentaTienda("VT-3", ana, List.of(grip), new int[] { 1 }, LocalDate.of(2026, 11, 6), 0, 0, 9500));
		club.getCafeteria().agregarVenta(new VentaCafeteria("VC-1", ana, List.of(jugo), new int[] { 2 }, LocalDate.of(2026, 11, 2), 4000, 0,
				3200, 0));
		club.registrarMensualidad(new PagoMensualidad(ana, 150000, LocalDate.of(2026, 11, 4), "2026-11"));
		club.registrarMensualidad(new PagoMensualidad(luis, 150000, LocalDate.of(2026, 10, 31), "2026-10"));
		DatosGrafica datos = graficas.calcularIngresosPorRubro(LocalDate.of(2026, 11, 1));
		assertEquals(List.of("Tienda", "Cafetería", "Mensualidades"), datos.getCategorias());
		assertEquals(List.of(135000.0, 40000.0, 150000.0), valores(datos, "Ingresos netos"));
		assertEquals("Ingresos netos de 2026-11-01 a 2026-11-05", datos.getTitulo());
		assertTrue(graficas.calcularIngresosPorRubro(LocalDate.of(2026, 1, 1)).estaVacia());
		assertThrows(ValorInvalidoException.class, () -> graficas.calcularIngresosPorRubro(null));
	}

	@Test
	void evolucionEloDaUnPuntoPorSemanaConElEloAlCierre() throws Exception {
		JugadorIndividual sofiaJugador = (JugadorIndividual) club.getJugadores().getJugadorPorId("JUG-3");
		sofiaJugador.setHistorialElo(List.of(1000f, 1016f, 1030f));
		sofiaJugador.setHistorialFechasElo(List.of(LocalDate.of(2026, 10, 1), LocalDate.of(2026, 10, 14), LocalDate.of(2026, 10, 28)));
		DatosGrafica datos = graficas.calcularEvolucionElo("JUG-3", LocalDate.of(2026, 10, 7), LocalDate.of(2026, 10, 25));
		assertEquals(List.of("10-05", "10-12", "10-19"), datos.getCategorias());
		assertEquals(List.of(1000.0, 1016.0, 1016.0), valores(datos, "JUG-3"));
		assertEquals("Semana", datos.getEtiquetaEjeX());
		assertEquals("ELO", datos.getEtiquetaEjeY());
		assertEquals(List.of(1016.0, 1030.0),
				valores(graficas.calcularEvolucionElo("JUG-3", LocalDate.of(2026, 10, 19), LocalDate.of(2026, 11, 1)), "JUG-3"));
	}

	@Test
	void evolucionEloValidaJugadorIndividualYFechas() {
		assertThrows(ValorInvalidoException.class, () -> graficas.calcularEvolucionElo("JUG-1", OCT_1, OCT_31));
		assertThrows(ElementoNoEncontradoException.class, () -> graficas.calcularEvolucionElo("JUG-404", OCT_1, OCT_31));
		assertThrows(ValorInvalidoException.class, () -> graficas.calcularEvolucionElo("JUG-3", OCT_31, OCT_1));
	}

	@Test
	void asistenciaSemanalCalculaElPorcentajeDeAsistentesPorSemana() throws Exception {
		SesionEntrenamientoConjunto s1 = new SesionEntrenamientoConjunto("S1", LocalDate.of(2026, 10, 6), 8, 60, "mario", null, "EQ-1");
		s1.agregarAsistencia(new AsistenciaJugador("JUG-1", "asistió", s1));
		s1.agregarAsistencia(new AsistenciaJugador("JUG-2", "llegó tarde", s1));
		s1.agregarAsistencia(new AsistenciaJugador("JUG-5", "faltó", s1));
		SesionEntrenamientoConjunto s2 = new SesionEntrenamientoConjunto("S2", LocalDate.of(2026, 10, 8), 8, 60, "mario", null, "EQ-1");
		s2.agregarAsistencia(new AsistenciaJugador("JUG-1", "asistió", s2));
		SesionEntrenamientoConjunto s3 = new SesionEntrenamientoConjunto("S3", LocalDate.of(2026, 10, 14), 8, 60, "mario", null, "EQ-1");
		s3.agregarAsistencia(new AsistenciaJugador("JUG-1", "faltó", s3));
		s3.agregarAsistencia(new AsistenciaJugador("JUG-2", "faltó", s3));
		SesionEntrenamientoConjunto otra = new SesionEntrenamientoConjunto("S4", LocalDate.of(2026, 10, 6), 8, 60, "mario", null, "EQ-2");
		otra.agregarAsistencia(new AsistenciaJugador("JUG-9", "asistió", otra));
		for (var sesion : List.of(s1, s2, s3, otra)) {
			club.getSesionesEntrenamiento().agregarSesion(sesion);
		}
		DatosGrafica datos = graficas.calcularAsistenciaSemanal("EQ-1", LocalDate.of(2026, 10, 5), LocalDate.of(2026, 10, 25));
		assertEquals(List.of("10-05", "10-12", "10-19"), datos.getCategorias());
		assertEquals(List.of(75.0, 0.0, 0.0), valores(datos, "Asistencia (%)"));
		assertEquals("Asistencia (%)", datos.getEtiquetaEjeY());
		assertEquals(List.of(100.0), valores(graficas.calcularAsistenciaSemanal("EQ-2", LocalDate.of(2026, 10, 5), LocalDate.of(2026, 10, 11)),
				"Asistencia (%)"));
		assertTrue(graficas.calcularAsistenciaSemanal("EQ-9", LocalDate.of(2026, 10, 5), LocalDate.of(2026, 10, 25)).estaVacia());
		assertThrows(ElementoNoEncontradoException.class, () -> graficas.calcularAsistenciaSemanal("EQ-404", OCT_1, OCT_31));
	}

	private void prepararTorneos() {
		TorneoCompetitivo copa = new TorneoCompetitivo("T-1", "Copa Tenis", "tenis", "individual", "sencillos", "Libre", "Intermedio", 8,
				0, LocalDate.of(2026, 11, 10), 50000);
		for (int i = 1; i <= 3; i++) {
			copa.agregarInscripcion(new InscripcionTorneo("I-" + i, new ParticipanteIndividual("PA-" + i, "u" + i, "Intermedio", false),
					"regular", 50000, LocalDate.of(2026, 11, 1)));
		}
		copa.agregarPremio(new PremioEfectivo("PR-1", "T-1", 1, "sofia", LocalDate.of(2026, 11, 10), 70000));
		copa.agregarPremio(new BonoDescuento("B-1", "T-1", 2, "pedro", LocalDate.of(2026, 11, 10), 10));
		TorneoRecreativo recreativo = new TorneoRecreativo("T-2", "Recreativo Fútbol", "Fútbol", "equipo", "conjunto", "Libre", "Libre", 8,
				0, LocalDate.of(2026, 11, 15), 10);
		recreativo.agregarInscripcion(new InscripcionTorneo("I-4", new ParticipanteIndividual("PA-4", "u4", "Libre", false), "regular", 0,
				LocalDate.of(2026, 11, 2)));
		recreativo.agregarPremio(new BonoDescuento("B-2", "T-2", 1, "ana", LocalDate.of(2026, 11, 15), 10));
		club.getTorneos().agregarTorneo(copa);
		club.getTorneos().agregarTorneo(recreativo);
		VentaTienda conBono = new VentaTienda("VT-9", pedro, List.of(new ArticuloTienda("Raqueta", 80000, "Tenis")), new int[] { 1 },
				LocalDate.of(2026, 11, 12), 8000, 0, 13680);
		conBono.setIdBono("B-1");
		VentaTienda sinBono = new VentaTienda("VT-10", ana, List.of(new ArticuloTienda("Gorra", 30000, "Ropa")), new int[] { 1 },
				LocalDate.of(2026, 11, 12), 3000, 0, 5130);
		VentaCafeteria cafeConBono = new VentaCafeteria("VC-9", ana, List.of(new Bebida("Café", 30000, true)), new int[] { 1 },
				LocalDate.of(2026, 11, 16), 0, 0, 2160, 3000);
		cafeConBono.setIdBono("B-2");
		club.getTienda().agregarVenta(conBono);
		club.getTienda().agregarVenta(sinBono);
		club.getCafeteria().agregarVenta(cafeConBono);
	}

	@Test
	void finanzasDeTorneosCalculanRecaudoPremiosBonosEImpacto() throws Exception {
		prepararTorneos();
		List<FinanzasTorneo> finanzas = graficas.calcularFinanzasTorneos("todos", "Todos", LocalDate.of(2026, 11, 1),
				LocalDate.of(2026, 11, 30));
		assertEquals(2, finanzas.size());
		FinanzasTorneo copa = finanzas.get(0);
		assertEquals("T-1", copa.getIdTorneo());
		assertEquals(150000, copa.getRecaudo(), 0.01);
		assertEquals(70000, copa.getPremiosEfectivo(), 0.01);
		assertEquals(8000, copa.getDescuentosBonos(), 0.01);
		assertEquals(72000, copa.getImpactoNeto(), 0.01);
		FinanzasTorneo recreativo = finanzas.get(1);
		assertEquals(0, recreativo.getRecaudo(), 0.01);
		assertEquals(0, recreativo.getPremiosEfectivo(), 0.01);
		assertEquals(3000, recreativo.getDescuentosBonos(), 0.01);
		assertEquals(-3000, recreativo.getImpactoNeto(), 0.01);
	}

	@Test
	void finanzasDeTorneosFiltranPorDeporteTipoYFecha() throws Exception {
		prepararTorneos();
		LocalDate inicio = LocalDate.of(2026, 11, 1);
		LocalDate fin = LocalDate.of(2026, 11, 30);
		assertEquals(List.of("T-1"), graficas.calcularFinanzasTorneos("tenis", "Todos", inicio, fin).stream().map(FinanzasTorneo::getIdTorneo)
				.toList());
		assertEquals(List.of("T-2"), graficas.calcularFinanzasTorneos("todos", "recreativo", inicio, fin).stream()
				.map(FinanzasTorneo::getIdTorneo).toList());
		assertTrue(graficas.calcularFinanzasTorneos("todos", "Todos", OCT_1, OCT_31).isEmpty());
		assertThrows(ValorInvalidoException.class, () -> graficas.calcularFinanzasTorneos("todos", "Todos", fin, inicio));
	}

	@Test
	void graficaDeFinanzasTieneUnaCategoriaPorTorneoYCuatroSeries() throws Exception {
		prepararTorneos();
		DatosGrafica datos = graficas.calcularGraficaFinanzasTorneos("todos", "Todos", LocalDate.of(2026, 11, 1), LocalDate.of(2026, 11, 30));
		assertEquals(List.of("Copa Tenis", "Recreativo Fútbol"), datos.getCategorias());
		assertEquals(List.of("Recaudo", "Premios en efectivo", "Descuentos de bonos", "Impacto neto"), List.copyOf(datos.getSeries().keySet()));
		assertEquals(List.of(150000.0, 0.0), valores(datos, "Recaudo"));
		assertEquals(List.of(70000.0, 0.0), valores(datos, "Premios en efectivo"));
		assertEquals(List.of(8000.0, 3000.0), valores(datos, "Descuentos de bonos"));
		assertEquals(List.of(72000.0, -3000.0), valores(datos, "Impacto neto"));
		assertTrue(graficas.calcularGraficaFinanzasTorneos("baloncesto", "Todos", LocalDate.of(2026, 11, 1), LocalDate.of(2026, 11, 30))
				.estaVacia());
	}

	@Test
	void controladorAdministradorDelegaEnCentralGraficas() throws Exception {
		ControladorAdministrador adm = new ControladorAdministrador(club);
		assertEquals(List.of(2.0, 1.0, 1.0), valores(adm.obtenerGraficaResultados("equipo", "EQ-1", OCT_1, OCT_31, "todos"), "Partidos"));
		assertEquals(List.of(2.0, 1.0, 0.0), valores(adm.obtenerGraficaResultados("jugador", "JUG-3", OCT_1, OCT_31, "todos"), "Partidos"));
		assertEquals(List.of(5.0, 1.0), valores(adm.obtenerGraficaEstadisticaEquipo("EQ-1", "goles", OCT_1, OCT_31, "todos"), "goles"));
		assertEquals(List.of("EQ-1 · Fútbol A", "EQ-2 · Fútbol B", "EQ-9 · Básquet"), List.of(adm.getOpcionesEquipos()));
		assertEquals(List.of("JUG-3 · sofia", "JUG-4 · pedro"), List.of(adm.getOpcionesJugadoresIndividuales()).stream().sorted().toList());
		assertEquals(List.of("todos", "Baloncesto", "Fútbol", "tenis"), List.of(adm.getOpcionesDeportes()));
		assertEquals(List.of("todos", "interno", "competencia", "torneo", "práctica"), List.of(adm.getOpcionesTiposCompetencia()));
		assertEquals(List.of("goles", "asistencias"), List.of(adm.getOpcionesEstadisticas("Fútbol")));
		assertTrue(adm.obtenerGraficaIngresos(LocalDate.of(2026, 1, 1)).estaVacia());
		assertTrue(adm.obtenerGraficaElo("JUG-3", OCT_1, OCT_31).getCategorias().size() > 0);
		assertTrue(adm.obtenerGraficaAsistencia("EQ-1", OCT_1, OCT_31).estaVacia());
		assertTrue(adm.obtenerGraficaFinanzasTorneos("todos", "Todos", OCT_1, OCT_31).estaVacia());
	}
}
