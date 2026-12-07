package interfazgrafica.paneles;

import controladores.ControladorUsuario;
import interfazgrafica.pantallas.PantallaComprasUsuario;
import interfazgrafica.principal.VentanaPrincipal;

public class PanelUsuario extends PanelParticipante {

	private PantallaComprasUsuario compras;

	public PanelUsuario(VentanaPrincipal ventana, ControladorUsuario controlador) {
		super(ventana, controlador);
	}

	@Override
	protected void crearOpciones() {
		super.crearOpciones();
		compras = new PantallaComprasUsuario(this, (ControladorUsuario) controlador);
		compras.putClientProperty("Comprar tienda/café", (Runnable) compras::mostrarComprar);
		agregarOpcion("Comprar tienda/café", "Registra tu compra y redime tus beneficios", compras);
		compras.putClientProperty("Cotizar cafetería", (Runnable) compras::mostrarCotizarCompraCafeteria);
		agregarOpcion("Cotizar cafetería", "Calcula el total antes de comprar", compras);
		compras.putClientProperty("Consultar alérgenos", (Runnable) compras::mostrarConsultarAlergenos);
		agregarOpcion("Consultar alérgenos", "Revisa los alérgenos de los artículos de la cafetería", compras);
		compras.putClientProperty("Consumir bebida", (Runnable) compras::mostrarConsumirBebida);
		agregarOpcion("Consumir bebida", "Marca como consumida una bebida que ya compraste", compras);
		compras.putClientProperty("Puntos de fidelidad", (Runnable) compras::mostrarConsultarPuntosFidelidad);
		agregarOpcion("Puntos de fidelidad", "Consulta tu saldo de puntos", compras);
		compras.putClientProperty("Consultar bonos", (Runnable) compras::mostrarConsultarBonos);
		agregarOpcion("Consultar bonos", "Bonos de descuento ganados en torneos recreativos", compras);
	}
}
