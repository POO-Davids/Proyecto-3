package graficas;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import controladores.CentralClubSeneca;
import controladores.ControladorAdministrador;
import equipos.Equipo;

class EquiposDeDeporteTest {

	private CentralClubSeneca club;
	private CentralGraficas graficas;

	@BeforeEach
	void preparar() {
		club = new CentralClubSeneca("sin-datos-equipos-deporte");
		graficas = club.getGraficas();
		club.getEquipos().agregarEquipo(new Equipo("EQ-1", "Fútbol A", "Fútbol", "Mayores", 20));
		club.getEquipos().agregarEquipo(new Equipo("EQ-2", "Fútbol B", "Fútbol", "Sub-17", 20));
		club.getEquipos().agregarEquipo(new Equipo("EQ-3", "Básquet", "Baloncesto", "Mayores", 12));
	}

	private Set<String> conjunto(String[] valores) {
		return new HashSet<>(Arrays.asList(valores));
	}

	@Test
	void devuelveSoloLosEquiposDelDeporte() {
		assertEquals(Set.of("EQ-1", "EQ-2"), conjunto(graficas.getEquiposDeDeporte("Fútbol")));
		assertArrayEquals(new String[] { "EQ-3" }, graficas.getEquiposDeDeporte("Baloncesto"));
	}

	@Test
	void ignoraMayusculasDelDeporte() {
		assertEquals(Set.of("EQ-1", "EQ-2"), conjunto(graficas.getEquiposDeDeporte("fútbol")));
		assertArrayEquals(new String[] { "EQ-3" }, graficas.getEquiposDeDeporte("BALONCESTO"));
	}

	@Test
	void deporteSinEquiposDevuelveArregloVacio() {
		assertEquals(0, graficas.getEquiposDeDeporte("tenis").length);
	}

	@Test
	void todosVacioONuloNoFiltran() {
		Set<String> todos = Set.of("EQ-1", "EQ-2", "EQ-3");
		assertTrue(conjunto(graficas.getEquiposDeDeporte("todos")).containsAll(todos));
		assertTrue(conjunto(graficas.getEquiposDeDeporte("")).containsAll(todos));
		assertTrue(conjunto(graficas.getEquiposDeDeporte(null)).containsAll(todos));
		assertEquals(club.getEquipos().getEquipos().size(), graficas.getEquiposDeDeporte("todos").length);
	}

	@Test
	void reflejaEquiposCreadosDespues() {
		club.getEquipos().agregarEquipo(new Equipo("EQ-4", "Básquet B", "Baloncesto", "Sub-17", 12));
		assertEquals(Set.of("EQ-3", "EQ-4"), conjunto(graficas.getEquiposDeDeporte("Baloncesto")));
	}

	@Test
	void controladorArmaLasOpcionesConIdYNombre() {
		ControladorAdministrador adm = new ControladorAdministrador(club);
		assertEquals(Set.of("EQ-1 · Fútbol A", "EQ-2 · Fútbol B"), conjunto(adm.getOpcionesEquipos("Fútbol")));
		assertArrayEquals(new String[] { "EQ-3 · Básquet" }, adm.getOpcionesEquipos("Baloncesto"));
		assertEquals(0, adm.getOpcionesEquipos("tenis").length);
		assertEquals(adm.getOpcionesEquipos().length, adm.getOpcionesEquipos("todos").length);
	}
}
