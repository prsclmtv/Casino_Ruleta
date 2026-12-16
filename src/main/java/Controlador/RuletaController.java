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

    public RuletaController( Ruleta ruleta, SessionController session) {
        this.ruleta = ruleta;
        this.session = session;
        resultados = new ResultadoController(ruleta, session.getUsuarioActual());

        catalogo.put("Rojo", ApuestaRojo::new);
        catalogo.put("Negro", ApuestaNegro::new);
        catalogo.put("Par", ApuestaPar::new);
        catalogo.put("Impar", ApuestaImpar::new);
    }

    public Set<String> getOpciones() {
        return catalogo.keySet();
    }

    public int getSaldo() { return session.getUsuarioActual().getSaldo(); }

    public Resultado apostar(String opcion, int monto) {
        Usuario usuario = session.getUsuarioActual();

        Function<Integer, ApuestaBase> fabrica = catalogo.get(opcion);
        if (fabrica == null) {
            throw new IllegalArgumentException("Tipo de apuesta no válido");
        }
        if (monto <= 0) {
            throw new IllegalArgumentException("Monto inválido");
        }
        if (monto > usuario.getSaldo()) {
            throw new IllegalArgumentException("Saldo insuficiente");
        }

        Resultado resultado = ruleta.jugar(fabrica.apply(monto));

        if (resultado.isAcierto()) {
            usuario.depositar(monto);
        } else {
            usuario.retirar(monto);
        }
        usuario.agregarResultado(resultado);
        return resultado;
    }

    public String getEstadisticas() {
        return resultados.estadisticas(session.getUsuarioActual().getHistorial());
    }
}