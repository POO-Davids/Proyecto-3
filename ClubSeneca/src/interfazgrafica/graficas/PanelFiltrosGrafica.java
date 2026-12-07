package interfazgrafica.graficas;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

import interfazgrafica.componentes.BotonPrincipal;
import interfazgrafica.componentes.BotonSecundario;
import interfazgrafica.componentes.CampoSeleccion;
import interfazgrafica.componentes.CampoTexto;
import interfazgrafica.componentes.Colores;
import interfazgrafica.componentes.Fuentes;
import interfazgrafica.componentes.Iconos;
import interfazgrafica.componentes.Tarjeta;

public class PanelFiltrosGrafica extends JPanel {

	private HashMap<String, CampoSeleccion> selecciones;
	private CampoTexto fechaInicio;
	private CampoTexto fechaFin;

	public PanelFiltrosGrafica() {
		super(new BorderLayout());
		setOpaque(false);
		selecciones = new HashMap<>();
		fechaInicio = new CampoTexto("AAAA-MM-DD");
		fechaInicio.setName("Fecha de inicio");
		fechaFin = new CampoTexto("AAAA-MM-DD");
		fechaFin.setName("Fecha de fin");
		for (CampoTexto fecha : new CampoTexto[] { fechaInicio, fechaFin }) {
			fecha.addActionListener(e -> {
				if (getClientProperty("alCambiar") instanceof Runnable accion) {
					accion.run();
				}
			});
		}
		putClientProperty("visibles", new String[0]);
	}

	public void setOpciones(String filtro, String[] opciones) {
		CampoSeleccion seleccion = selecciones.get(filtro);
		if (seleccion == null) {
			seleccion = new CampoSeleccion(new String[0]);
			seleccion.setName(filtro);
			seleccion.addActionListener(e -> {
				if (Boolean.TRUE.equals(getClientProperty("poblando"))) {
					return;
				}
				if (getClientProperty("alCambiar:" + filtro) instanceof Runnable propia) {
					propia.run();
				} else if (getClientProperty("alCambiar") instanceof Runnable accion) {
					accion.run();
				}
			});
			selecciones.put(filtro, seleccion);
		}
		String anterior = seleccion.getSeleccion();
		putClientProperty("poblando", Boolean.TRUE);
		seleccion.removeAllItems();
		for (String opcion : opciones) {
			seleccion.addItem(opcion);
		}
		if (Arrays.asList(opciones).contains(anterior)) {
			seleccion.setSelectedItem(anterior);
		} else if (opciones.length > 0) {
			seleccion.setSelectedIndex(0);
		}
		putClientProperty("poblando", Boolean.FALSE);
		if (getClientProperty("generar") instanceof JButton generar) {
			boolean habilitado = true;
			for (String visible : (String[]) getClientProperty("visibles")) {
				CampoSeleccion campo = selecciones.get(visible);
				if (campo != null && campo.getItemCount() == 0) {
					habilitado = false;
				}
			}
			generar.setEnabled(habilitado);
		}
	}

