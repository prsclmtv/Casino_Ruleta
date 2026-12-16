package Modelo;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Estadisticas {

	private int totalJugadas;
	private int victorias;
	private int porcentajeVictorias;
	private int rachaMaxima;
	private String tipoMasJugado;

	public int getTotalJugadas() {
		return this.totalJugadas;
	}
	public int getVictorias() {
		return this.victorias;
	}
	public int getPorcentajeVictorias() {
		return this.porcentajeVictorias;
	}
	public int getRachaMaxima() {
		return this.rachaMaxima;
	}
	public String getTipoMasJugado() {return this.tipoMasJugado;}

	public Estadisticas() {}


	public void calcular(List<Resultado> historial) {
		totalJugadas = historial.size();
		victorias = 0;
		rachaMaxima = 0;
		int racha = 0;
		Map<String, Integer> conteo = new HashMap<>();

		for (Resultado r : historial) {
			conteo.merge(r.getEtiqueta(), 1, Integer::sum);
			if (r.isAcierto()) {
				victorias++;
				racha++;
				rachaMaxima = Math.max(rachaMaxima, racha);
			} else {
				racha = 0;
			}
		}

		porcentajeVictorias = totalJugadas == 0 ? 0 : (int) (victorias * 100.0 / totalJugadas);
		tipoMasJugado = null;
		int mayor = 0;
		for (Map.Entry<String, Integer> e : conteo.entrySet()) {
			if (e.getValue() > mayor) {
				mayor = e.getValue();
				tipoMasJugado = e.getKey();
			}
		}
	}

}