package interfazgrafica.graficas;

import java.awt.Component;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

import javax.swing.JRadioButton;

import org.jfree.chart.JFreeChart;

import controladores.ControladorAdministrador;
import excepciones.ClubSenecaException;
import graficas.DatosGrafica;
import interfazgrafica.componentes.GrupoRadio;
import interfazgrafica.paneles.PanelAdministrador;
import interfazgrafica.pantallasadministrador.PantallaAdministrador;

public class PantallaGraficas extends PantallaAdministrador {

	private String tipoGrafica;
	private GrupoRadio variante;
	private PanelFiltrosGrafica filtros;
	private PanelGrafica grafica;

	public PantallaGraficas(PanelAdministrador panel, ControladorAdministrador controlador) {
		super(panel, controlador, "Gráficas");
		filtros = new PanelFiltrosGrafica();
		grafica = new PanelGrafica();
		variante = new GrupoRadio(new String[] { "Equipo", "Jugador" });
		tipoGrafica = "";
		filtros.putClientProperty("alLimpiar", (Runnable) () -> grafica.setVisible(false));
		putClientProperty("Gráfica de resultados", (Runnable) this::mostrarGraficaResultados);
		putClientProperty("Gráfica de barras", (Runnable) this::mostrarGraficaBarras);
		putClientProperty("Gráfica de líneas", (Runnable) this::mostrarGraficaLineas);
		putClientProperty("Finanzas de torneos", (Runnable) this::mostrarFinanzasTorneos);
	}

	public void mostrarGraficaResultados() {
		if (!"resultados".equals(tipoGrafica)) {
			variante = new GrupoRadio(new String[] { "Equipo", "Jugador" });
			for (Component radio : variante.getComponents()) {
				((JRadioButton) radio).addActionListener(e -> mostrarGraficaResultados());
			}
		}
		tipoGrafica = "resultados";
		titulo = "Gráfica de resultados";
		mostrarFormulario("Victorias, derrotas y empates de un equipo o jugador", null);
		filtros.putClientProperty("variante", variante);
		filtros.putClientProperty("etiquetaVariante", "Sujeto");
		add(filtros);
		add(grafica);
		grafica.setVisible(false);
		grafica.setEncabezado(titulo, "pastel");
		String seleccion = variante.getSeleccion();
		if (seleccion.equals("Jugador")) {
			filtros.mostrarSoloFiltros(new String[] { "Jugador", "Tipo de competencia", "Fecha inicio", "Fecha fin" });
			filtros.setOpciones("Jugador", controlador.getOpcionesJugadoresIndividuales());
		} else {
			filtros.mostrarSoloFiltros(new String[] { "Equipo", "Tipo de competencia", "Fecha inicio", "Fecha fin" });
			filtros.setOpciones("Equipo", controlador.getOpcionesEquipos());
		}
		filtros.setOpciones("Tipo de competencia", controlador.getOpcionesTiposCompetencia());
		filtros.setAlCambiar(this::ejecutarActualizarGrafica);
		ejecutarActualizarGrafica();
	}

	public void mostrarGraficaBarras() {
		if (!"barras".equals(tipoGrafica)) {
			variante = new GrupoRadio(new String[] { "Estadistica de un equipo", "Ingresos de 5 dias" });
			for (Component radio : variante.getComponents()) {
				((JRadioButton) radio).addActionListener(e -> mostrarGraficaBarras());
			}
		}
		tipoGrafica = "barras";
		titulo = "Gráfica de barras";
		mostrarFormulario("Compara una estadística entre los jugadores de un equipo o los ingresos de 5 días", null);
		filtros.putClientProperty("variante", variante);
		filtros.putClientProperty("etiquetaVariante", "Comparación");
		add(filtros);
		add(grafica);
		grafica.setVisible(false);
		grafica.setEncabezado(titulo, "barras");
		String seleccion = variante.getSeleccion();
		if (seleccion.equals("Ingresos de 5 dias")) {
			filtros.mostrarSoloFiltros(new String[] { "Fecha inicio" });
		} else {
			filtros.mostrarSoloFiltros(
					new String[] { "Deporte", "Equipo", "Estadistica", "Tipo de competencia", "Fecha inicio", "Fecha fin" });
			filtros.setOpciones("Deporte", controlador.getOpcionesDeportes());
			String deporte = filtros.getFiltro("Deporte");
			filtros.setOpciones("Equipo", controlador.getOpcionesEquipos(deporte));
			filtros.setOpciones("Estadistica", controlador.getOpcionesEstadisticas(deporte));
			filtros.setOpciones("Tipo de competencia", controlador.getOpcionesTiposCompetencia());
		}
		filtros.setAlCambiar(this::ejecutarActualizarGrafica);
		if (!seleccion.equals("Ingresos de 5 dias")) {
			filtros.setAlCambiarFiltro("Deporte", this::actualizarEquiposPorDeporte);
		}
		ejecutarActualizarGrafica();
	}

	public void mostrarGraficaLineas() {
		if (!"lineas".equals(tipoGrafica)) {
			variante = new GrupoRadio(new String[] { "ELO semanal", "Asistencia semanal" });
			for (Component radio : variante.getComponents()) {
				((JRadioButton) radio).addActionListener(e -> mostrarGraficaLineas());
			}
		}
		tipoGrafica = "lineas";
		titulo = "Gráfica de líneas";
		mostrarFormulario("Evolución del ELO de un jugador o asistencia semanal de un equipo", null);
		filtros.putClientProperty("variante", variante);
		filtros.putClientProperty("etiquetaVariante", "Evolución de");
		add(filtros);
		add(grafica);
		grafica.setVisible(false);
		grafica.setEncabezado(titulo, "lineas");
		String seleccion = variante.getSeleccion();
		if (seleccion.equals("Asistencia semanal")) {
			filtros.mostrarSoloFiltros(new String[] { "Equipo", "Fecha inicio", "Fecha fin" });
			filtros.setOpciones("Equipo", controlador.getOpcionesEquipos());
		} else {
			filtros.mostrarSoloFiltros(new String[] { "Jugador", "Fecha inicio", "Fecha fin" });
			filtros.setOpciones("Jugador", controlador.getOpcionesJugadoresIndividuales());
		}
		filtros.setAlCambiar(this::ejecutarActualizarGrafica);
		ejecutarActualizarGrafica();
	}

