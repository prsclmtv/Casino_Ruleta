package Launcher;

import Controlador.SessionController;
import Controlador.RuletaController;
import Controlador.EstadisticasController;
import Modelo.Ruleta;
import Vista.VentanaSaludo;

public class Launcher {
    public static void main(String[] args) {

        SessionController session = new SessionController();
        Ruleta ruleta = new Ruleta();
        RuletaController controlador = new RuletaController(ruleta, session);
        EstadisticasController estadisticasController = new EstadisticasController(session);
        new VentanaSaludo(session, controlador, estadisticasController).mostrarVentana();
    }
}