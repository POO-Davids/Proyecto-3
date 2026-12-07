package graficas;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.file.Path;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import controladores.CentralClubSeneca;
import controladores.ControladorAdministrador;
import entrenamientos.AsistenciaJugador;
import entrenamientos.CentralSesionesEntrenamiento;
import entrenamientos.SesionEntrenamientoConjunto;
import entrenamientos.SesionEntrenamientoIndividual;
import equipos.Equipo;
import estadisticas.EstadisticaBasket;
import estadisticas.EstadisticaFutbol;
import estadisticas.EstadisticaTenisMesa;
import estadisticas.EstadisticaTenisPadel;
import estadisticas.EstadisticaVolley;
import jugadores.JugadorIndividual;
import partidos.PartidoInterno;
import partidos.PartidoTorneo;
import partidos.Partidos;
import premios.BonoDescuento;
import premios.PremioEfectivo;
import tiendas.ArticuloTienda;
import tiendas.Bebida;
import tiendas.PagoMensualidad;
import tiendas.VentaCafeteria;
import tiendas.VentaTienda;
import torneos.EquipoTorneo;
import torneos.InscripcionTorneo;
import torneos.ParticipanteIndividual;
import torneos.TorneoRecreativo;
import usuarios.Administrador;
import usuarios.Socio;

class ModeloGraficasTest {

	@TempDir
	Path dir;

	@Test
	void datosGraficaGuardaCategoriasYSeriesEnOrden() {
		DatosGrafica datos = new DatosGrafica("Título", "X", "Y");
		assertTrue(datos.estaVacia());
		datos.agregarCategoria("a");
		datos.agregarValor("s1", 0);
		assertFalse(datos.estaVacia());
		datos.agregarCategoria("b");
		datos.agregarValor("s1", 4);
		datos.agregarValor("s2", 1);
		assertFalse(datos.estaVacia());
		assertEquals(List.of("a", "b"), datos.getCategorias());
		assertEquals(List.of("s1", "s2"), List.copyOf(datos.getSeries().keySet()));
		assertEquals(List.of(0.0, 4.0), datos.getSeries().get("s1"));
		assertEquals("Título", datos.getTitulo());
		assertEquals("X", datos.getEtiquetaEjeX());
		assertEquals("Y", datos.getEtiquetaEjeY());
	}

	@Test
	void finanzasTorneoCalculaElImpactoNeto() {
		FinanzasTorneo finanzas = new FinanzasTorneo("T-1", "Copa", 200000, 120000, 30000);
		assertEquals(50000, finanzas.getImpactoNeto(), 0.01);
		assertEquals(-10000, new FinanzasTorneo("T-2", "Rec", 0, 0, 10000).getImpactoNeto(), 0.01);
	}

	@Test
	void estadisticasSeConsultanPorNombre() {
		EstadisticaFutbol futbol = new EstadisticaFutbol("J", 3, 2);
		assertEquals(3, futbol.getValor("goles"));
		assertEquals(2, futbol.getValor("asistencias"));
		assertEquals(0, futbol.getValor("aces"));
		assertEquals(7, new EstadisticaBasket("J", 7, 5).getValor("puntos"));
		assertEquals(5, new EstadisticaBasket("J", 7, 5).getValor("rebotes"));
		assertEquals(4, new EstadisticaVolley("J", 4, 1).getValor("aces"));
		assertEquals(11, new EstadisticaTenisMesa("J", 2, 11).getValor("puntosTotales"));
		EstadisticaTenisPadel tenis = new EstadisticaTenisPadel("J", 2, 12, 5, 3);
		assertEquals(5, tenis.getValor("aces"));
		assertEquals(3, tenis.getValor("erroresNoForzados"));
		assertEquals(List.of("aces", "bloqueos"), List.of(new EstadisticaVolley("J", 0, 0).getNombresEstadisticas()));
	}

