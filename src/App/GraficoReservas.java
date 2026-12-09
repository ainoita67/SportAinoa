package App;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;

import javax.swing.JPanel;

import Modelo.ListaReservas;
import Modelo.Reserva;

// Grafico de lineas y puntos con el numero de reservas de cada dia de la semana
public class GraficoReservas extends JPanel {

	private ListaReservas listaReservas;

	public GraficoReservas(ListaReservas listaReservas) {
		this.listaReservas = listaReservas;
		setPreferredSize(new Dimension(820, 310));
		setBackground(Colores.BLANCO);
	}

	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);

		Graphics2D g2 = (Graphics2D) g;

		// Datos a mostrar en la gráfica
		// Numero de reservas por dia en un array y el valor más alto aparte para darle un alto a la tabla
		int[] reservas = new int[Reserva.DIAS.length];
		int maximo = 0;
		for (int i = 0; i < Reserva.DIAS.length; i++) {
			reservas[i] = listaReservas.reservasPorDia(Reserva.DIAS[i]);
			if (reservas[i] > maximo) {
				maximo = reservas[i];
			}
		}

		// se transforma el valor maximo que se va a mostrar en la tabla para que si es muy bajo se cree minimo hasta la altura 5
		int topeEje = Math.max(5, maximo);

		// Zona donde se dibuja el grafico
		int izquierda = 70;
		int derecha = 790;
		int arriba = 40;
		int baseY = 270;
		int alto = baseY - arriba;
		int primerX = 120;      // x del punto del lunes
		int separacion = 105;   // distancia entre un dia y el siguiente

		// MARCAS DEL EJE Y 
		int paso = (int) Math.ceil(topeEje / 5.0); //cada cuanto salen las lineas grises y numeros
		topeEje = (int) Math.ceil((double) topeEje / paso) * paso; // el tope tiene que ser multiplo del paso para que la ultima marca quede arriba del todo
		g2.setFont(new Font("Arial", Font.PLAIN, 12));
		// Recorre los valores del eje de paso en paso, topeEje = 6 y paso = 2 sería 0, 2, 4 y 6
		for (int valor = 0; valor <= topeEje; valor += paso) {

			// es pasar el numero de reservas en el que queremos añadir la indicación a una altura en pixeles
			int y = baseY - valor * alto / topeEje;

			// Linea de guia gris clara
			g2.setColor(new Color(225, 225, 225));
			g2.drawLine(izquierda, y, derecha, y);

			// Numero guía a la izquierda
			g2.setColor(Colores.NEGRO);
			g2.drawString("" + valor, izquierda - 30, y + 5);
		}

		// Líneas ejes oscuras
		g2.setColor(Colores.NEGRO);
		g2.setStroke(new BasicStroke(2));
		g2.drawLine(izquierda, arriba, izquierda, baseY); 
		g2.drawLine(izquierda, baseY, derecha, baseY); 

		// Calcular la posicion de cada punto con el array de reservas por dia
		int[] x = new int[Reserva.DIAS.length];
		int[] y = new int[Reserva.DIAS.length];
		for (int i = 0; i < Reserva.DIAS.length; i++) {
			x[i] = primerX + i * separacion;
			y[i] = baseY - reservas[i] * alto / topeEje;
		}

		// Segmentos que unen los puntos
		g2.setColor(Colores.VERDE_MEDIO);
		g2.setStroke(new BasicStroke(3));
		for (int i = 0; i < Reserva.DIAS.length - 1; i++) {
			g2.drawLine(x[i], y[i], x[i + 1], y[i + 1]);
		}

		// Puntos, cantidad y nombre del dia
		int radio = 6;
		g2.setStroke(new BasicStroke(1));
		for (int i = 0; i < Reserva.DIAS.length; i++) {

			// Dibujar punto
			g2.setColor(Colores.VERDE_OSCURO);
			g2.fillOval(x[i] - radio, y[i] - radio, radio * 2, radio * 2);

			// Mostrar cantidad encima del punto
			g2.setColor(Colores.NEGRO);
			g2.setFont(new Font("Arial", Font.BOLD, 13));
			g2.drawString("" + reservas[i], x[i] - 4, y[i] - 12);

			// Mostrar nombre del dia debajo del eje
			g2.setFont(new Font("Arial", Font.PLAIN, 13));
			g2.drawString(Reserva.DIAS[i], x[i] - 25, baseY + 25);
		}
	}
}
