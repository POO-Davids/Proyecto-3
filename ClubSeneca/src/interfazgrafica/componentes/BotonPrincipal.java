package interfazgrafica.componentes;

import java.awt.Color;
import java.awt.event.ActionListener;

public class BotonPrincipal extends BotonRedondeado {

	public BotonPrincipal(String texto, ActionListener accion) {
		super(texto, accion);
		fondo = Colores.BOTON_PRINCIPAL;
		borde = Colores.BOTON_PRINCIPAL;
		colorTexto = Color.WHITE;
		setForeground(colorTexto);
	}
}
