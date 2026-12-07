package graficas;

public class FinanzasTorneo {

	private String idTorneo;
	private String nombre;
	private float recaudo;
	private float premiosEfectivo;
	private float descuentosBonos;

	public FinanzasTorneo(String idTorneo, String nombre, float recaudo, float premiosEfectivo, float descuentosBonos) {
		this.idTorneo = idTorneo;
		this.nombre = nombre;
		this.recaudo = recaudo;
		this.premiosEfectivo = premiosEfectivo;
		this.descuentosBonos = descuentosBonos;
	}

	public String getIdTorneo() {
		return idTorneo;
	}

	public String getNombre() {
		return nombre;
	}

	public float getRecaudo() {
		return recaudo;
	}

	public float getPremiosEfectivo() {
		return premiosEfectivo;
	}

	public float getDescuentosBonos() {
		return descuentosBonos;
	}

	public float getImpactoNeto() {
		return recaudo - premiosEfectivo - descuentosBonos;
	}
}
