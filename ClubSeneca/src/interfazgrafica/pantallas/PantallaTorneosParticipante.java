package interfazgrafica.pantallas;

import java.awt.FlowLayout;
import java.time.DateTimeException;

import javax.swing.Box;
import javax.swing.JLabel;
import javax.swing.JPanel;

import controladores.ControladorParticipante;
import excepciones.ClubSenecaException;
import interfazgrafica.componentes.BotonDestructivo;
import interfazgrafica.componentes.BotonPrincipal;
import interfazgrafica.componentes.BotonSecundario;
import interfazgrafica.componentes.CajaAviso;
import interfazgrafica.componentes.CampoSeleccion;
import interfazgrafica.componentes.CampoTexto;
import interfazgrafica.componentes.Tarjeta;
import interfazgrafica.componentes.TarjetaResumen;
import interfazgrafica.paneles.PanelRol;

public class PantallaTorneosParticipante extends Pantalla {

	private ControladorParticipante controlador;

	public PantallaTorneosParticipante(PanelRol panel, ControladorParticipante controlador) {
		super(panel, "Torneos");
		this.controlador = controlador;
	}

	public void mostrarConsultarTorneos() {
		titulo = "Consultar Torneos";
		Tarjeta formulario = new Tarjeta("Filtros de búsqueda");
		mostrarFormulario("Encuentra los torneos del Club Seneca", formulario);
		crearSeleccion("Deporte", new String[] { "Todos los deportes", "tenis", "padel", "tenis de mesa", "Fútbol", "Baloncesto", "Voleibol" });
		crearSeleccion("Estado", new String[] { "Todos los estados", "Inscripciones abiertas", "En curso", "Finalizado" });
		JPanel botones = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 4));
		botones.setOpaque(false);
		botones.add(new BotonSecundario("Limpiar", e -> limpiar()));
		botones.add(Box.createHorizontalStrut(10));
		botones.add(new BotonPrincipal("Buscar", e -> ejecutarConsultarTorneos()));
		formulario.add(botones);
		mostrarEstadoVacio("Consulta los torneos disponibles", "Utiliza los filtros para realizar una busqueda.");
	}

	private void ejecutarConsultarTorneos() {
		CampoSeleccion deporte = (CampoSeleccion) getClientProperty("Deporte");
		CampoSeleccion estado = (CampoSeleccion) getClientProperty("Estado");
		try {
			String texto = controlador.consultarTorneos(deporte.getSelectedIndex() <= 0 ? "" : deporte.getSeleccion(),
					estado.getSelectedIndex() <= 0 ? "" : estado.getSeleccion());
			if (texto.equals("No hay torneos que coincidan")) {
				mostrarEstadoVacio("No hay torneos que coincidan", "Intenta cambiar los filtros de búsqueda.");
			} else {
				StringBuilder tabla = new StringBuilder("ID | Nombre | Deporte | Nivel/Cat. | Estado | Cupos");
				for (String linea : texto.split("\n")) {
					String[] campos = linea.split(" \\| ");
					tabla.append("\n").append(campos[0]).append(" | ").append(campos[1]).append(" | ").append(campos[2]).append(" | ")
							.append(campos[4].replace("nivel ", "").replace("categoría ", "")).append(" | ").append(campos[6]).append(" | ")
							.append(campos[7].replace("cupos libres ", ""));
				}
				mostrarResultado("Resultados", tabla.toString());
			}
		} catch (ClubSenecaException e) {
			mostrarError(e);
		}
	}

	public void mostrarConsultarDetalleTorneo() {
		titulo = "Consultar Torneos";
		Tarjeta formulario = new Tarjeta("Buscar torneo");
		mostrarFormulario("Encuentra los torneos del Club Seneca", formulario);
		crearCampo("Identificador del torneo");
		JPanel botones = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 4));
		botones.setOpaque(false);
		botones.add(new BotonSecundario("Limpiar", e -> limpiar()));
		botones.add(Box.createHorizontalStrut(10));
		botones.add(new BotonPrincipal("Consultar", e -> ejecutarConsultarDetalleTorneo()));
		formulario.add(botones);
		mostrarEstadoVacio("No se ha encontrado un torneo", "Ingresa el identificador para consultar su información.");
	}

	private void ejecutarConsultarDetalleTorneo() {
		CampoTexto campo = (CampoTexto) getClientProperty("Identificador del torneo");
		try {
			mostrarResultado("Informacion del torneo", controlador.consultarDetalleTorneo(campo.getText().trim()));
		} catch (ClubSenecaException e) {
			mostrarError(e);
		}
	}

	public void mostrarInscribirse() {
		titulo = "Inscribirme en un torneo";
		Tarjeta formulario = new Tarjeta("Datos de inscripcion");
		mostrarFormulario("Completa los datos para participar en un torneo", formulario);
		crearCampo("Id del torneo");
		crearSeleccion("Forma", new String[] { "individual", "pareja" });
		crearCampo("Username del compañero (solo pareja)");
		crearCampo("Nivel declarado (vacío si es socio)");
		JPanel botones = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 4));
		botones.setOpaque(false);
		botones.add(new BotonSecundario("Limpiar", e -> limpiar()));
		botones.add(Box.createHorizontalStrut(10));
		botones.add(new BotonPrincipal("Inscribirse", e -> ejecutarInscribirse()));
		formulario.add(botones);
		JLabel etiquetaResumen = new JLabel("Resumen de la inscripción");
		etiquetaResumen.setFont(new java.awt.Font(java.awt.Font.SANS_SERIF, java.awt.Font.PLAIN, 13));
		add(etiquetaResumen);
		TarjetaResumen resumen = new TarjetaResumen();
		resumen.agregarFila("Torneo", "—");
		resumen.setEstado("Sin inscripción");
		putClientProperty("resumen", resumen);
		add(resumen);
	}

	private void ejecutarInscribirse() {
		CampoSeleccion forma = (CampoSeleccion) getClientProperty("Forma");
		CampoTexto campoId = (CampoTexto) getClientProperty("Id del torneo");
		CampoTexto campoCompanero = (CampoTexto) getClientProperty("Username del compañero (solo pareja)");
		CampoTexto campoNivel = (CampoTexto) getClientProperty("Nivel declarado (vacío si es socio)");
		try {
			String seleccion = forma.getSeleccion();
			if (campoId.estaVacio()) {
				mostrarErrorFormato("Debe escribir el id del torneo");
				return;
			}
			String idTorneo = campoId.getText().trim();
			String nivelDeclarado = campoNivel.getText().trim();
			if (seleccion.equals("pareja")) {
				controlador.inscribirPareja(idTorneo, campoCompanero.getText().trim(), nivelDeclarado);
			} else {
				controlador.inscribirseIndividual(idTorneo, nivelDeclarado);
			}
			String detalle = controlador.consultarDetalleTorneo(idTorneo);
			String[] lineas = detalle.split("\n");
			String cupos = lineas[0].contains("cupos libres ") ? lineas[0].substring(lineas[0].lastIndexOf("cupos libres ") + 13).split(" \\| ")[0] : "";
			String inscripcion = "";
			for (int i = 1; i < lineas.length && !lineas[i].startsWith("Partidos:"); i++) {
				if (lineas[i].startsWith("- ")) {
					inscripcion = lineas[i];
				}
			}
			String[] partes = inscripcion.split(" \\| ");
			String tipoCupo = partes.length > 1 ? partes[1].replace("cupo ", "") : "";
			String tarifa = partes.length > 2 ? partes[2].replace("tarifa ", "") : "";
			TarjetaResumen resumen = (TarjetaResumen) getClientProperty("resumen");
			resumen.limpiar();
			resumen.agregarFila("Torneo", idTorneo);
			resumen.agregarFila("Tipo de cupo", tipoCupo);
			resumen.agregarFila("Tarifa", "$" + tarifa);
			resumen.agregarFila("Cupos disponibles", cupos);
			resumen.setEstado("Inscrito");
			mostrarExito("Inscripción registrada", "Tu inscripción ha sido registrada correctamente.\nID del torneo: " + idTorneo
					+ "\nTipo de cupo: " + tipoCupo + "\nTarifa: $" + tarifa + "\nCupos restantes: " + cupos);
		} catch (ClubSenecaException e) {
			mostrarError(e);
		} catch (NumberFormatException | DateTimeException e) {
			mostrarErrorFormato(e.getMessage());
		}
	}

	public void mostrarRetirarse() {
		titulo = "Retirarme de un torneo";
		Tarjeta formulario = new Tarjeta("Datos de inscripcion");
		mostrarFormulario("Gestiona la cancelación de tu inscripción", formulario);
		crearCampo("Identificador del torneo");
		formulario.add(new CajaAviso("Al retirarte del torneo perderás tu inscripción y se liberará tu cupo."));
		JPanel botones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 4));
		botones.setOpaque(false);
		botones.add(new BotonDestructivo("Confirmar retiro", e -> ejecutarRetirarse()));
		formulario.add(botones);
	}

	private void ejecutarRetirarse() {
		CampoTexto campo = (CampoTexto) getClientProperty("Identificador del torneo");
		try {
			String idTorneo = campo.getText().trim();
			controlador.retirarse(idTorneo);
			mostrarExito("Retiro exitoso", "Tu inscripción fue cancelada y el cupo quedó libre.\nID del torneo: " + idTorneo);
		} catch (ClubSenecaException e) {
			mostrarError(e);
		}
	}
}
