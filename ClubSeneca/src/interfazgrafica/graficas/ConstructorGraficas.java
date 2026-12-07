package interfazgrafica.graficas;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.Paint;
import java.awt.Rectangle;
import java.awt.geom.Ellipse2D;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.axis.CategoryAxis;
import org.jfree.chart.axis.NumberAxis;
import org.jfree.chart.block.BlockBorder;
import org.jfree.chart.labels.StandardCategoryItemLabelGenerator;
import org.jfree.chart.labels.StandardPieSectionLabelGenerator;
import org.jfree.chart.plot.CategoryPlot;
import org.jfree.chart.plot.PiePlot;
import org.jfree.chart.renderer.category.BarRenderer;
import org.jfree.chart.renderer.category.CategoryItemRenderer;
import org.jfree.chart.renderer.category.LineAndShapeRenderer;
import org.jfree.chart.renderer.category.StandardBarPainter;
import org.jfree.chart.title.LegendTitle;
import org.jfree.chart.ui.RectangleInsets;
import org.jfree.data.category.CategoryDataset;
import org.jfree.data.category.DefaultCategoryDataset;
import org.jfree.data.general.DefaultPieDataset;
import org.jfree.data.general.PieDataset;

import graficas.DatosGrafica;

public class ConstructorGraficas {

	public JFreeChart crearPastel(DatosGrafica datos) {
		String titulo = datos.getTitulo();
		List<String> categorias = datos.getCategorias();
		LinkedHashMap<String, List<Double>> series = datos.getSeries();
		DefaultPieDataset<String> dataset = new DefaultPieDataset<>();
		List<Double> valores = series.isEmpty() ? List.of() : series.values().iterator().next();
		for (int i = 0; i < categorias.size(); i++) {
			dataset.setValue(categorias.get(i), i < valores.size() ? valores.get(i) : 0);
		}
		JFreeChart grafica = ChartFactory.createPieChart(titulo, dataset, true, true, false);
		aplicarEstilo(grafica);
		return grafica;
	}

	public JFreeChart crearBarras(DatosGrafica datos) {
		String titulo = datos.getTitulo();
		String ejeX = datos.getEtiquetaEjeX();
		String ejeY = datos.getEtiquetaEjeY();
		List<String> categorias = datos.getCategorias();
		LinkedHashMap<String, List<Double>> series = datos.getSeries();
		DefaultCategoryDataset dataset = new DefaultCategoryDataset();
		for (String serie : series.keySet()) {
			List<Double> valores = series.get(serie);
			for (int i = 0; i < categorias.size() && i < valores.size(); i++) {
				dataset.addValue(valores.get(i), serie, categorias.get(i));
			}
		}
		JFreeChart grafica = ChartFactory.createBarChart(titulo, ejeX, ejeY, dataset);
		aplicarEstilo(grafica);
		return grafica;
	}

	public JFreeChart crearLineas(DatosGrafica datos) {
		String titulo = datos.getTitulo();
		String ejeX = datos.getEtiquetaEjeX();
		String ejeY = datos.getEtiquetaEjeY();
		List<String> categorias = datos.getCategorias();
		LinkedHashMap<String, List<Double>> series = datos.getSeries();
		DefaultCategoryDataset dataset = new DefaultCategoryDataset();
		for (String serie : series.keySet()) {
			List<Double> valores = series.get(serie);
			for (int i = 0; i < categorias.size() && i < valores.size(); i++) {
				dataset.addValue(valores.get(i), serie, categorias.get(i));
			}
		}
		JFreeChart grafica = ChartFactory.createLineChart(titulo, ejeX, ejeY, dataset);
		aplicarEstilo(grafica);
		return grafica;
	}

