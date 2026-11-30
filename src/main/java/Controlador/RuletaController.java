package Controlador;

import Modelo.*;

public class RuletaController {
    private final SessionController session;
    private final ResultadoController resultados = new ResultadoController();

    public RuletaController(SessionController session) { this.session = session; }

    public int getSaldo() { return session.getRuleta().getSaldo(); }

    public String apostar(TipoApuesta tipo, int monto) {
        Resultado r = session.getRuleta().apostar(tipo, monto);
        session.getUsuarioActual().agregarResultado(r);
        return resultados.formatear(r);
    }


    public String getEstadisticas() {
        return resultados.estadisticas(session.getUsuarioActual().getHistorial());
    }
}