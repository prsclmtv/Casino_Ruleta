package Launcher;

import Controlador.SessionController;
import Controlador.RuletaController;
import Controlador.EstadisticasController;
import Vista.VentanaSaludo;

public class Launcher {
    public static void main(String[] args) {
        SessionController session = new SessionController();
        RuletaController controlador = new RuletaController(session);
        EstadisticasController estadisticasController = new EstadisticasController(session);
        new VentanaSaludo(session,controlador, estadisticasController).mostrarVentana();
    }
}