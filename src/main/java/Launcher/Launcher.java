package Launcher;

import Controlador.SessionController;
import Controlador.RuletaController;
import Controlador.EstadisticasController;
import Modelo.Estadisticas;
import Modelo.Ruleta;
import Modelo.Usuario;
import Vista.VentanaSaludo;

import java.nio.file.attribute.UserDefinedFileAttributeView;

public class Launcher {
    public static void main(String[] args) {
        Estadisticas estadisticas = new Estadisticas();
        SessionController session = new SessionController();
        Ruleta ruleta = new Ruleta();
        RuletaController controlador = new RuletaController(ruleta, session);
        EstadisticasController estadisticasController = new EstadisticasController(session);
        new VentanaSaludo(session, controlador, estadisticasController, estadisticas).mostrarVentana();
    }
}