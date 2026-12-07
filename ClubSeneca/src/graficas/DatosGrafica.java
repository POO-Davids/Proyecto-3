package graficas;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

public class DatosGrafica {

	private String titulo;
	private String etiquetaEjeX;
	private String etiquetaEjeY;
	private List<String> categorias;
	private LinkedHashMap<String, List<Double>> series;

	public DatosGrafica(String titulo, String etiquetaEjeX, String etiquetaEjeY) {
		this.titulo = titulo;
		this.etiquetaEjeX = etiquetaEjeX;
		this.etiquetaEjeY = etiquetaEjeY;
		this.categorias = new ArrayList<>();
		this.series = new LinkedHashMap<>();
	}

	public String getTitulo() {
		return titulo;
	}

	public String getEtiquetaEjeX() {
		return etiquetaEjeX;
	}

	public String getEtiquetaEjeY() {
		return etiquetaEjeY;
	}

	public List<String> getCategorias() {
		return new ArrayList<>(categorias);
	}

	public LinkedHashMap<String, List<Double>> getSeries() {
		LinkedHashMap<String, List<Double>> copia = new LinkedHashMap<>();
		for (String serie : series.keySet()) {
			copia.put(serie, new ArrayList<>(series.get(serie)));
		}
		return copia;
	}

	public void agregarCategoria(String categoria) {
		categorias.add(categoria);
	}

	public void agregarValor(String serie, double valor) {
		series.computeIfAbsent(serie, clave -> new ArrayList<>()).add(valor);
	}

	public Boolean estaVacia() {
		return categorias.isEmpty();
	}
}
