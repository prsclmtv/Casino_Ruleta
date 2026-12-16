package Modelo;

public class Resultado {
    private final int numero;
    private final String color;
    private final String etiqueta;
    private final int monto;
    private final boolean acierto;


    public Resultado(int numero, String color, String etiqueta, int monto, boolean acierto) {
        this.numero = numero; this.color = color;
        this.etiqueta = etiqueta;

        this.monto = monto; this.acierto = acierto;
    }
    public int getNumero() { return numero; }
    public String getColor() { return color; }
    public String getEtiqueta() { return etiqueta; }
    public int getMonto() { return monto; }
    public boolean isAcierto() { return acierto; }

    @Override
    public String toString() {
        return "Salió " + numero + " (" + color + "). Apostaste " + monto + " a " + etiqueta
                + ": " + (acierto ? "¡Ganaste!" : "Perdiste.");
    }
}

