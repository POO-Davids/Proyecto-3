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
import interfazgrafica.componentes.SelectorHoras;
import interfazgrafica.componentes.Tarjeta;
import interfazgrafica.paneles.PanelAdministrador;

public class PantallaInstalaciones extends PantallaAdministrador {

	public PantallaInstalaciones(PanelAdministrador panel, ControladorAdministrador controlador) {
		super(panel, controlador, "Instalaciones");
		putClientProperty("Agregar instalación", (Runnable) this::mostrarAgregarInstalacion);
		putClientProperty("Máximo de instalaciones simultáneas", (Runnable) this::mostrarMaximoInstalacionesSimultaneas);
		putClientProperty("Eliminar instalación", (Runnable) this::mostrarEliminarInstalacion);
		putClientProperty("Cambiar horario de instalación", (Runnable) this::mostrarCambiarHorarioInstalacion);
	}

	public void mostrarAgregarInstalacion() {
		titulo = "Agregar instalación";
		Tarjeta formulario = new Tarjeta("Instalación");
		mostrarFormulario("Crea una cancha o salón", formulario);
		crearCampo("Tipo (tenis, padel, mesa, grupal)");
		crearCampo("Jugadores que admite");
		formulario.add(new JLabel("¿Es techada?"));
		GrupoRadio techada = new GrupoRadio(new String[] { "Sí", "No" });
		putClientProperty("¿Es techada?", techada);
		formulario.add(techada);
		JPanel botones = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 4));
		botones.setOpaque(false);
		botones.add(new BotonSecundario("Limpiar", e -> limpiar()));
		botones.add(Box.createHorizontalStrut(10));
		botones.add(new BotonPrincipal("Agregar", e -> ejecutarAgregarInstalacion()));
		formulario.add(botones);
	}

	private void ejecutarAgregarInstalacion() {
		try {
			String tipo = ((CampoTexto) getClientProperty("Tipo (tenis, padel, mesa, grupal)")).getText().trim();
			controlador.agregarInstalacion(tipo, leerEntero((CampoTexto) getClientProperty("Jugadores que admite")),
					((GrupoRadio) getClientProperty("¿Es techada?")).getSeleccion().equals("Sí"));
			mostrarExito("Instalación agregada", "La instalación quedó registrada.\nTipo: " + tipo);
		} catch (ClubSenecaException e) {
			mostrarError(e);
		} catch (NumberFormatException | DateTimeException e) {
			mostrarErrorFormato(e.getMessage());
		}
	}

	public void mostrarMaximoInstalacionesSimultaneas() {
		titulo = "Máximo de instalaciones simultáneas";
		Tarjeta formulario = new Tarjeta("Límite");
		mostrarFormulario("Límite por tipo de instalación", formulario);
		crearCampo("Tipo");
		crearCampo("Máximo");
		JPanel botones = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 4));
		botones.setOpaque(false);
		botones.add(new BotonSecundario("Limpiar", e -> limpiar()));
		botones.add(Box.createHorizontalStrut(10));
		botones.add(new BotonPrincipal("Guardar", e -> ejecutarSetMaximoInstalacionesSimultaneas()));
		formulario.add(botones);
	}

	private void ejecutarSetMaximoInstalacionesSimultaneas() {
		try {
			String tipo = ((CampoTexto) getClientProperty("Tipo")).getText().trim();
			int maximo = leerEntero((CampoTexto) getClientProperty("Máximo"));
			controlador.setMaximoInstalacionesSimultaneas(tipo, maximo);
			mostrarExito("Máximo actualizado", "El límite quedó actualizado.\nTipo: " + tipo + "\nMáximo: " + maximo);
		} catch (ClubSenecaException e) {
			mostrarError(e);
		} catch (NumberFormatException | DateTimeException e) {
			mostrarErrorFormato(e.getMessage());
		}
	}

	public void mostrarEliminarInstalacion() {
		titulo = "Eliminar instalación";
		Tarjeta formulario = new Tarjeta("Instalación");
		mostrarFormulario("Retira una instalación sin reservas futuras", formulario);
		crearCampo("Id de la instalación");
		JPanel botones = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 4));
		botones.setOpaque(false);
		botones.add(new BotonSecundario("Limpiar", e -> limpiar()));
		botones.add(Box.createHorizontalStrut(10));
		botones.add(new BotonDestructivo("Eliminar", e -> ejecutarEliminarInstalacion()));
		formulario.add(botones);
	}

	private void ejecutarEliminarInstalacion() {
		try {
			String idInstalacion = ((CampoTexto) getClientProperty("Id de la instalación")).getText().trim();
			controlador.eliminarInstalacion(idInstalacion);
			mostrarExito("Instalación eliminada", "La instalación fue retirada.\nInstalación: " + idInstalacion);
		} catch (ClubSenecaException e) {
			mostrarError(e);
		}
	}

	public void mostrarCambiarHorarioInstalacion() {
		titulo = "Cambiar horario de instalación";
		Tarjeta formulario = new Tarjeta("Horario");
		mostrarFormulario("Define las horas abiertas de una fecha", formulario);
		crearCampo("Id de la instalación");
		crearCampo("Fecha (yyyy-MM-dd)");
		formulario.add(new JLabel("Horas abiertas"));
		SelectorHoras horas = new SelectorHoras();
		putClientProperty("Horas abiertas", horas);
		formulario.add(horas);
		JPanel botones = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 4));
		botones.setOpaque(false);
		botones.add(new BotonSecundario("Limpiar", e -> limpiar()));
		botones.add(Box.createHorizontalStrut(10));
		botones.add(new BotonPrincipal("Guardar horario", e -> ejecutarCambiarHorarioInstalacion()));
		formulario.add(botones);
	}

	private void ejecutarCambiarHorarioInstalacion() {
		try {
			String idInstalacion = ((CampoTexto) getClientProperty("Id de la instalación")).getText().trim();
			controlador.cambiarHorarioInstalacion(idInstalacion, leerFecha((CampoTexto) getClientProperty("Fecha (yyyy-MM-dd)")),
					((SelectorHoras) getClientProperty("Horas abiertas")).getHorario());
			mostrarExito("Horario actualizado", "El horario de la instalación quedó actualizado.\nInstalación: " + idInstalacion);
		} catch (ClubSenecaException e) {
			mostrarError(e);
		} catch (NumberFormatException | DateTimeException e) {
			mostrarErrorFormato(e.getMessage());
		}
	}

	@Override
	protected String[] getOpciones() {
		return new String[] { "Agregar instalación", "Máximo de instalaciones simultáneas", "Eliminar instalación",
				"Cambiar horario de instalación" };
	}
}
