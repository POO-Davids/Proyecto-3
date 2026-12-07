package interfazgrafica.pantallas;

import java.awt.Component;
import java.awt.Container;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.Window;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.List;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JRadioButton;
import javax.swing.JTextArea;
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;

import excepciones.ClubSenecaException;
import interfazgrafica.componentes.CampoSeleccion;
import interfazgrafica.componentes.CampoTexto;
import interfazgrafica.componentes.Colores;
import interfazgrafica.componentes.DialogoError;
import interfazgrafica.componentes.DialogoExito;
import interfazgrafica.componentes.EstadoVacio;
import interfazgrafica.componentes.Fuentes;
import interfazgrafica.componentes.GrupoRadio;
import interfazgrafica.componentes.SelectorHoras;
import interfazgrafica.componentes.TablaSimple;
import interfazgrafica.componentes.Tarjeta;
import interfazgrafica.paneles.PanelRol;

public abstract class Pantalla extends JPanel {

	protected String titulo;
	private PanelRol panel;
	private List<Tarjeta> formulario;

	public Pantalla(PanelRol panel, String titulo) {
		this.panel = panel;
		this.titulo = titulo;
		formulario = new ArrayList<>();
		setBackground(Colores.FONDO);
		setBorder(new EmptyBorder(16, 22, 22, 22));
		setLayout(new GridBagLayout() {
			@Override
			public void addLayoutComponent(Component componente, Object restricciones) {
				GridBagConstraints c = new GridBagConstraints();
				c.gridx = 0;
				c.gridy = GridBagConstraints.RELATIVE;
				c.weightx = 1;
				c.fill = GridBagConstraints.HORIZONTAL;
				c.anchor = GridBagConstraints.NORTHWEST;
				c.insets = new Insets(0, 0, 10, 0);
				super.addLayoutComponent(componente, restricciones instanceof GridBagConstraints ? restricciones : c);
			}
		});
	}

	protected void mostrarFormulario(String subtitulo, Tarjeta formulario) {
		removeAll();
		this.formulario.clear();
		JLabel etiquetaTitulo = new JLabel(titulo);
		etiquetaTitulo.setFont(Fuentes.TITULO);
		etiquetaTitulo.setForeground(Colores.TEXTO);
		add(etiquetaTitulo);
		JLabel etiquetaSubtitulo = new JLabel(subtitulo == null ? "" : subtitulo);
		etiquetaSubtitulo.setFont(Fuentes.SUBTITULO);
		etiquetaSubtitulo.setForeground(Colores.TEXTO_SECUNDARIO);
		etiquetaSubtitulo.setBorder(new EmptyBorder(0, 0, 2, 0));
		add(etiquetaSubtitulo);
		if (formulario != null) {
			this.formulario.add(formulario);
			add(formulario);
		}
		revalidate();
		repaint();
	}

	protected CampoTexto crearCampo(String etiqueta) {
		CampoTexto campo = new CampoTexto("");
		campo.setName(etiqueta);
		if (!formulario.isEmpty()) {
			Tarjeta actual = formulario.get(formulario.size() - 1);
			actual.add(new JLabel(etiqueta));
			actual.add(campo);
		}
		putClientProperty(etiqueta, campo);
		return campo;
	}

	protected CampoSeleccion crearSeleccion(String etiqueta, String[] opciones) {
		CampoSeleccion seleccion = new CampoSeleccion(opciones);
		seleccion.setName(etiqueta);
		if (!formulario.isEmpty()) {
			Tarjeta actual = formulario.get(formulario.size() - 1);
			actual.add(new JLabel(etiqueta));
			actual.add(seleccion);
		}
		putClientProperty(etiqueta, seleccion);
		return seleccion;
	}

	protected int leerEntero(CampoTexto campo) {
		try {
			return Integer.parseInt(campo.getText().trim());
		} catch (NumberFormatException e) {
			throw new NumberFormatException("El campo «" + campo.getName() + "» debe ser un número entero");
		}
	}

	protected float leerDecimal(CampoTexto campo) {
		try {
			return Float.parseFloat(campo.getText().trim().replace(',', '.'));
		} catch (NumberFormatException e) {
			throw new NumberFormatException("El campo «" + campo.getName() + "» debe ser un número");
		}
	}

	protected LocalDate leerFecha(CampoTexto campo) {
		try {
			return LocalDate.parse(campo.getText().trim());
		} catch (DateTimeParseException e) {
			throw new DateTimeParseException("El campo «" + campo.getName() + "» debe ser una fecha con el formato yyyy-MM-dd",
					e.getParsedString(), e.getErrorIndex());
		}
	}

	protected int[] leerEnteros(CampoTexto campo) {
		try {
			List<Integer> valores = new ArrayList<>();
			for (String parte : leerLista(campo)) {
				if (parte.contains("-")) {
					String[] rango = parte.split("-");
					for (int v = Integer.parseInt(rango[0].trim()); v <= Integer.parseInt(rango[1].trim()); v++) {
						valores.add(v);
					}
				} else {
					valores.add(Integer.parseInt(parte));
				}
			}
			return valores.stream().mapToInt(Integer::intValue).toArray();
		} catch (NumberFormatException | ArrayIndexOutOfBoundsException e) {
			throw new NumberFormatException("El campo «" + campo.getName() + "» debe tener números o rangos, por ejemplo 8-11,14");
		}
	}

