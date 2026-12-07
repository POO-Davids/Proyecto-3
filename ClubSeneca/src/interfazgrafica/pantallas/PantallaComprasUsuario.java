package interfazgrafica.pantallas;

import java.awt.FlowLayout;
import java.time.DateTimeException;

import javax.swing.Box;
import javax.swing.JLabel;
import javax.swing.JPanel;

import controladores.ControladorUsuario;
import excepciones.ClubSenecaException;
import interfazgrafica.componentes.BotonPrincipal;
import interfazgrafica.componentes.BotonSecundario;
import interfazgrafica.componentes.CajaAviso;
import interfazgrafica.componentes.CampoTexto;
import interfazgrafica.componentes.GrupoRadio;
import interfazgrafica.componentes.Tarjeta;
import interfazgrafica.componentes.TarjetaResumen;
import interfazgrafica.paneles.PanelRol;

public class PantallaComprasUsuario extends Pantalla {

	private ControladorUsuario controlador;

	public PantallaComprasUsuario(PanelRol panel, ControladorUsuario controlador) {
		super(panel, "Compras");
		this.controlador = controlador;
	}

	public void mostrarComprar() {
		titulo = "Comprar en la tienda o cafetería";
		Tarjeta formulario = new Tarjeta("Datos de la compra");
		mostrarFormulario("Registra tu compra y redime tus beneficios", formulario);
		formulario.add(new JLabel("Tienda o Cafeteria"));
		GrupoRadio tienda = new GrupoRadio(new String[] { "Tienda", "Cafeteria" });
		putClientProperty("Tienda o Cafeteria", tienda);
		formulario.add(tienda);
		crearCampo("Artículos (separados por coma)");
		crearCampo("Cantidades");
		crearCampo("Código de descuento (vacío si no tiene)");
		crearCampo("Propina (solo cafetería)");
		crearCampo("Puntos a redimir (0 si no)");
		crearCampo("Id del bono (vacío si no)");
		JPanel botones = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 4));
		botones.setOpaque(false);
		botones.add(new BotonSecundario("Limpiar", e -> limpiar()));
		botones.add(Box.createHorizontalStrut(10));
		botones.add(new BotonPrincipal("Comprar", e -> ejecutarComprar()));
		formulario.add(botones);
	}

	private void ejecutarComprar() {
		GrupoRadio grupo = (GrupoRadio) getClientProperty("Tienda o Cafeteria");
		CampoTexto campoArticulos = (CampoTexto) getClientProperty("Artículos (separados por coma)");
		CampoTexto campoCantidades = (CampoTexto) getClientProperty("Cantidades");
		CampoTexto campoCodigo = (CampoTexto) getClientProperty("Código de descuento (vacío si no tiene)");
		CampoTexto campoPropina = (CampoTexto) getClientProperty("Propina (solo cafetería)");
		CampoTexto campoPuntos = (CampoTexto) getClientProperty("Puntos a redimir (0 si no)");
		CampoTexto campoBono = (CampoTexto) getClientProperty("Id del bono (vacío si no)");
		try {
			String tienda = grupo.getSeleccion();
			String[] articulos = leerLista(campoArticulos);
			int[] cantidades = leerEnteros(campoCantidades);
			float puntos = campoPuntos.estaVacio() ? 0 : leerDecimal(campoPuntos);
			float propina = campoPropina.estaVacio() ? 0 : leerDecimal(campoPropina);
			String codigo = campoCodigo.getText().trim();
			String idBono = campoBono.getText().trim();
			String resumen = idBono.isEmpty() ? controlador.comprar(tienda, articulos, cantidades, codigo, propina, puntos)
					: controlador.comprar(tienda, articulos, cantidades, codigo, propina, puntos, idBono);
			mostrarExito("Compra registrada", "Tu compra fue registrada correctamente.\n" + resumen);
		} catch (ClubSenecaException e) {
			mostrarError(e);
		} catch (NumberFormatException | DateTimeException e) {
			mostrarErrorFormato(e.getMessage());
		}
	}

	public void mostrarCotizarCompraCafeteria() {
		titulo = "Cotizar compra en la cafetería";
		Tarjeta formulario = new Tarjeta("Artículos de la cafetería");
		mostrarFormulario("Calcula el total antes de comprar", formulario);
		crearCampo("Artículos");
		crearCampo("Cantidades");
		JPanel botones = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 4));
		botones.setOpaque(false);
		botones.add(new BotonSecundario("Limpiar", e -> limpiar()));
		botones.add(Box.createHorizontalStrut(10));
		botones.add(new BotonPrincipal("Cotizar", e -> ejecutarCotizarCompraCafeteria()));
		formulario.add(botones);
	}

	private void ejecutarCotizarCompraCafeteria() {
		CampoTexto campoArticulos = (CampoTexto) getClientProperty("Artículos");
		CampoTexto campoCantidades = (CampoTexto) getClientProperty("Cantidades");
		try {
			String[] articulos = leerLista(campoArticulos);
			String cotizacion = controlador.cotizarCompraCafeteria(articulos, leerEnteros(campoCantidades));
			String[] alergenos = controlador.consultarAlergenos(articulos);
			mostrarResultado("Cotización", cotizacion);
			CajaAviso aviso = new CajaAviso("Alérgenos: " + (alergenos.length == 0 ? "ninguno" : String.join(", ", alergenos)));
			JPanel contenedor = new JPanel(new java.awt.BorderLayout());
			contenedor.setOpaque(false);
			contenedor.putClientProperty("resultado", Boolean.TRUE);
			contenedor.add(aviso);
			add(contenedor);
			revalidate();
		} catch (ClubSenecaException e) {
			mostrarError(e);
		} catch (NumberFormatException | DateTimeException e) {
			mostrarErrorFormato(e.getMessage());
		}
	}

	public void mostrarConsultarAlergenos() {
		titulo = "Consultar alérgenos";
		Tarjeta formulario = new Tarjeta("Artículos de la cafetería");
		mostrarFormulario("Revisa los alérgenos de los artículos de la cafetería", formulario);
		crearCampo("Artículos (separados por coma)");
		CajaAviso aviso = new CajaAviso("");
		aviso.setVisible(false);
		putClientProperty("aviso", aviso);
		formulario.add(aviso);
		JPanel botones = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 4));
		botones.setOpaque(false);
		botones.add(new BotonSecundario("Limpiar", e -> {
			limpiar();
			aviso.setVisible(false);
		}));
		botones.add(Box.createHorizontalStrut(10));
		botones.add(new BotonPrincipal("Consultar", e -> ejecutarConsultarAlergenos()));
		formulario.add(botones);
	}

	private void ejecutarConsultarAlergenos() {
		CampoTexto campo = (CampoTexto) getClientProperty("Artículos (separados por coma)");
		CajaAviso aviso = (CajaAviso) getClientProperty("aviso");
		try {
			String[] alergenos = controlador.consultarAlergenos(leerLista(campo));
			aviso.setTexto("Alérgenos: " + (alergenos.length == 0 ? "ninguno" : String.join(", ", alergenos)));
			aviso.setVisible(true);
			revalidate();
		} catch (ClubSenecaException e) {
			mostrarError(e);
		}
	}

	public void mostrarConsumirBebida() {
		titulo = "Consumir bebida";
		Tarjeta formulario = new Tarjeta("Bebida");
		mostrarFormulario("Marca como consumida una bebida que ya compraste", formulario);
		crearCampo("Bebida");
		JPanel botones = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 4));
		botones.setOpaque(false);
		botones.add(new BotonSecundario("Limpiar", e -> limpiar()));
		botones.add(Box.createHorizontalStrut(10));
		botones.add(new BotonPrincipal("Consumir", e -> ejecutarConsumirBebida()));
		formulario.add(botones);
	}

	private void ejecutarConsumirBebida() {
		CampoTexto campo = (CampoTexto) getClientProperty("Bebida");
		try {
			String bebida = campo.getText().trim();
			controlador.consumirBebida(bebida);
			mostrarExito("Bebida consumida", "La bebida quedó marcada como consumida.\nBebida: " + bebida);
		} catch (ClubSenecaException e) {
			mostrarError(e);
		}
	}

	public void mostrarConsultarPuntosFidelidad() {
		titulo = "Consultar puntos de fidelidad";
		TarjetaResumen resumen = new TarjetaResumen();
		mostrarFormulario("Consulta tu saldo de puntos", resumen);
		resumen.agregarFila("Saldo de puntos", String.format("%.0f", controlador.consultarPuntosFidelidad()));
		resumen.setEstado("Vigente");
	}

	public void mostrarConsultarBonos() {
		titulo = "Consultar bonos";
		mostrarFormulario("Bonos de descuento ganados en torneos recreativos", null);
		String bonos = controlador.consultarBonos();
		if (bonos.equals("No tiene bonos")) {
			mostrarEstadoVacio("No tiene bonos", "Los bonos se ganan en los torneos recreativos.");
		} else {
			mostrarResultado("Mis bonos", "Bono | Torneo de origen | Porcentaje | Estado\n" + bonos.replace(" | torneo ", " | "));
		}
	}
}
