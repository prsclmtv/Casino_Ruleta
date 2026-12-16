package Controlador;

import Modelo.*;
import Modelo.Apuestas.*;

import java.util.function.Function;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

public class RuletaController {
    private final Ruleta ruleta;
    private final SessionController session;
    private final ResultadoController resultados;
    private final Map<String, Function<Integer, ApuestaBase>> catalogo = new LinkedHashMap<>();

    public RuletaController(Ruleta ruleta, SessionController session) {
        this.ruleta = ruleta;
        this.session = session;
        resultados = new ResultadoController(ruleta);

        catalogo.put("Rojo", ApuestaRojo::new);
        catalogo.put("Negro", ApuestaNegro::new);
        catalogo.put("Par", ApuestaPar::new);
        catalogo.put("Impar", ApuestaImpar::new);
    }

    public Set<String> getOpciones() {
        return catalogo.keySet();
    }

    public int getSaldo() { return session.getRuleta().getSaldo(); }

    public Resultado apostar(String opcion, int monto) {
        Function<Integer, ApuestaBase> fabrica = catalogo.get(opcion);
        if (fabrica == null) {
            throw new IllegalArgumentException("Tipo de apuesta no válido");
        }

        ApuestaBase apuesta = fabrica.apply(monto);
        Resultado resultado = ruleta.jugar(apuesta);
        session.getUsuarioActual().agregarResultado(resultado);
        return resultado;
    }

    public String getEstadisticas() {
        return resultados.estadisticas(session.getUsuarioActual().getHistorial());
    }
}