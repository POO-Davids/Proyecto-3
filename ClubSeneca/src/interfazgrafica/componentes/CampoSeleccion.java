package interfazgrafica.componentes;

import java.awt.Color;
import java.awt.Font;

import javax.swing.JComboBox;

public class CampoSeleccion extends JComboBox<String> {

	public CampoSeleccion(String[] opciones) {
		super(opciones);
		setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 11));
		setBackground(new Color(0xF8FAFC));
		setForeground(Colores.TEXTO);
	}

	public String getSeleccion() {
		Object seleccion = getSelectedItem();
		return seleccion == null ? "" : seleccion.toString();
	}
}