	protected String[] leerLista(CampoTexto campo) {
		String texto = campo.getText().trim();
		if (texto.isEmpty()) {
			return new String[0];
		}
		return Arrays.stream(texto.split(",")).map(String::trim).filter(s -> !s.isEmpty()).toArray(String[]::new);
	}

	protected void mostrarExito(String titulo, String mensaje) {
		Window ventana = SwingUtilities.getWindowAncestor(this);
		String[] lineas = mensaje.split("\n");
		new DialogoExito(ventana instanceof JFrame marco ? marco : null, titulo, lineas[0], Arrays.copyOfRange(lineas, 1, lineas.length))
				.mostrar();
		limpiar();
	}

	protected void mostrarError(ClubSenecaException error) {
		Window ventana = SwingUtilities.getWindowAncestor(this);
		new DialogoError(ventana instanceof JFrame marco ? marco : null, "Error", error.getMessage()).mostrar();
	}

	protected void mostrarErrorFormato(String mensaje) {
		Window ventana = SwingUtilities.getWindowAncestor(this);
		new DialogoError(ventana instanceof JFrame marco ? marco : null, "Error", mensaje).mostrar();
	}

	protected void mostrarResultado(String titulo, String texto) {
		for (Component componente : getComponents()) {
			if (componente instanceof JPanel resultado && Boolean.TRUE.equals(resultado.getClientProperty("resultado"))
					|| componente instanceof JLabel etiqueta && Boolean.TRUE.equals(etiqueta.getClientProperty("resultado"))) {
				remove(componente);
			}
		}
		JLabel etiquetaTitulo = new JLabel(titulo);
		etiquetaTitulo.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
		etiquetaTitulo.setForeground(Colores.TEXTO);
		etiquetaTitulo.putClientProperty("resultado", Boolean.TRUE);
		add(etiquetaTitulo);
		Tarjeta tarjeta = new Tarjeta();
		tarjeta.putClientProperty("resultado", Boolean.TRUE);
		String[] lineas = texto.split("\n");
		int columnas = lineas[0].split(" \\| ").length;
		boolean tabular = lineas.length > 1 && columnas > 1;
		for (String linea : lineas) {
			tabular = tabular && (linea.isBlank() || linea.split(" \\| ").length == columnas);
		}
		if (tabular) {
			TablaSimple tabla = new TablaSimple(lineas[0].split(" \\| "));
			List<String[]> filas = new ArrayList<>();
			for (int i = 1; i < lineas.length; i++) {
				if (!lineas[i].isBlank()) {
					filas.add(lineas[i].split(" \\| "));
				}
			}
			tabla.setFilas(filas);
			tarjeta.add(tabla);
		} else {
			JTextArea area = new JTextArea(texto);
			area.setEditable(false);
			area.setLineWrap(true);
			area.setWrapStyleWord(true);
			area.setColumns(30);
			area.setOpaque(false);
			area.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 11));
			area.setForeground(Colores.TEXTO);
			tarjeta.add(area);
		}
		add(tarjeta);
		revalidate();
		repaint();
	}

	protected void mostrarEstadoVacio(String titulo, String texto) {
		for (Component componente : getComponents()) {
			if (componente instanceof JPanel resultado && Boolean.TRUE.equals(resultado.getClientProperty("resultado"))
					|| componente instanceof JLabel etiqueta && Boolean.TRUE.equals(etiqueta.getClientProperty("resultado"))) {
				remove(componente);
			}
		}
		Tarjeta tarjeta = new Tarjeta();
		tarjeta.putClientProperty("resultado", Boolean.TRUE);
		tarjeta.add(new EstadoVacio(titulo, texto));
		add(tarjeta);
		revalidate();
		repaint();
	}

	public void limpiar() {
		Deque<Component> pendientes = new ArrayDeque<>(Arrays.asList(getComponents()));
		while (!pendientes.isEmpty()) {
			Component componente = pendientes.pop();
			if (componente instanceof CampoTexto campo) {
				campo.setText("");
			} else if (componente instanceof JPasswordField clave) {
				clave.setText("");
			} else if (componente instanceof CampoSeleccion seleccion) {
				if (seleccion.getItemCount() > 0) {
					seleccion.setSelectedIndex(0);
				}
			} else if (componente instanceof GrupoRadio grupo) {
				if (grupo.getComponentCount() > 0) {
					((JRadioButton) grupo.getComponent(0)).setSelected(true);
				}
			} else if (componente instanceof SelectorHoras horas) {
				horas.limpiar();
			} else if (componente instanceof Container contenedor) {
				pendientes.addAll(Arrays.asList(contenedor.getComponents()));
			}
			if (componente instanceof JPanel resultado && Boolean.TRUE.equals(resultado.getClientProperty("resultado"))
					|| componente instanceof JLabel etiqueta && Boolean.TRUE.equals(etiqueta.getClientProperty("resultado"))) {
				if (componente.getParent() == this) {
					remove(componente);
				}
			}
		}
		revalidate();
		repaint();
	}
}