	@Test
	void partidosConocenTipoYResultado() {
		Equipo a = new Equipo("EQ-1", "A", "Fútbol", "Mayores", 20);
		Equipo b = new Equipo("EQ-2", "B", "Fútbol", "Mayores", 20);
		PartidoInterno interno = new PartidoInterno("P1", a, b, LocalDateTime.of(2026, 10, 5, 10, 0), new String[0], new String[0]);
		assertEquals("interno", interno.getTipoCompetencia());
		interno.registrarMarcador(1, 2);
		assertNull(interno.getResultadoParaEquipo("EQ-1"));
		interno.setCerrado();
		assertEquals("derrota", interno.getResultadoParaEquipo("EQ-1"));
		assertEquals("victoria", interno.getResultadoParaEquipo("EQ-2"));
		assertNull(interno.getResultadoParaEquipo("EQ-3"));
		PartidoTorneo torneo = new PartidoTorneo("P2", "T-1", new EquipoTorneo("PA-1", a), new EquipoTorneo("PA-2", b),
				LocalDateTime.of(2026, 10, 6, 10, 0), "Fútbol", "Mayores");
		assertEquals("torneo", torneo.getTipoCompetencia());
		torneo.registrarMarcador(2, 2);
		assertEquals("empate", torneo.getResultadoParaEquipo("EQ-1"));
		Socio sofia = new Socio("sofia", "pw", "Sofía", "20");
		JugadorIndividual jugador = new JugadorIndividual("JUG-3", sofia, "tenis", "Intermedio", 1000);
		PartidoTorneo individual = new PartidoTorneo("P3", "T-2", new ParticipanteIndividual("PA-3", "pedro", "Intermedio", false),
				new ParticipanteIndividual("PA-4", "sofia", "Intermedio", false), LocalDateTime.of(2026, 10, 7, 10, 0), "tenis", "Intermedio");
		individual.registrarMarcador(0, 2);
		assertEquals("victoria", individual.getResultadoParaJugador(jugador));
		assertNull(interno.getResultadoParaJugador(jugador));
	}

	@Test
	void partidosSumanUnaEstadisticaPorJugador() {
		Partidos partidos = new Partidos(null);
		Equipo a = new Equipo("EQ-1", "A", "Fútbol", "Mayores", 20);
		Equipo b = new Equipo("EQ-2", "B", "Fútbol", "Mayores", 20);
		PartidoInterno p1 = new PartidoInterno("P1", a, b, LocalDateTime.of(2026, 10, 5, 10, 0), new String[0], new String[0]);
		p1.agregarEstadistica(new EstadisticaFutbol("JUG-1", 2, 1));
		p1.agregarEstadistica(new EstadisticaFutbol("JUG-2", 4, 0));
		PartidoInterno p2 = new PartidoInterno("P2", a, b, LocalDateTime.of(2026, 10, 9, 10, 0), new String[0], new String[0]);
		p2.agregarEstadistica(new EstadisticaFutbol("JUG-1", 1, 3));
		partidos.agregarPartido(p1);
		partidos.agregarPartido(p2);
		LocalDate inicio = LocalDate.of(2026, 10, 1);
		LocalDate fin = LocalDate.of(2026, 10, 31);
		assertEquals(3, partidos.sumarEstadistica("JUG-1", "goles", inicio, fin, "todos"));
		assertEquals(4, partidos.sumarEstadistica("JUG-1", "asistencias", inicio, fin, null));
		assertEquals(2, partidos.sumarEstadistica("JUG-1", "goles", inicio, LocalDate.of(2026, 10, 6), "interno"));
		assertEquals(0, partidos.sumarEstadistica("JUG-1", "goles", inicio, fin, "torneo"));
	}

