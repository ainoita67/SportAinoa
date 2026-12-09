package App;

import java.awt.BorderLayout;
import java.awt.Font;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.TitledBorder;

import Modelo.CentroDeportivo;

public class PanelGraficas extends JPanel {

	private GraficoReservas grafico;

	public PanelGraficas(CentroDeportivo centro) {

		setLayout(new BorderLayout(10, 10));
		setBackground(Colores.BLANCO);
		setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

		// Titulo de la pantalla
		JLabel lblTitulo = new JLabel("GRÁFICAS", SwingConstants.CENTER);
		lblTitulo.setFont(new Font("Arial", Font.BOLD, 20));
		lblTitulo.setForeground(Colores.VERDE_OSCURO);

		// Grafico de reservas por dia que se vuelve a pintar cada vez que se abre la pestaña
		grafico = new GraficoReservas(centro.getReservas());

		// Borde con titulo en verde en el grafico (igual que "Datos del socio")
		TitledBorder borde = BorderFactory.createTitledBorder(
				BorderFactory.createLineBorder(Colores.VERDE_MEDIO, 2), "Reservas por día de la semana");
		borde.setTitleFont(new Font("Arial", Font.BOLD, 14));
		borde.setTitleColor(Colores.VERDE_OSCURO);
		grafico.setBorder(borde);

		// construir el bloque superior: titulo y grafico
		// (en NORTH el grafico mantiene su altura y el borde no se estira hacia abajo)
		JPanel superior = new JPanel(new BorderLayout(10, 10));
		superior.setBackground(Colores.BLANCO);
		superior.add(lblTitulo, BorderLayout.NORTH);
		superior.add(grafico, BorderLayout.CENTER);

		add(superior, BorderLayout.NORTH);
	}
}