	public void mostrarFinanzasTorneos() {
		tipoGrafica = "finanzas";
		titulo = "Finanzas de torneos";
		mostrarFormulario("Recaudo, premios, descuentos de bonos e impacto neto por torneo", null);
		filtros.putClientProperty("variante", null);
		filtros.putClientProperty("etiquetaVariante", null);
		add(filtros);
		add(grafica);
		grafica.setVisible(false);
		grafica.setEncabezado(titulo, "trofeo");
		filtros.mostrarSoloFiltros(new String[] { "Deporte", "Tipo de torneo", "Fecha inicio", "Fecha fin" });
		filtros.setOpciones("Deporte", controlador.getOpcionesDeportes());
		filtros.setOpciones("Tipo de torneo", new String[] { "Todos", "competitivo", "recreativo" });
		filtros.setAlCambiar(this::ejecutarActualizarGrafica);
		ejecutarActualizarGrafica();
	}

	private void ejecutarActualizarGrafica() {
		try {
			String seleccion = variante.getSeleccion();
			DatosGrafica datos;
			if (tipoGrafica.equals("resultados")) {
				String sujeto = seleccion.equals("Jugador") ? "jugador" : "equipo";
				String id = filtros.getFiltro(seleccion.equals("Jugador") ? "Jugador" : "Equipo");
				String tipoCompetencia = filtros.getFiltro("Tipo de competencia");
				LocalDate inicio = filtros.getFechaInicio();
				LocalDate fin = filtros.getFechaFin();
				datos = controlador.obtenerGraficaResultados(sujeto, id, inicio, fin, tipoCompetencia);
			} else if (tipoGrafica.equals("barras") && seleccion.equals("Estadistica de un equipo")) {
				String idEquipo = filtros.getFiltro("Equipo");
				String estadistica = filtros.getFiltro("Estadistica");
				String tipoCompetencia = filtros.getFiltro("Tipo de competencia");
				LocalDate inicio = filtros.getFechaInicio();
				LocalDate fin = filtros.getFechaFin();
				datos = controlador.obtenerGraficaEstadisticaEquipo(idEquipo, estadistica, inicio, fin, tipoCompetencia);
			} else if (tipoGrafica.equals("barras")) {
				LocalDate inicio = filtros.getFechaInicio();
				datos = controlador.obtenerGraficaIngresos(inicio);
			} else if (tipoGrafica.equals("lineas") && seleccion.equals("ELO semanal")) {
				String idJugador = filtros.getFiltro("Jugador");
				LocalDate inicio = filtros.getFechaInicio();
				LocalDate fin = filtros.getFechaFin();
				datos = controlador.obtenerGraficaElo(idJugador, inicio, fin);
			} else if (tipoGrafica.equals("lineas")) {
				String idEquipo = filtros.getFiltro("Equipo");
				LocalDate inicio = filtros.getFechaInicio();
				LocalDate fin = filtros.getFechaFin();
				datos = controlador.obtenerGraficaAsistencia(idEquipo, inicio, fin);
			} else {
				String deporte = filtros.getFiltro("Deporte");
				String tipoTorneo = filtros.getFiltro("Tipo de torneo");
				LocalDate inicio = filtros.getFechaInicio();
				LocalDate fin = filtros.getFechaFin();
				datos = controlador.obtenerGraficaFinanzasTorneos(deporte, tipoTorneo, inicio, fin);
			}
			if (!datos.estaVacia()) {
				ConstructorGraficas constructor = new ConstructorGraficas();
				JFreeChart nueva;
				if (tipoGrafica.equals("resultados")) {
					nueva = constructor.crearPastel(datos);
				} else if (tipoGrafica.equals("barras")) {
					nueva = constructor.crearBarras(datos);
				} else if (tipoGrafica.equals("lineas")) {
					nueva = constructor.crearLineas(datos);
				} else {
					nueva = constructor.crearBarrasAgrupadas(datos);
				}
				grafica.mostrar(nueva);
			} else {
				grafica.mostrarVacio("Sin datos para los filtros elegidos");
			}
		} catch (DateTimeParseException e) {
			mostrarErrorFormato(e.getMessage());
		} catch (ClubSenecaException e) {
			mostrarError(e);
		}
	}

	private void actualizarEquiposPorDeporte() {
		String deporte = filtros.getFiltro("Deporte");
		String[] equipos = controlador.getOpcionesEquipos(deporte);
		filtros.setOpciones("Equipo", equipos);
		filtros.setOpciones("Estadistica", controlador.getOpcionesEstadisticas(deporte));
		if (equipos.length == 0) {
			grafica.mostrarVacio("No hay equipos de este deporte");
		}
	}

	@Override
	protected String[] getOpciones() {
		return new String[] { "Gráfica de resultados", "Gráfica de barras", "Gráfica de líneas", "Finanzas de torneos" };
	}

	@Override
	protected String[] getIconos() {
		return new String[] { "pastel", "barras", "lineas", "trofeo" };
	}
}
