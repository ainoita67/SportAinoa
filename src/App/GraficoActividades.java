package App;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;

import javax.swing.JPanel;

import Modelo.ListaActividades;
import Modelo.ListaReservas;

// Grafico de barras horizontales con el ranking de reservas de cada actividad
public class GraficoActividades extends JPanel {

	private ListaActividades listaActividades;
	private ListaReservas listaReservas;

	public GraficoActividades(ListaActividades listaActividades, ListaReservas listaReservas) {
		this.listaActividades = listaActividades;
		this.listaReservas = listaReservas;
		setPreferredSize(new Dimension(820, 320));
		setBackground(Colores.BLANCO);
	}

	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);

		Graphics2D g2 = (Graphics2D) g;

		// Datos a mostrar en la grafica
		// Nombre de cada actividad y su numero de reservas, en dos arrays con la misma posicion
		int cantidad = listaActividades.getCantidad();
		String[] nombres = new String[cantidad];
		int[] totales = new int[cantidad];
		for (int i = 0; i < cantidad; i++) {
			nombres[i] = listaActividades.getActividad(i).getNombre();
			totales[i] = listaReservas.reservasPorActividad(listaActividades.getActividad(i));
		}

		// Ordenar de mayor a menor usando el metodo de la burbuja
		for (int i = 0; i < cantidad - 1; i++) {
			for (int j = 0; j < cantidad - 1 - i; j++) {
				if (totales[j] < totales[j + 1]) {
					int auxTotal = totales[j];
					totales[j] = totales[j + 1];
					totales[j + 1] = auxTotal;

					String auxNombre = nombres[j];
					nombres[j] = nombres[j + 1];
					nombres[j + 1] = auxNombre;
				}
			}
		}

		// Despues de ordenar, el valor mas alto es el primero
		// se transforma para que si es muy bajo el eje llegue minimo hasta 5
		int topeEje = Math.max(5, totales[0]);

		// Zona donde se dibuja el grafico
		int izquierda = 130;
		int derecha = 760;
		int arriba = 35;
		int baseY = 290;
		int ancho = derecha - izquierda;
		int primerY = 45;        // y de la barra de la primera actividad
		int separacion = 24;     // distancia entre una barra y la siguiente
		int altoBarra = 18;      // grosor de cada barra

		// MARCAS DEL EJE X
		int paso = (int) Math.ceil(topeEje / 5.0); // cada cuanto salen las lineas grises y numeros
		topeEje = (int) Math.ceil((double) topeEje / paso) * paso; // el tope tiene que ser multiplo del paso para que la ultima marca quede al final
		g2.setFont(new Font("Arial", Font.PLAIN, 12));
		// Recorre los valores del eje de paso en paso, topeEje = 6 y paso = 2 seria 0, 2, 4 y 6
		for (int valor = 0; valor <= topeEje; valor += paso) {

			// es pasar el numero de reservas en el que queremos añadir la indicacion a una posicion x en pixeles
			int x = izquierda + valor * ancho / topeEje;

			// Linea de guia gris clara
			g2.setColor(new Color(225, 225, 225));
			g2.drawLine(x, arriba, x, baseY);

			// Numero guia debajo del eje
			g2.setColor(Colores.NEGRO);
			g2.drawString("" + valor, x - 4, baseY + 18);
		}

		// Lineas ejes oscuras
		g2.setColor(Colores.NEGRO);
		g2.setStroke(new BasicStroke(2));
		g2.drawLine(izquierda, arriba, izquierda, baseY);
		g2.drawLine(izquierda, baseY, derecha, baseY);

		// Barras, total y nombre de la actividad
		g2.setStroke(new BasicStroke(1));
		for (int i = 0; i < cantidad; i++) {

			int y = primerY + i * separacion;
			int largo = totales[i] * ancho / topeEje;

			// Dibujar barra
			g2.setColor(Colores.VERDE_MEDIO);
			g2.fillRect(izquierda, y, largo, altoBarra);

			// Mostrar total al final de la barra
			g2.setColor(Colores.NEGRO);
			g2.setFont(new Font("Arial", Font.BOLD, 13));
			g2.drawString("" + totales[i], izquierda + largo + 8, y + 14);

			// Mostrar nombre de la actividad a la izquierda del eje
			g2.setFont(new Font("Arial", Font.PLAIN, 13));
			g2.drawString(nombres[i], 25, y + 14);
		}
	}
}
