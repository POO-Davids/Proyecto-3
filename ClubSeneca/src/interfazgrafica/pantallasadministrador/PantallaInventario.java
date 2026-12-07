package interfazgrafica.pantallasadministrador;

import java.awt.FlowLayout;
import java.time.DateTimeException;

import javax.swing.Box;
import javax.swing.JLabel;
import javax.swing.JPanel;

import controladores.ControladorAdministrador;
import excepciones.ClubSenecaException;
import interfazgrafica.componentes.BotonPrincipal;
import interfazgrafica.componentes.BotonSecundario;
import interfazgrafica.componentes.CampoTexto;
import interfazgrafica.componentes.GrupoRadio;
import interfazgrafica.componentes.Tarjeta;
import interfazgrafica.paneles.PanelAdministrador;
import tiendas.Articulo;
import tiendas.ArticuloTienda;
import tiendas.Bebida;
import tiendas.Snack;

public class PantallaInventario extends PantallaAdministrador {

	public PantallaInventario(PanelAdministrador panel, ControladorAdministrador controlador) {
		super(panel, controlador, "Inventario");
		putClientProperty("Consultar inventario", (Runnable) this::mostrarConsultarInventario);
		putClientProperty("Mover artículo", (Runnable) this::mostrarMoverArticulo);
		putClientProperty("Abastecer", (Runnable) this::mostrarAbastecer);
		putClientProperty("Agregar artículo", (Runnable) this::mostrarAgregarArticulo);
	}

	public void mostrarConsultarInventario() {
		titulo = "Consultar inventario";
		Tarjeta formulario = new Tarjeta("Artículos");
		mostrarFormulario("Unidades por artículo y ubicación", formulario);
		JPanel botones = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 4));
		botones.setOpaque(false);
		botones.add(new BotonPrincipal("Consultar", e -> ejecutarConsultarInventario()));
		formulario.add(botones);
	}

	private void ejecutarConsultarInventario() {
		mostrarResultado("Inventario", controlador.consultarInventario());
	}

	public void mostrarMoverArticulo() {
		titulo = "Mover artículo";
		Tarjeta formulario = new Tarjeta("Movimiento");
		mostrarFormulario("Traslada unidades entre ubicaciones", formulario);
		crearCampo("Artículo");
		crearCampo("Origen");
		crearCampo("Destino");
		crearCampo("Cantidad");
		JPanel botones = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 4));
		botones.setOpaque(false);
		botones.add(new BotonSecundario("Limpiar", e -> limpiar()));
		botones.add(Box.createHorizontalStrut(10));
		botones.add(new BotonPrincipal("Mover", e -> ejecutarMoverArticulo()));
		formulario.add(botones);
	}

	private void ejecutarMoverArticulo() {
		try {
			String articulo = ((CampoTexto) getClientProperty("Artículo")).getText().trim();
			int cantidad = leerEntero((CampoTexto) getClientProperty("Cantidad"));
			controlador.moverArticulo(articulo, ((CampoTexto) getClientProperty("Origen")).getText().trim(),
					((CampoTexto) getClientProperty("Destino")).getText().trim(), cantidad);
			mostrarExito("Artículo movido", "Las unidades fueron trasladadas.\nArtículo: " + articulo + "\nCantidad: " + cantidad);
		} catch (ClubSenecaException e) {
			mostrarError(e);
		} catch (NumberFormatException | DateTimeException e) {
			mostrarErrorFormato(e.getMessage());
		}
	}

	public void mostrarAbastecer() {
		titulo = "Abastecer";
		Tarjeta formulario = new Tarjeta("Abastecimiento");
		mostrarFormulario("Agrega unidades a un artículo", formulario);
		formulario.add(new JLabel("Tienda o Cafeteria"));
		GrupoRadio tienda = new GrupoRadio(new String[] { "Tienda", "Cafeteria" });
		putClientProperty("Tienda o Cafeteria", tienda);
		formulario.add(tienda);
		crearCampo("Artículo");
		crearCampo("Cantidad");
		JPanel botones = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 4));
		botones.setOpaque(false);
		botones.add(new BotonSecundario("Limpiar", e -> limpiar()));
		botones.add(Box.createHorizontalStrut(10));
		botones.add(new BotonPrincipal("Abastecer", e -> ejecutarAbastecer()));
		formulario.add(botones);
	}

	private void ejecutarAbastecer() {
		try {
			String articulo = ((CampoTexto) getClientProperty("Artículo")).getText().trim();
			int cantidad = leerEntero((CampoTexto) getClientProperty("Cantidad"));
			controlador.abastecer(((GrupoRadio) getClientProperty("Tienda o Cafeteria")).getSeleccion(), articulo, cantidad);
			mostrarExito("Artículo abastecido", "Se agregaron las unidades.\nArtículo: " + articulo + "\nCantidad: " + cantidad);
		} catch (ClubSenecaException e) {
			mostrarError(e);
		} catch (NumberFormatException | DateTimeException e) {
			mostrarErrorFormato(e.getMessage());
		}
	}

	public void mostrarAgregarArticulo() {
		titulo = "Agregar artículo";
		Tarjeta formulario = new Tarjeta("Artículo");
		mostrarFormulario("Registra un artículo nuevo", formulario);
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
		botones.add(new BotonPrincipal("Agregar", e -> ejecutarAgregarArticulo()));
		formulario.add(botones);
	}

	private void ejecutarAgregarArticulo() {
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
			controlador.agregarArticulo(tienda, articulo);
			mostrarExito("Artículo agregado", "Artículo agregado con disponibilidad 0; use Abastecer para agregar unidades\nArtículo: " + nombre);
		} catch (ClubSenecaException e) {
			mostrarError(e);
		} catch (NumberFormatException | DateTimeException e) {
			mostrarErrorFormato(e.getMessage());
		}
	}

	@Override
	protected String[] getOpciones() {
		return new String[] { "Consultar inventario", "Mover artículo", "Abastecer", "Agregar artículo" };
	}
}
