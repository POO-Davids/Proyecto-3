package interfazgrafica.pantallasadministrador;

import java.awt.FlowLayout;
import java.time.DateTimeException;
import java.time.LocalDate;

import javax.swing.Box;
import javax.swing.JPanel;

import controladores.ControladorAdministrador;
import excepciones.ClubSenecaException;
import interfazgrafica.componentes.BotonPrincipal;
import interfazgrafica.componentes.BotonSecundario;
import interfazgrafica.componentes.CampoSeleccion;
import interfazgrafica.componentes.CampoTexto;
import interfazgrafica.componentes.Tarjeta;
import interfazgrafica.paneles.PanelAdministrador;

public class PantallaReportes extends PantallaAdministrador {

	public PantallaReportes(PanelAdministrador panel, ControladorAdministrador controlador) {
		super(panel, controlador, "Reportes");
		putClientProperty("Generar reporte", (Runnable) this::mostrarGenerarReporte);
		putClientProperty("Consultar historial", (Runnable) this::mostrarConsultarHistorial);
		putClientProperty("Registrar pago de mensualidad", (Runnable) this::mostrarRegistrarPagoMensualidad);
	}

	public void mostrarGenerarReporte() {
		titulo = "Generar reporte";
		Tarjeta formulario = new Tarjeta("Parámetros");
		mostrarFormulario("Ventas, deportivo o asistencia", formulario);
		crearSeleccion("Tipo de reporte", new String[] { "ventas", "deportivo", "asistencia" });
		crearSeleccion("Rubro (ventas)", new String[] { "todos", "tienda", "cafeteria", "mensualidades" });
		crearSeleccion("Periodo (ventas)", new String[] { "diario", "semanal", "mensual" });
		crearCampo("Filtro (deportivo: id de competencia, deporte, equipo o vacío)");
		crearCampo("Fecha de inicio (yyyy-MM-dd)");
		crearCampo("Fecha de fin (yyyy-MM-dd; deportivo o asistencia)");
		JPanel botones = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 4));
		botones.setOpaque(false);
		botones.add(new BotonSecundario("Limpiar", e -> limpiar()));
		botones.add(Box.createHorizontalStrut(10));
		botones.add(new BotonPrincipal("Generar", e -> ejecutarGenerarReporte()));
		formulario.add(botones);
	}

	private void ejecutarGenerarReporte() {
		try {
			String tipo = ((CampoSeleccion) getClientProperty("Tipo de reporte")).getSeleccion();
			LocalDate inicio = leerFecha((CampoTexto) getClientProperty("Fecha de inicio (yyyy-MM-dd)"));
			String reporte;
			if (tipo.equals("ventas")) {
				String rubro = ((CampoSeleccion) getClientProperty("Rubro (ventas)")).getSeleccion();
				String periodo = ((CampoSeleccion) getClientProperty("Periodo (ventas)")).getSeleccion();
				LocalDate fin = switch (periodo) {
				case "semanal" -> inicio.plusDays(6);
				case "mensual" -> inicio.withDayOfMonth(inicio.lengthOfMonth());
				default -> inicio;
				};
				if (periodo.equals("mensual")) {
					inicio = inicio.withDayOfMonth(1);
				}
				reporte = controlador.generarReporte(tipo, rubro, inicio, fin);
			} else {
				String filtro = tipo.equals("deportivo")
						? ((CampoTexto) getClientProperty("Filtro (deportivo: id de competencia, deporte, equipo o vacío)")).getText().trim()
						: "";
				reporte = controlador.generarReporte(tipo, filtro, inicio,
						leerFecha((CampoTexto) getClientProperty("Fecha de fin (yyyy-MM-dd; deportivo o asistencia)")));
			}
			mostrarResultado("Resultados", reporte);
		} catch (ClubSenecaException e) {
			mostrarError(e);
		} catch (NumberFormatException | DateTimeException e) {
			mostrarErrorFormato(e.getMessage());
		}
	}

	public void mostrarConsultarHistorial() {
		titulo = "Consultar historial";
		Tarjeta formulario = new Tarjeta("Búsqueda");
		mostrarFormulario("Partidos, entrenamientos y reservas", formulario);
		crearSeleccion("Tipo (partidos, entrenamientos, reservas, todo)", new String[] { "partidos", "entrenamientos", "reservas", "todo" });
		crearCampo("Inicio (yyyy-MM-dd)");
		crearCampo("Fin (yyyy-MM-dd)");
		JPanel botones = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 4));
		botones.setOpaque(false);
		botones.add(new BotonSecundario("Limpiar", e -> limpiar()));
		botones.add(Box.createHorizontalStrut(10));
		botones.add(new BotonPrincipal("Consultar", e -> ejecutarConsultarHistorial()));
		formulario.add(botones);
	}

	private void ejecutarConsultarHistorial() {
		try {
			mostrarResultado("Resultados",
					controlador.consultarHistorial(((CampoSeleccion) getClientProperty("Tipo (partidos, entrenamientos, reservas, todo)")).getSeleccion(),
							leerFecha((CampoTexto) getClientProperty("Inicio (yyyy-MM-dd)")),
							leerFecha((CampoTexto) getClientProperty("Fin (yyyy-MM-dd)"))));
		} catch (ClubSenecaException e) {
			mostrarError(e);
		} catch (NumberFormatException | DateTimeException e) {
			mostrarErrorFormato(e.getMessage());
		}
	}

	public void mostrarRegistrarPagoMensualidad() {
		titulo = "Registrar pago de mensualidad";
		Tarjeta formulario = new Tarjeta("Pago");
		mostrarFormulario("Pago de un socio", formulario);
		crearCampo("Username del socio");
		crearCampo("Valor");
		crearCampo("Fecha (yyyy-MM-dd)");
		JPanel botones = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 4));
		botones.setOpaque(false);
		botones.add(new BotonSecundario("Limpiar", e -> limpiar()));
		botones.add(Box.createHorizontalStrut(10));
		botones.add(new BotonPrincipal("Registrar pago", e -> ejecutarRegistrarPagoMensualidad()));
		formulario.add(botones);
	}

	private void ejecutarRegistrarPagoMensualidad() {
		try {
			String socio = ((CampoTexto) getClientProperty("Username del socio")).getText().trim();
			float valor = leerDecimal((CampoTexto) getClientProperty("Valor"));
			controlador.registrarPagoMensualidad(socio, valor, leerFecha((CampoTexto) getClientProperty("Fecha (yyyy-MM-dd)")));
			mostrarExito("Pago registrado", "El pago de la mensualidad quedó registrado.\nSocio: " + socio + "\nValor: $" + String.format("%.0f", valor));
		} catch (ClubSenecaException e) {
			mostrarError(e);
		} catch (NumberFormatException | DateTimeException e) {
			mostrarErrorFormato(e.getMessage());
		}
	}

	@Override
	protected String[] getOpciones() {
		return new String[] { "Generar reporte", "Consultar historial", "Registrar pago de mensualidad" };
	}
}
