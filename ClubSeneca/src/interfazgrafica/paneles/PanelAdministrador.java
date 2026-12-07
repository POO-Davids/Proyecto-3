package interfazgrafica.paneles;

import java.util.ArrayList;
import java.util.List;

import controladores.ControladorAdministrador;
import interfazgrafica.graficas.PantallaGraficas;
import interfazgrafica.pantallasadministrador.PantallaAdministrador;
import interfazgrafica.pantallasadministrador.PantallaEquiposJugadores;
import interfazgrafica.pantallasadministrador.PantallaInstalaciones;
import interfazgrafica.pantallasadministrador.PantallaInventario;
import interfazgrafica.pantallasadministrador.PantallaPartidosCompetencias;
import interfazgrafica.pantallasadministrador.PantallaReportes;
import interfazgrafica.pantallasadministrador.PantallaSugerencias;
import interfazgrafica.pantallasadministrador.PantallaTorneosAdministrador;
import interfazgrafica.pantallasadministrador.PantallaTurnos;
import interfazgrafica.principal.VentanaPrincipal;

public class PanelAdministrador extends PanelRol {

	private List<PantallaAdministrador> secciones;

	public PanelAdministrador(VentanaPrincipal ventana, ControladorAdministrador controlador) {
		super(ventana, controlador, "Menu Administrador");
	}

	@Override
	protected void crearOpciones() {
		ControladorAdministrador administrador = (ControladorAdministrador) controlador;
		secciones = new ArrayList<>();
		PantallaTorneosAdministrador torneos = new PantallaTorneosAdministrador(this, administrador);
		PantallaReportes reportes = new PantallaReportes(this, administrador);
		secciones.add(torneos);
		secciones.add(new PantallaEquiposJugadores(this, administrador));
		secciones.add(new PantallaInventario(this, administrador));
		secciones.add(new PantallaTurnos(this, administrador));
		secciones.add(new PantallaInstalaciones(this, administrador));
		secciones.add(new PantallaPartidosCompetencias(this, administrador));
		secciones.add(reportes);
		secciones.add(new PantallaSugerencias(this, administrador));
		secciones.add(new PantallaGraficas(this, administrador));
		String[] descripciones = { "Administra los torneos internos", "Administra usuarios, equipos y jugadores",
				"Administra el inventario de la tienda y la cafetería", "Administra los turnos de los empleados",
				"Administra las instalaciones del club", "Administra partidos, competencias y grupos", "Genera reportes, historial y pagos",
				"Resuelve las sugerencias de artículos", "Visualiza datos deportivos y financieros" };
		for (int i = 0; i < secciones.size(); i++) {
			PantallaAdministrador seccion = secciones.get(i);
			String nombre = seccion.getName();
			seccion.putClientProperty(nombre, (Runnable) seccion::mostrarSeccion);
			agregarOpcion(nombre, descripciones[i], seccion);
		}
		torneos.putClientProperty("Reportes", (Runnable) () -> {
			abrirOpcion(reportes.getName());
			reportes.mostrarGenerarReporte();
		});
		torneos.putClientProperty("Consultar historial", (Runnable) () -> {
			abrirOpcion(reportes.getName());
			reportes.mostrarConsultarHistorial();
		});
	}
}
