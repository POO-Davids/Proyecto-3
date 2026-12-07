package interfazgrafica.componentes;

import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Insets;

import javax.swing.BorderFactory;
import javax.swing.JPanel;
import javax.swing.JToggleButton;

public class SelectorHoras extends JPanel {

	private JToggleButton[] horas;

	{
		setOpaque(false);
		setLayout(new GridLayout(2, 12, 4, 4));
		horas = new JToggleButton[24];
		for (int h = 0; h < 24; h++) {
			JToggleButton hora = new JToggleButton(String.valueOf(h));
			hora.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 10));
			hora.setMargin(new Insets(2, 2, 2, 2));
			hora.setFocusPainted(false);
			hora.setContentAreaFilled(false);
			hora.setOpaque(true);
			hora.setBackground(Color.WHITE);
			hora.setForeground(Colores.TEXTO);
			hora.setBorder(BorderFactory.createLineBorder(new Color(0xD0D8E4)));
			hora.addItemListener(e -> {
				hora.setBackground(hora.isSelected() ? Colores.BOTON_PRINCIPAL : Color.WHITE);
				hora.setForeground(hora.isSelected() ? Color.WHITE : Colores.TEXTO);
			});
			horas[h] = hora;
			add(hora);
		}
	}

	public Boolean[] getHorario() {
		Boolean[] horario = new Boolean[24];
		for (int h = 0; h < 24; h++) {
			horario[h] = horas[h].isSelected();
		}
		return horario;
	}

	public void setHorario(Boolean[] horario) {
		for (int h = 0; h < 24; h++) {
			horas[h].setSelected(horario != null && h < horario.length && Boolean.TRUE.equals(horario[h]));
		}
	}

	public void limpiar() {
		setHorario(null);
	}
}
