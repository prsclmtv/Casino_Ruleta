package Modelo;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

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

	public void calcular(List<Resultado> historial) {
		totalJugadas = historial.size();
		victorias = 0;
		rachaMaxima = 0;
		int racha = 0;
		Map<TipoApuesta, Integer> conteo = new EnumMap<>(TipoApuesta.class);

		for (Resultado r : historial) {
			conteo.merge(r.getTipo(), 1, Integer::sum);
			if (r.isAcierto()) {
				victorias++;
				racha++;
				rachaMaxima = Math.max(rachaMaxima, racha);
			} else {
				racha = 0;
			}
		}

		porcentajeVictorias = totalJugadas == 0 ? 0 : (int) (victorias * 100.0 / totalJugadas);
		tipoMasJugado = conteo.entrySet().stream()
				.max(Map.Entry.comparingByValue())
				.map(Map.Entry::getKey)
				.orElse(null);
	}

}