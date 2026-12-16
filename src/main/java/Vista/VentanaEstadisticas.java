package Vista;

import Controlador.*;

import javax.swing.*;

import Controlador.EstadisticasController;
import Modelo.Estadisticas;

public class VentanaEstadisticas {
	private final Estadisticas estadisticas;
	private final JFrame frame = new JFrame("Estadísticas - Casino");
	private final EstadisticasController controlador;

	private final JLabel lblTitulo = new JLabel("Estadísticas del jugador");
	private final JSeparator separador = new JSeparator();

	private final JLabel lblTotalJugadas = new JLabel();
	private final JLabel lblVictorias = new JLabel();
	private final JLabel lblPorcentaje = new JLabel();
	private final JLabel lblRacha = new JLabel();
	private final JLabel lblTipoMasJugado = new JLabel();

	private final JButton btnCerrar = new JButton("Cerrar");

	public VentanaEstadisticas(EstadisticasController controlador, SessionController session, Estadisticas estadisticas) {
		this.controlador = controlador;
        this.estadisticas = estadisticas;
        frame.setLayout(null);

		lblTitulo.setBounds(30, 20, 490, 25);
		separador.setBounds(20, 50, 520, 2);

		lblTotalJugadas.setBounds(30, 70, 490, 25);
		lblVictorias.setBounds(30, 105, 490, 25);
		lblPorcentaje.setBounds(30, 140, 490, 25);
		lblRacha.setBounds(30, 175, 490, 25);
		lblTipoMasJugado.setBounds(30, 210, 490, 25);

		btnCerrar.setBounds(440, 260, 100, 28);

		frame.add(lblTitulo);
		frame.add(separador);
		frame.add(lblTotalJugadas);
		frame.add(lblVictorias);
		frame.add(lblPorcentaje);
		frame.add(lblRacha);
		frame.add(lblTipoMasJugado);
		frame.add(btnCerrar);

		btnCerrar.addActionListener(e -> frame.dispose());
	}

	private void actualizar() {
		controlador.actualizar();
		lblTotalJugadas.setText("Total de jugadas: " + controlador.getTotalJugadas());
		lblVictorias.setText("Victorias: " + controlador.getVictorias());
		lblPorcentaje.setText(String.format("Porcentaje de victorias: %.1f%%",
				controlador.getPorcentajeVictorias()));
		lblRacha.setText("Racha máxima: " + controlador.getRachaMaxima());
		lblTipoMasJugado.setText("Tipo de apuesta más jugado: " + controlador.getTipoMasJugado(estadisticas));
	}

	public void mostrarVentana() {
		actualizar();
		frame.setSize(570, 350);
		frame.setLocationRelativeTo(null);
		frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		frame.setVisible(true);
	}

}