	public JFreeChart crearBarrasAgrupadas(DatosGrafica datos) {
		String titulo = datos.getTitulo();
		String ejeX = datos.getEtiquetaEjeX();
		String ejeY = datos.getEtiquetaEjeY();
		List<String> categorias = datos.getCategorias();
		LinkedHashMap<String, List<Double>> series = datos.getSeries();
		DefaultCategoryDataset dataset = new DefaultCategoryDataset();
		for (String serie : series.keySet()) {
			List<Double> valores = series.get(serie);
			for (int i = 0; i < categorias.size() && i < valores.size(); i++) {
				dataset.addValue(valores.get(i), serie, categorias.get(i));
			}
		}
		JFreeChart grafica = ChartFactory.createBarChart(titulo, ejeX, ejeY, dataset);
		aplicarEstilo(grafica);
		return grafica;
	}

	private void aplicarEstilo(JFreeChart grafica) {
		Color fondo = new Color(0xFFFFFF);
		Color cuadricula = new Color(0xE2E8F0);
		Color ejes = new Color(0x94A3B8);
		Color texto = new Color(0x0F172A);
		Color etiquetasEjes = new Color(0x475569);
		Color marcas = new Color(0x64748B);
		Color azul = new Color(0x2563EB);
		Map<String, Color> colores = new HashMap<>();
		colores.put("Victorias", new Color(0x16A34A));
		colores.put("Mensualidades", new Color(0x16A34A));
		colores.put("Impacto neto", new Color(0x16A34A));
		colores.put("Derrotas", new Color(0xDC2626));
		colores.put("Empates", new Color(0x8A97AB));
		colores.put("Descuentos de bonos", new Color(0x8A97AB));
		colores.put("Tienda", azul);
		colores.put("Recaudo", azul);
		colores.put("Cafetería", new Color(0x7C3AED));
		colores.put("Asistencia (%)", new Color(0x7C3AED));
		colores.put("Premios en efectivo", new Color(0x7C3AED));
		NumberFormat miles = NumberFormat.getIntegerInstance(Locale.forLanguageTag("es-CO"));
		grafica.setBackgroundPaint(fondo);
		grafica.setAntiAlias(true);
		grafica.setPadding(new RectangleInsets(6, 6, 6, 6));
		if (grafica.getTitle() != null) {
			grafica.getTitle().setFont(new Font(Font.SANS_SERIF, Font.BOLD, 12));
			grafica.getTitle().setPaint(texto);
		}
		LegendTitle leyenda = grafica.getLegend();
		if (leyenda != null) {
			leyenda.setItemFont(new Font(Font.SANS_SERIF, Font.PLAIN, 10));
			leyenda.setItemPaint(texto);
			leyenda.setBackgroundPaint(fondo);
			leyenda.setFrame(BlockBorder.NONE);
		}
		if (grafica.getPlot() instanceof PiePlot<?> pastel) {
			pastel.setBackgroundPaint(fondo);
			pastel.setOutlineVisible(false);
			pastel.setShadowPaint(null);
			pastel.setIgnoreZeroValues(false);
			for (Object clave : pastel.getDataset().getKeys()) {
				pastel.setSectionPaint((Comparable<?>) clave, colores.getOrDefault(clave.toString(), azul));
			}
			pastel.setSectionOutlinesVisible(true);
			pastel.setDefaultSectionOutlinePaint(fondo);
			pastel.setDefaultSectionOutlineStroke(new BasicStroke(1.5f));
			pastel.setSimpleLabels(true);
			pastel.setLabelGenerator(new StandardPieSectionLabelGenerator("{2}") {
				@Override
				public String generateSectionLabel(PieDataset dataset, Comparable clave) {
					Number valor = dataset.getValue(clave);
					return valor == null || valor.doubleValue() == 0 ? null : super.generateSectionLabel(dataset, clave);
				}
			});
			pastel.setLabelFont(new Font(Font.SANS_SERIF, Font.BOLD, 11));
			pastel.setLabelPaint(Color.WHITE);
			pastel.setLabelBackgroundPaint(null);
			pastel.setLabelOutlinePaint(null);
			pastel.setLabelShadowPaint(null);
			pastel.setLegendItemShape(new Rectangle(0, 0, 9, 9));
			pastel.setLegendLabelGenerator(new StandardPieSectionLabelGenerator("{0} ({1})", miles, NumberFormat.getPercentInstance()));
			return;
		}
		if (!(grafica.getPlot() instanceof CategoryPlot plano)) {
			return;
		}
		plano.setBackgroundPaint(fondo);
		plano.setOutlineVisible(false);
		plano.setRangeGridlinePaint(cuadricula);
		plano.setRangeGridlineStroke(new BasicStroke(1f));
		plano.setDomainGridlinesVisible(false);
		CategoryAxis ejeX = plano.getDomainAxis();
		NumberAxis ejeY = (NumberAxis) plano.getRangeAxis();
		ejeY.setUpperMargin(0.12);
		for (org.jfree.chart.axis.Axis eje : new org.jfree.chart.axis.Axis[] { ejeX, ejeY }) {
			eje.setLabelFont(new Font(Font.SANS_SERIF, Font.PLAIN, 10));
			eje.setLabelPaint(etiquetasEjes);
			eje.setTickLabelFont(new Font(Font.SANS_SERIF, Font.PLAIN, 9));
			eje.setTickLabelPaint(marcas);
			eje.setAxisLinePaint(ejes);
			eje.setTickMarkPaint(ejes);
		}
		CategoryDataset dataset = plano.getDataset();
		CategoryItemRenderer renderer = plano.getRenderer();
		if (renderer instanceof LineAndShapeRenderer lineas) {
			DecimalFormat formato = new DecimalFormat("0.#");
			ejeY.setNumberFormatOverride(formato);
			if ("Asistencia (%)".equals(ejeY.getLabel())) {
				ejeY.setRange(0, 105);
			} else {
				ejeY.setAutoRangeIncludesZero(false);
			}
			lineas.setDefaultShapesVisible(true);
			lineas.setDrawOutlines(true);
			lineas.setUseOutlinePaint(true);
			lineas.setDefaultOutlinePaint(Color.WHITE);
			lineas.setDefaultOutlineStroke(new BasicStroke(1.5f));
			for (int i = 0; i < dataset.getRowCount(); i++) {
				lineas.setSeriesPaint(i, colores.getOrDefault(dataset.getRowKey(i).toString(), azul));
				lineas.setSeriesStroke(i, new BasicStroke(2f));
				lineas.setSeriesShape(i, new Ellipse2D.Double(-4.5, -4.5, 9, 9));
				lineas.setSeriesShapesFilled(i, true);
			}
			lineas.setDefaultItemLabelGenerator(new StandardCategoryItemLabelGenerator("{2}", formato));
			lineas.setDefaultItemLabelsVisible(true);
			lineas.setDefaultItemLabelFont(new Font(Font.SANS_SERIF, Font.BOLD, 9));
			lineas.setDefaultItemLabelPaint(texto);
			return;
		}
		ejeY.setStandardTickUnits(NumberAxis.createIntegerTickUnits());
		ejeY.setNumberFormatOverride(miles);
		boolean unaSerie = dataset.getRowCount() == 1;
		BarRenderer barras = new BarRenderer() {
			@Override
			public Paint getItemPaint(int fila, int columna) {
				if (unaSerie && colores.containsKey(dataset.getColumnKey(columna).toString())) {
					return colores.get(dataset.getColumnKey(columna).toString());
				}
				return colores.getOrDefault(dataset.getRowKey(fila).toString(), azul);
			}
		};
		barras.setBarPainter(new StandardBarPainter());
		barras.setShadowVisible(false);
		barras.setDrawBarOutline(false);
		barras.setItemMargin(0.04);
		barras.setMaximumBarWidth(0.12);
		for (int i = 0; i < dataset.getRowCount(); i++) {
			barras.setSeriesPaint(i, colores.getOrDefault(dataset.getRowKey(i).toString(), azul));
		}
		barras.setDefaultItemLabelGenerator(new StandardCategoryItemLabelGenerator("{2}", miles));
		barras.setDefaultItemLabelsVisible(true);
		barras.setDefaultItemLabelFont(new Font(Font.SANS_SERIF, Font.BOLD, 9));
		barras.setDefaultItemLabelPaint(texto);
		plano.setRenderer(barras);
		if (unaSerie && leyenda != null) {
			grafica.removeLegend();
		}
	}
}
