package interfazgrafica.pantallasadministrador;

import java.awt.FlowLayout;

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

public class PantallaSugerencias extends PantallaAdministrador {

	public PantallaSugerencias(PanelAdministrador panel, ControladorAdministrador controlador) {
		super(panel, controlador, "Sugerencias");
		putClientProperty("Resolver sugerencia (aceptar o denegar)", (Runnable) this::mostrarResolverSugerencia);
	}

	public void mostrarResolverSugerencia() {
		titulo = "Resolver sugerencia";
		Tarjeta formulario = new Tarjeta("Sugerencia");
		mostrarFormulario("Acepta o deniega un artículo sugerido por un empleado", formulario);
		formulario.add(new JLabel("Tienda o Cafeteria"));
		GrupoRadio tienda = new GrupoRadio(new String[] { "Tienda", "Cafeteria" });
		putClientProperty("Tienda o Cafeteria", tienda);
		formulario.add(tienda);
		crearCampo("Artículo sugerido");
		formulario.add(new JLabel("¿Aceptar la sugerencia?"));
		GrupoRadio decision = new GrupoRadio(new String[] { "Aceptar", "Denegar" });
		putClientProperty("¿Aceptar la sugerencia?", decision);
		formulario.add(decision);
		JPanel botones = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 4));
		botones.setOpaque(false);
		botones.add(new BotonSecundario("Limpiar", e -> limpiar()));
		botones.add(Box.createHorizontalStrut(10));
		botones.add(new BotonPrincipal("Resolver", e -> ejecutarResolverSugerencia()));
		formulario.add(botones);
	}

	private void ejecutarResolverSugerencia() {
		try {
			String articulo = ((CampoTexto) getClientProperty("Artículo sugerido")).getText().trim();
			boolean aceptada = ((GrupoRadio) getClientProperty("¿Aceptar la sugerencia?")).getSeleccion().equals("Aceptar");
			controlador.resolverSugerencia(((GrupoRadio) getClientProperty("Tienda o Cafeteria")).getSeleccion(), articulo, aceptada);
			mostrarExito(aceptada ? "Sugerencia aceptada" : "Sugerencia denegada", "La sugerencia fue resuelta.\nArtículo: " + articulo);
		} catch (ClubSenecaException e) {
			mostrarError(e);
		}
	}

	@Override
	protected String[] getOpciones() {
		return new String[] { "Resolver sugerencia (aceptar o denegar)" };
	}
}
