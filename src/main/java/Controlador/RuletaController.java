package Controlador;

import Modelo.*;
import Modelo.Apuestas.ApuestaBase;

public class RuletaController {
    private final Ruleta ruleta;
    private final SessionController session;
    private final ResultadoController resultados;

    public RuletaController(Ruleta ruleta, SessionController session) {
        this.ruleta = ruleta;
        this.session = session;
        resultados = new ResultadoController(ruleta);
    }

    public int getSaldo() { return session.getRuleta().getSaldo(); }

    public String apostar(ApuestaBase tipo) {
        Resultado r = session.getRuleta().jugar(tipo);
        session.getUsuarioActual().agregarResultado(r);
        return resultados.formatear(r, ruleta);
    }


    public String getEstadisticas() {
        return resultados.estadisticas(session.getUsuarioActual().getHistorial());
    }
}