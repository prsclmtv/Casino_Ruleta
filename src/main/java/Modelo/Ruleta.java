package Modelo;

import Modelo.Apuestas.ApuestaBase;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Ruleta {
    private static final int[] NUMEROS_ROJOS = {1,3,5,7,9,12,14,16,18,19,21,23,25,27,30,32,34,36};

    private final Random rng = new Random();
    private final List<Resultado> historial = new ArrayList<>();
    private int saldo;

    public Ruleta(int saldoInicial) { this.saldo = saldoInicial; }

    public int getSaldo() { return saldo; }

    public Resultado jugar(ApuestaBase apuesta) {
        int numero = rng.nextInt(37);
        String color = colorDe(numero);
        boolean gano = apuesta.acierta(numero, color); //aca depende dle metodo de cada apuesta, aplica polimorfismo

        Resultado r = new Resultado(numero, color, apuesta.getEtiqueta(), apuesta.getMonto(), gano);
        historial.add(r);
        return r;

    }

    private boolean esRojo(int n) {
        for (int r : NUMEROS_ROJOS) if (r == n) return true;
        return false;
    }

    private String colorDe(int n) {
        if (n == 0) return "VERDE";
        return esRojo(n) ? "ROJO" : "NEGRO";
    }

    public List<Resultado> getResultado() { return new ArrayList<>(historial); }
}