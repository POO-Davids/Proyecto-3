package integracion;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.nio.file.Path;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import controladores.CentralClubSeneca;
import controladores.ControladorRol;

class GuardarAlSalirTest {

	@TempDir
	Path directorio;

	private CentralClubSeneca abrir() throws Exception {
		CentralClubSeneca club = new CentralClubSeneca(directorio.toString());
		club.cargarInformacion();
		return club;
	}

	@Test
	void cerrarSesionGuardaLosDatosYQuitaAlUsuarioActual() throws Exception {
		CentralClubSeneca club = abrir();
		club.registrarEstudianteNoSocio("Esteban", "esteban", "pw");
		ControladorRol controlador = club.iniciarSesion("esteban", "pw");
		assertNotNull(club.getUsuarioActual());
		controlador.cerrarSesion();
		assertNull(club.getUsuarioActual());
		CentralClubSeneca reabierto = abrir();
		reabierto.iniciarSesion("esteban", "pw");
		assertEquals("esteban", reabierto.getUsuarioActual().getUsername());
	}

	@Test
	void cerrarLaVentanaGuardaLosDatosSinCerrarSesion() throws Exception {
		CentralClubSeneca club = abrir();
		club.registrarPersonaExterna("Marta", "marta", "pw");
		club.guardarInformacion();
		CentralClubSeneca reabierto = abrir();
		reabierto.iniciarSesion("marta", "pw");
		assertEquals("PersonaExterna", reabierto.getUsuarioActual().getTipo());
	}
}
