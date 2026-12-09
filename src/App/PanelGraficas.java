package App;

import java.awt.BorderLayout;
import java.awt.Font;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;
import javax.swing.border.TitledBorder;

import Modelo.CentroDeportivo;

public class PanelGraficas extends JPanel {

	private GraficoReservas grafico;
	private GraficoActividades graficoActividades;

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

		// Grafico de barras con el ranking de reservas por actividad
		graficoActividades = new GraficoActividades(centro.getActividades(), centro.getReservas());

		// Borde con titulo en verde en el grafico (igual que el de arriba)
		TitledBorder bordeActividades = BorderFactory.createTitledBorder(
				BorderFactory.createLineBorder(Colores.VERDE_MEDIO, 2), "Ranking de reservas por actividad");
		bordeActividades.setTitleFont(new Font("Arial", Font.BOLD, 14));
		bordeActividades.setTitleColor(Colores.VERDE_OSCURO);
		graficoActividades.setBorder(bordeActividades);

		// Bloque con los dos graficos, uno debajo del otro
		JPanel graficos = new JPanel(new BorderLayout(10, 10));
		graficos.setBackground(Colores.BLANCO);
		graficos.add(grafico, BorderLayout.NORTH);
		graficos.add(graficoActividades, BorderLayout.CENTER);

		// Los graficos van en NORTH para que mantengan su altura y los bordes no se estiren hacia abajo
		JPanel contenido = new JPanel(new BorderLayout());
		contenido.setBackground(Colores.BLANCO);
		contenido.add(graficos, BorderLayout.NORTH);

		// Los dos graficos no caben a la vez en la ventana, asi que se puede bajar con la rueda
		JScrollPane scroll = new JScrollPane(contenido);
		scroll.setBorder(null);
		scroll.getVerticalScrollBar().setUnitIncrement(16);

		add(lblTitulo, BorderLayout.NORTH);
		add(scroll, BorderLayout.CENTER);
	}
}
