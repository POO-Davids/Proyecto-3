package interfazgrafica.paneles;

import java.awt.Component;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import controladores.ControladorRol;
import interfazgrafica.componentes.Colores;
import interfazgrafica.componentes.Fuentes;
import interfazgrafica.componentes.TarjetaOpcion;
import interfazgrafica.pantallas.Pantalla;
import interfazgrafica.principal.VentanaPrincipal;

public abstract class PanelRol extends JPanel {

	private String tituloMenu;
	protected VentanaPrincipal ventana;
	protected ControladorRol controlador;
	private List<TarjetaOpcion> opcionesInicio;

	public PanelRol(VentanaPrincipal ventana, ControladorRol controlador, String tituloMenu) {
		this.ventana = ventana;
		this.controlador = controlador;
		this.tituloMenu = tituloMenu;
		opcionesInicio = new ArrayList<>();
		putClientProperty("controlador", controlador);
		putClientProperty("tituloMenu", this.tituloMenu);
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
		crearOpciones();
	}

	protected abstract void crearOpciones();

	protected void agregarOpcion(String nombre, String descripcion, Pantalla pantalla) {
		TarjetaOpcion tarjeta = new TarjetaOpcion(nombre, descripcion, () -> abrirOpcion(nombre));
		tarjeta.setName(nombre);
		tarjeta.putClientProperty("pantalla", pantalla);
		pantalla.putClientProperty("descripcion:" + nombre, descripcion);
		opcionesInicio.add(tarjeta);
	}

	public String[] getOpcionesMenu() {
		String[] opciones = new String[opcionesInicio.size() + 1];
		opciones[0] = "Inicio";
		for (int i = 0; i < opcionesInicio.size(); i++) {
			opciones[i + 1] = opcionesInicio.get(i).getName();
		}
		return opciones;
	}

	public void mostrarInicio() {
		removeAll();
		boolean administrador = "Administrador".equals(controlador.getRol());
		Object usuario = getClientProperty("usuario");
		String nombre = usuario == null ? "" : usuario.toString();
		JLabel bienvenida = new JLabel(administrador ? "¡Bienvenido, administrador!" : "¡Bienvenido!");
		bienvenida.setFont(administrador ? Fuentes.TITULO.deriveFont(Font.BOLD) : Fuentes.TITULO);
		bienvenida.setForeground(Colores.TEXTO);
		JLabel etiquetaUsuario = new JLabel((administrador ? "Usuario: " : "Usuario ") + nombre);
		etiquetaUsuario.setFont(Fuentes.SUBTITULO);
		etiquetaUsuario.setForeground(Colores.TEXTO_SECUNDARIO);
		JLabel pregunta = new JLabel(administrador ? "¿Qué deseas gestionar hoy?" : "¿Qué deseas hacer hoy?");
		pregunta.setFont(new Font(Font.SANS_SERIF, administrador ? Font.BOLD : Font.PLAIN, 13));
		pregunta.setForeground(Colores.TEXTO);
		pregunta.setBorder(new EmptyBorder(8, 0, 2, 0));
		add(bienvenida);
		add(etiquetaUsuario);
		add(pregunta);
		JPanel rejilla = new JPanel(new GridLayout(0, 2, 14, 14));
		rejilla.setOpaque(false);
		for (TarjetaOpcion tarjeta : opcionesInicio) {
			rejilla.add(tarjeta);
		}
		add(rejilla);
		revalidate();
		repaint();
	}

	public void abrirOpcion(String nombre) {
		if ("Inicio".equals(nombre)) {
			mostrarInicio();
			ventana.mostrarPantalla("Inicio", this);
			return;
		}
		for (TarjetaOpcion tarjeta : opcionesInicio) {
			if (nombre.equals(tarjeta.getName())) {
				Pantalla pantalla = (Pantalla) tarjeta.getClientProperty("pantalla");
				pantalla.limpiar();
				((Runnable) pantalla.getClientProperty(nombre)).run();
				ventana.mostrarPantalla(nombre, pantalla);
				return;
			}
		}
	}

	public void cerrarSesion() {
		ventana.cerrarSesion();
	}
}
