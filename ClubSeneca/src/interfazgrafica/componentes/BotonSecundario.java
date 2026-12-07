package interfazgrafica.componentes;

import java.awt.Color;
import java.awt.event.ActionListener;

public class BotonSecundario extends BotonRedondeado {

	public BotonSecundario(String texto, ActionListener accion) {
		super(texto, accion);
		fondo = new Color(0xF1F5F9);
		borde = new Color(0x64748B);
		colorTexto = new Color(0x475569);
		setForeground(colorTexto);
	}
}
