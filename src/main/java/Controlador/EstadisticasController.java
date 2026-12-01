package Controlador;

import Modelo.*;

public class EstadisticasController {
	private final SessionController session;
	private final Estadisticas estadisticas = new Estadisticas();

	public EstadisticasController(SessionController session) {
		this.session = session;
	}

	public void actualizar() {
		estadisticas.calcular(session.getUsuarioActual().getHistorial());
	}

	public int getTotalJugadas()          { return estadisticas.getTotalJugadas(); }
	public int getVictorias()             { return estadisticas.getVictorias(); }
	public double getPorcentajeVictorias(){ return estadisticas.getPorcentajeVictorias(); }
	public int getRachaMaxima()           { return estadisticas.getRachaMaxima(); }

	public String getTipoMasJugado() {
		TipoApuesta t = estadisticas.getTipoMasJugado();
		return t == null ? "-" : t.toString();
	}
}