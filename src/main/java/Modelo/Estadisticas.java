package Modelo;


import java.util.List;

public class Estadisticas {

	private int totalJugadas;
	private int victorias;
	private int porcentajeVictorias;
	private int rachaMaxima;
	private TipoApuesta tipoMasJugado;

	public int getTotalJugadas() {
		return this.totalJugadas;
	}

	/**
	 * 
	 * @param totalJugadas
	 */
	public void setTotalJugadas(int totalJugadas) {
		this.totalJugadas = totalJugadas;
	}

	public int getVictorias() {
		return this.victorias;
	}

	/**
	 * 
	 * @param victorias
	 */
	public void setVictorias(int victorias) {
		this.victorias = victorias;
	}

	public int getPorcentajeVictorias() {
		return this.porcentajeVictorias;
	}

	/**
	 * 
	 * @param porcentajeVictorias
	 */
	public void setPorcentajeVictorias(int porcentajeVictorias) {
		this.porcentajeVictorias = porcentajeVictorias;
	}

	public int getRachaMaxima() {
		return this.rachaMaxima;
	}

	/**
	 * 
	 * @param rachaMaxima
	 */
	public void setRachaMaxima(int rachaMaxima) {
		this.rachaMaxima = rachaMaxima;
	}

	public TipoApuesta getTipoMasJugado() {
		return this.tipoMasJugado;
	}

	/**
	 * 
	 * @param tipoMasJugado
	 */
	public void setTipoMasJugado(TipoApuesta tipoMasJugado) {
		this.tipoMasJugado = tipoMasJugado;
	}

	public void getAttribute() {
		// TODO - implement Estadisticas.getAttribute
		throw new UnsupportedOperationException();
	}

	/**
	 * 
	 * @param attribute
	 */
	public void setAttribute(int attribute) {
		// TODO - implement Estadisticas.setAttribute
		throw new UnsupportedOperationException();
	}

	/**
	 * 
	 * @param historial
	 */
	public void calcular(List<Resultado> historial) {
		// TODO - implement Estadisticas.calcular
		throw new UnsupportedOperationException();
	}

}