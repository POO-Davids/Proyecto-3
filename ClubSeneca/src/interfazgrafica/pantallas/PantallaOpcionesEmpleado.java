package interfazgrafica.pantallas;

import java.awt.FlowLayout;
import java.time.DateTimeException;

import javax.swing.Box;
import javax.swing.JLabel;
import javax.swing.JPanel;

import controladores.ControladorEmpleado;
import excepciones.ClubSenecaException;
import interfazgrafica.componentes.BotonPrincipal;
import interfazgrafica.componentes.BotonSecundario;
import interfazgrafica.componentes.CampoTexto;
import interfazgrafica.componentes.GrupoRadio;
import interfazgrafica.componentes.SelectorHoras;
import interfazgrafica.componentes.Tarjeta;
import interfazgrafica.paneles.PanelRol;
import tiendas.Articulo;
import tiendas.ArticuloTienda;
import tiendas.Bebida;
import tiendas.Snack;

public class PantallaOpcionesEmpleado extends Pantalla {

	private ControladorEmpleado controlador;

	public PantallaOpcionesEmpleado(PanelRol panel, ControladorEmpleado controlador) {
		super(panel, "Empleado");
		this.controlador = controlador;
	}

	public void mostrarCompartirCodigoDescuento() {
		titulo = "Compartir código de descuento";
		Tarjeta formulario = new Tarjeta("Socio");
		mostrarFormulario("Comparte tu código de tienda con un socio", formulario);
		crearCampo("Username del socio");
		JPanel botones = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 4));
		botones.setOpaque(false);
		botones.add(new BotonSecundario("Limpiar", e -> limpiar()));
		botones.add(Box.createHorizontalStrut(10));
		botones.add(new BotonPrincipal("Compartir", e -> ejecutarCompartirCodigoDescuento()));
		formulario.add(botones);
	}

	private void ejecutarCompartirCodigoDescuento() {
		try {
			String socio = ((CampoTexto) getClientProperty("Username del socio")).getText().trim();
			controlador.compartirCodigoDescuento(socio);
			mostrarExito("Código compartido", "Tu código de descuento fue compartido.\nSocio: " + socio);
		} catch (ClubSenecaException e) {
			mostrarError(e);
		}
	}

	public void mostrarSolicitarCambioTurno() {
		titulo = "Solicitar cambio de turno";
		Tarjeta formulario = new Tarjeta("Turno nuevo");
		mostrarFormulario("Indica el nuevo turno para la fecha", formulario);
		crearCampo("Fecha (yyyy-MM-dd)");
		formulario.add(new JLabel("Horas del turno nuevo (0-23)"));
		SelectorHoras horas = new SelectorHoras();
		putClientProperty("Horas del turno nuevo (0-23)", horas);
		formulario.add(horas);
		JPanel botones = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 4));
		botones.setOpaque(false);
		botones.add(new BotonSecundario("Limpiar", e -> limpiar()));
		botones.add(Box.createHorizontalStrut(10));
		botones.add(new BotonPrincipal("Enviar solicitud", e -> ejecutarSolicitarCambioTurno()));
		formulario.add(botones);
	}

	private void ejecutarSolicitarCambioTurno() {
		try {
			controlador.solicitarCambioTurno(leerFecha((CampoTexto) getClientProperty("Fecha (yyyy-MM-dd)")),
					((SelectorHoras) getClientProperty("Horas del turno nuevo (0-23)")).getHorario());
			mostrarExito("Solicitud enviada", "Tu solicitud de cambio de turno quedó pendiente de aprobación.");
		} catch (ClubSenecaException e) {
			mostrarError(e);
		} catch (NumberFormatException | DateTimeException e) {
			mostrarErrorFormato(e.getMessage());
		}
	}

	public void mostrarSugerirArticulo() {
		titulo = "Sugerir artículo";
		Tarjeta formulario = new Tarjeta("Artículo sugerido");
		mostrarFormulario("Propón un artículo nuevo para la tienda o la cafetería", formulario);
		formulario.add(new JLabel("Tienda o Cafeteria"));
		GrupoRadio tienda = new GrupoRadio(new String[] { "Tienda", "Cafeteria" });
		putClientProperty("Tienda o Cafeteria", tienda);
		formulario.add(tienda);
		crearCampo("Nombre");
		crearCampo("Precio");
		crearCampo("Categoría (tienda)");
		formulario.add(new JLabel("Bebida o Snack (cafetería)"));
		GrupoRadio clase = new GrupoRadio(new String[] { "Bebida", "Snack" });
		putClientProperty("Bebida o Snack", clase);
		formulario.add(clase);
		formulario.add(new JLabel("¿Es caliente? (bebida)"));
		GrupoRadio caliente = new GrupoRadio(new String[] { "No", "Sí" });
		putClientProperty("¿Es caliente?", caliente);
		formulario.add(caliente);
		crearCampo("Alérgenos (snack, separados por coma)");
		JPanel botones = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 4));
		botones.setOpaque(false);
		botones.add(new BotonSecundario("Limpiar", e -> limpiar()));
		botones.add(Box.createHorizontalStrut(10));
		botones.add(new BotonPrincipal("Sugerir", e -> ejecutarSugerirArticulo()));
		formulario.add(botones);
	}

	private void ejecutarSugerirArticulo() {
		try {
			String tienda = ((GrupoRadio) getClientProperty("Tienda o Cafeteria")).getSeleccion();
			String nombre = ((CampoTexto) getClientProperty("Nombre")).getText().trim();
			float precio = leerDecimal((CampoTexto) getClientProperty("Precio"));
			Articulo articulo;
			if (tienda.equals("Tienda")) {
				articulo = new ArticuloTienda(nombre, precio, ((CampoTexto) getClientProperty("Categoría (tienda)")).getText().trim());
			} else if (((GrupoRadio) getClientProperty("Bebida o Snack")).getSeleccion().equals("Bebida")) {
				articulo = new Bebida(nombre, precio, ((GrupoRadio) getClientProperty("¿Es caliente?")).getSeleccion().equals("Sí"));
			} else {
				articulo = new Snack(nombre, precio, leerLista((CampoTexto) getClientProperty("Alérgenos (snack, separados por coma)")));
			}
			controlador.sugerirArticulo(tienda, articulo);
			mostrarExito("Sugerencia enviada", "Tu sugerencia quedó pendiente de revisión.\nArtículo: " + nombre);
		} catch (ClubSenecaException e) {
			mostrarError(e);
		} catch (NumberFormatException | DateTimeException e) {
			mostrarErrorFormato(e.getMessage());
		}
	}
}
