package Modelo;

import Vista.VentanaLogin;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Usuario {
    public static final int SALDO_INICIAL = 1000;
    private String username;
    private String password;
    private String nombre;
    private int saldo;

    private final List<Resultado> historial = new ArrayList<>();

    public void agregarResultado(Resultado r) { historial.add(r); }

    public List<Resultado> getHistorial() {
        return Collections.unmodifiableList(historial);
    }

    public Usuario(String username, String password, String nombre) {
        this.username = username;
        this.password = password;
        this.nombre = nombre;
    }

    public Usuario(String username, String password, String nombre, int saldo) {
        this.username = username;
        this.password = password;
        this.nombre = nombre;
        this.saldo = saldo;
    }

    public int getSaldo() { return saldo; }

    private void passwi() {
    }

    public boolean validarCredenciales(String u, String p) {
        return this.username.equals(u) && this.password.equals(p);
    }
    public String getNombre() {
        return nombre;
    }
    public String getUsuario() { return username;}


}