	@Test
	void sesionesCuentanAsistentesYSeFiltranPorEquipo() {
		CentralSesionesEntrenamiento central = new CentralSesionesEntrenamiento();
		SesionEntrenamientoConjunto s1 = new SesionEntrenamientoConjunto("S1", LocalDate.of(2026, 10, 6), 8, 60, "mario", null, "EQ-1");
		s1.agregarAsistencia(new AsistenciaJugador("J1", "asistió", s1));
		s1.agregarAsistencia(new AsistenciaJugador("J2", "llegó tarde", s1));
		s1.agregarAsistencia(new AsistenciaJugador("J3", "faltó", s1));
		assertEquals(2, s1.contarAsistentes());
		assertEquals(3, s1.contarRegistros());
		SesionEntrenamientoConjunto s2 = new SesionEntrenamientoConjunto("S2", LocalDate.of(2026, 10, 20), 8, 60, "mario", null, "EQ-1");
		SesionEntrenamientoConjunto s3 = new SesionEntrenamientoConjunto("S3", LocalDate.of(2026, 10, 7), 8, 60, "mario", null, "EQ-2");
		SesionEntrenamientoIndividual s4 = new SesionEntrenamientoIndividual("S4", LocalDate.of(2026, 10, 7), 8, 60, "mario", null,
				new String[] { "J1" });
		central.agregarSesion(s1);
		central.agregarSesion(s2);
		central.agregarSesion(s3);
		central.agregarSesion(s4);
		assertEquals(List.of("S1"), central.getSesionesDeEquipo("EQ-1", LocalDate.of(2026, 10, 1), LocalDate.of(2026, 10, 15)).stream()
				.map(s -> s.getIdSesion()).toList());
		assertEquals(2, central.getSesionesDeEquipo("EQ-1", LocalDate.of(2026, 10, 1), LocalDate.of(2026, 10, 31)).size());
	}

	@Test
	void ventasCalculanIngresoSinImpuestosYDescuentoPorBono() {
		Socio ana = new Socio("ana", "pw", "Ana", "20");
		VentaTienda tienda = new VentaTienda("VT-1", ana, List.of(new ArticuloTienda("Raqueta", 100000, "Tenis")), new int[] { 2 },
				LocalDate.of(2026, 11, 1), 20000, 1000, 34010);
		assertEquals(179000, tienda.calcularIngresoSinImpuestos(), 0.01);
		assertEquals(0, tienda.getDescuentoPorBono(), 0.01);
		tienda.setIdBono("B-1");
		assertEquals("B-1", tienda.getIdBono());
		assertEquals(20000, tienda.getDescuentoPorBono(), 0.01);
		VentaCafeteria cafe = new VentaCafeteria("VC-1", ana, List.of(new Bebida("Café", 5000, true)), new int[] { 3 },
				LocalDate.of(2026, 11, 1), 2000, 0, 1200, 0);
		assertEquals(15000, cafe.calcularIngresoSinImpuestos(), 0.01);
		assertEquals(150000, new PagoMensualidad(ana, 150000, LocalDate.of(2026, 11, 1), "2026-11").calcularIngresoSinImpuestos(), 0.01);
	}

	@Test
	void tiendaYCafeteriaGuardanElBonoDeLaVenta() throws Exception {
		CentralClubSeneca club = new CentralClubSeneca(dir.toString());
		Socio ana = new Socio("ana", "pw", "Ana", "20");
		club.getTienda().agregarArticulo(new ArticuloTienda("Grip", 10000, "Tenis"));
		club.getTienda().abastecer("Grip", 5);
		club.getCafeteria().agregarArticulo(new Bebida("Café", 5000, true));
		club.getCafeteria().abastecer("Café", 5);
		BonoDescuento bono = new BonoDescuento("B-7", "T-1", 1, "ana", LocalDate.of(2026, 11, 1), 10);
		VentaTienda venta = club.getTienda().registrarVenta(ana, new String[] { "Grip" }, new int[] { 2 }, null, 0, bono);
		assertEquals("B-7", venta.getIdBono());
		assertEquals(2000, venta.getDescuentoPorBono(), 0.01);
		VentaCafeteria cafe = club.getCafeteria().registrarVenta(ana, new String[] { "Café" }, new int[] { 2 }, 0, 0, bono);
		assertEquals("B-7", cafe.getIdBono());
		assertEquals(1000, cafe.getDescuentoPorBono(), 0.01);
		assertNull(club.getTienda().registrarVenta(ana, new String[] { "Grip" }, new int[] { 1 }, null, 0).getIdBono());
	}