	public void mostrarSoloFiltros(String[] filtros) {
		removeAll();
		for (String filtro : selecciones.keySet()) {
			putClientProperty("alCambiar:" + filtro, null);
		}
		putClientProperty("visibles", filtros);
		Tarjeta tarjeta = new Tarjeta();
		JLabel encabezado = new JLabel("Filtros", Iconos.crear("filtro", 16, Colores.TEXTO), SwingConstants.LEFT);
		encabezado.putClientProperty("estilo", Boolean.TRUE);
		encabezado.setIconTextGap(8);
		encabezado.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
		encabezado.setForeground(Colores.TEXTO);
		encabezado.setBorder(new EmptyBorder(0, 0, 4, 0));
		tarjeta.add(encabezado);
		if (getClientProperty("variante") instanceof JPanel variante) {
			Object texto = getClientProperty("etiquetaVariante");
			tarjeta.add(new JLabel(texto == null ? "" : texto.toString()));
			tarjeta.add(variante);
		}
		JPanel rejilla = new JPanel(new GridBagLayout());
		rejilla.setOpaque(false);
		List<String> lista = Arrays.asList(filtros);
		int selects = 0;
		for (String filtro : filtros) {
			if (!filtro.equals("Fecha inicio") && !filtro.equals("Fecha fin")) {
				selects++;
			}
		}
		int columna = 0;
		int fila = 0;
		boolean primeraFecha = true;
		for (String filtro : filtros) {
			Component campo;
			String etiqueta;
			if (filtro.equals("Fecha inicio") || filtro.equals("Fecha fin")) {
				CampoTexto fecha = filtro.equals("Fecha inicio") ? fechaInicio : fechaFin;
				if (fecha.getText().isBlank()) {
					fecha.setText(filtro.equals("Fecha inicio") ? LocalDate.now().minusMonths(3).withDayOfMonth(1).toString()
							: LocalDate.now().toString());
				}
				campo = fecha;
				etiqueta = filtro.equals("Fecha inicio") ? "Fecha de inicio" : "Fecha de fin";
				if (primeraFecha && selects > 1 && columna > 0) {
					columna = 0;
					fila++;
				}
				primeraFecha = false;
			} else {
				if (!selecciones.containsKey(filtro)) {
					setOpciones(filtro, new String[0]);
				}
				campo = selecciones.get(filtro);
				etiqueta = filtro;
			}
			if (columna == 3) {
				columna = 0;
				fila++;
			}
			JPanel celda = new JPanel();
			celda.setOpaque(false);
			celda.setLayout(new BoxLayout(celda, BoxLayout.Y_AXIS));
			JLabel nombre = new JLabel(etiqueta);
			nombre.setFont(Fuentes.ETIQUETA);
			nombre.setForeground(new java.awt.Color(0x475569));
			nombre.setAlignmentX(Component.LEFT_ALIGNMENT);
			nombre.setBorder(new EmptyBorder(0, 2, 3, 0));
			((javax.swing.JComponent) campo).setAlignmentX(Component.LEFT_ALIGNMENT);
			campo.setPreferredSize(new Dimension(180, 28));
			campo.setMaximumSize(new Dimension(180, 28));
			celda.add(nombre);
			celda.add(campo);
			GridBagConstraints c = new GridBagConstraints();
			c.gridx = columna;
			c.gridy = fila;
			c.anchor = GridBagConstraints.NORTHWEST;
			c.insets = new Insets(0, 0, 8, 16);
			rejilla.add(celda, c);
			columna++;
		}
		GridBagConstraints relleno = new GridBagConstraints();
		relleno.gridx = 3;
		relleno.gridy = 0;
		relleno.weightx = 1;
		rejilla.add(Box.createHorizontalGlue(), relleno);
		tarjeta.add(rejilla);
		if (lista.contains("Fecha inicio") && !lista.contains("Fecha fin")) {
			JLabel ayuda = new JLabel();
			ayuda.putClientProperty("estilo", Boolean.TRUE);
			ayuda.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 10));
			ayuda.setForeground(Colores.TEXTO_SECUNDARIO);
			Runnable actualizarAyuda = () -> {
				try {
					LocalDate inicio = LocalDate.parse(fechaInicio.getText().trim());
					ayuda.setText("Rango de 5 días: " + inicio + " a " + inicio.plusDays(4) + " · valores sin impuestos");
				} catch (DateTimeParseException e) {
					ayuda.setText("Rango de 5 días: inicio a inicio + 4 · valores sin impuestos");
				}
			};
			actualizarAyuda.run();
			fechaInicio.getDocument().addDocumentListener(new DocumentListener() {
				@Override
				public void insertUpdate(DocumentEvent e) {
					actualizarAyuda.run();
				}

				@Override
				public void removeUpdate(DocumentEvent e) {
					actualizarAyuda.run();
				}

				@Override
				public void changedUpdate(DocumentEvent e) {
					actualizarAyuda.run();
				}
			});
			tarjeta.add(ayuda);
		}
		JPanel botones = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 4));
		botones.setOpaque(false);
		BotonPrincipal generar = new BotonPrincipal("Generar", e -> {
			if (getClientProperty("alCambiar") instanceof Runnable accion) {
				accion.run();
			}
		});
		botones.add(new BotonSecundario("Limpiar", e -> {
			putClientProperty("poblando", Boolean.TRUE);
			for (CampoSeleccion seleccion : selecciones.values()) {
				if (seleccion.getItemCount() > 0) {
					seleccion.setSelectedIndex(0);
				}
			}
			putClientProperty("poblando", Boolean.FALSE);
			fechaInicio.setText(LocalDate.now().minusMonths(3).withDayOfMonth(1).toString());
			fechaFin.setText(LocalDate.now().toString());
			if (getClientProperty("alLimpiar") instanceof Runnable accion) {
				accion.run();
			}
		}));
		botones.add(Box.createHorizontalStrut(10));
		botones.add(generar);
		putClientProperty("generar", generar);
		boolean habilitado = true;
		for (String filtro : filtros) {
			CampoSeleccion campo = selecciones.get(filtro);
			if (campo != null && campo.getItemCount() == 0) {
				habilitado = false;
			}
		}
		generar.setEnabled(habilitado);
		tarjeta.add(botones);
		add(tarjeta, BorderLayout.CENTER);
		revalidate();
		repaint();
	}

	public void setAlCambiar(Runnable accion) {
		putClientProperty("alCambiar", accion);
	}

	public void setAlCambiarFiltro(String filtro, Runnable accion) {
		putClientProperty("alCambiar:" + filtro, accion);
	}

	public String getFiltro(String filtro) {
		CampoSeleccion seleccion = selecciones.get(filtro);
		if (seleccion == null) {
			return "";
		}
		String texto = seleccion.getSeleccion();
		int separador = texto.indexOf(" · ");
		return separador >= 0 ? texto.substring(0, separador).trim() : texto.trim();
	}

	public LocalDate getFechaInicio() {
		try {
			return LocalDate.parse(fechaInicio.getText().trim());
		} catch (DateTimeParseException e) {
			throw new DateTimeParseException("La fecha de inicio debe tener el formato AAAA-MM-DD", e.getParsedString(),
					e.getErrorIndex());
		}
	}

	public LocalDate getFechaFin() {
		try {
			return LocalDate.parse(fechaFin.getText().trim());
		} catch (DateTimeParseException e) {
			throw new DateTimeParseException("La fecha de fin debe tener el formato AAAA-MM-DD", e.getParsedString(),
					e.getErrorIndex());
		}
	}
}
