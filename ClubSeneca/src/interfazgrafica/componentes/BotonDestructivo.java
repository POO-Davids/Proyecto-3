package interfazgrafica.componentes;

import java.awt.Color;
import java.awt.event.ActionListener;

public class BotonDestructivo extends BotonRedondeado {

	public BotonDestructivo(String texto, ActionListener accion) {
		super(texto, accion);
		fondo = Colores.DESTRUCTIVO;
		borde = Colores.DESTRUCTIVO;
		colorTexto = Color.WHITE;
		setForeground(colorTexto);
	}
}