	@Test
	void torneoCalculaRecaudoPremiosYBonos() {
		TorneoRecreativo torneo = new TorneoRecreativo("T-1", "Rec", "tenis", "individual", "sencillos", "Libre", "Libre", 8, 0,
				LocalDate.of(2026, 11, 1), 10);
		torneo.agregarInscripcion(new InscripcionTorneo("I-1", new ParticipanteIndividual("PA-1", "a", "Libre", false), "regular", 20000,
				LocalDate.of(2026, 10, 1)));
		torneo.agregarInscripcion(new InscripcionTorneo("I-2", new ParticipanteIndividual("PA-2", "b", "Libre", false), "regular", 15000,
				LocalDate.of(2026, 10, 1)));
		torneo.agregarPremio(new PremioEfectivo("PR-1", "T-1", 1, "a", LocalDate.of(2026, 11, 1), 25000));
		torneo.agregarPremio(new PremioEfectivo("PR-2", "T-1", 2, "b", LocalDate.of(2026, 11, 1), 5000));
		torneo.agregarPremio(new BonoDescuento("B-1", "T-1", 3, "c", LocalDate.of(2026, 11, 1), 10));
		assertEquals(35000, torneo.calcularRecaudo(), 0.01);
		assertEquals(30000, torneo.calcularPremiosEfectivo(), 0.01);
		assertEquals(List.of("B-1"), torneo.getIdsBonos());
		assertEquals(3, torneo.getPremios().size());
	}

	@Test
	void jugadorIndividualConoceElEloAlCierreDeUnaFecha() {
		JugadorIndividual jugador = new JugadorIndividual("JUG-1", new Socio("ana", "pw", "Ana", "20"), "tenis", "Intermedio", 1000);
		assertEquals(1, jugador.getHistorialFechasElo().size());
		jugador.setElo(1020);
		assertEquals(2, jugador.getHistorialFechasElo().size());
		assertEquals(LocalDate.now(), jugador.getHistorialFechasElo().get(1));
		jugador.setHistorialElo(List.of(1000f, 1020f, 990f));
		jugador.setHistorialFechasElo(List.of(LocalDate.of(2026, 10, 1), LocalDate.of(2026, 10, 10), LocalDate.of(2026, 10, 20)));
		assertEquals(1000, jugador.getEloAl(LocalDate.of(2026, 9, 1)), 0.01);
		assertEquals(1000, jugador.getEloAl(LocalDate.of(2026, 10, 9)), 0.01);
		assertEquals(1020, jugador.getEloAl(LocalDate.of(2026, 10, 10)), 0.01);
		assertEquals(990, jugador.getEloAl(LocalDate.of(2026, 12, 1)), 0.01);
	}

	@Test
	void persistenciaGuardaFechasEloYBonoDeLasVentas() throws Exception {
		CentralClubSeneca club = new CentralClubSeneca(dir.toString());
		ControladorAdministrador adm = new ControladorAdministrador(club);
		adm.registrarUsuario(new Administrador("admin", "pw"));
		adm.registrarUsuario(new Socio("ana", "pw", "Ana", "20"));
		adm.crearJugador("ana", new JugadorIndividual("tmp", null, "tenis", "Intermedio", 1000));
		JugadorIndividual jugador = club.getJugadores().getJugadorIndividual("ana", "tenis");
		jugador.setHistorialElo(List.of(1000f, 1030f));
		jugador.setHistorialFechasElo(List.of(LocalDate.of(2026, 10, 1), LocalDate.of(2026, 10, 15)));
		club.getTienda().agregarArticulo(new ArticuloTienda("Grip", 10000, "Tenis"));
		VentaTienda venta = new VentaTienda("VT-1", club.getUsuarios().getUsuario("ana"), List.of(club.getTienda().getArticulo("Grip")),
				new int[] { 1 }, LocalDate.of(2026, 11, 1), 1000, 0, 1710);
		venta.setIdBono("B-9");
		club.getTienda().agregarVenta(venta);
		club.guardarInformacion();
		CentralClubSeneca cargado = new CentralClubSeneca(dir.toString());
		cargado.cargarInformacion();
		JugadorIndividual cargadoJugador = cargado.getJugadores().getJugadorIndividual("ana", "tenis");
		assertEquals(List.of(LocalDate.of(2026, 10, 1), LocalDate.of(2026, 10, 15)), cargadoJugador.getHistorialFechasElo());
		assertEquals(1030, cargadoJugador.getEloAl(LocalDate.of(2026, 10, 20)), 0.01);
		assertEquals("B-9", cargado.getTienda().getVentas().get(0).getIdBono());
	}
}
