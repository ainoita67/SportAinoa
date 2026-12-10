package App;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;

import javax.swing.BorderFactory;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.SwingConstants;
import javax.swing.Timer;

import Modelo.Actividad;
import Modelo.CentroDeportivo;
import Modelo.ListaActividades;
import Modelo.ListaReservas;

public class PanelOcupacion extends JPanel {

	private JComboBox<Actividad> cmbActividad;
	private JLabel lblPorcentaje;
	private JProgressBar barra;

	// Listas de datos (se reciben desde fuera, no se crean aqui)
	private ListaActividades listaActividades;
	private ListaReservas listaReservas;

	// Animacion de la barra
	private Timer timer;
	private int valorActual = 0;
	private int objetivo = 0;

	public PanelOcupacion(CentroDeportivo centro) {

		listaActividades = centro.getActividades();
		listaReservas = centro.getReservas();

		setLayout(new BorderLayout(10, 10));
		setBackground(Colores.BLANCO);
		setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

		// Titulo de la pantalla
		JLabel lblTitulo = new JLabel("OCUPACIÓN", SwingConstants.CENTER);
		lblTitulo.setFont(new Font("Arial", Font.BOLD, 20));
		lblTitulo.setForeground(Colores.VERDE_OSCURO);

		// Selector de actividad
		JLabel lblActividad = new JLabel("Actividad :");
		lblActividad.setFont(new Font("Arial", Font.BOLD, 14));
		lblActividad.setForeground(Colores.NEGRO);

		cmbActividad = new JComboBox<Actividad>();
		for (Actividad actividad : listaActividades.getActividades()) {
			cmbActividad.addItem(actividad);
		}
		cmbActividad.setFont(new Font("Arial", Font.PLAIN, 14));
		cmbActividad.setBackground(Colores.BLANCO);

		JPanel selector = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
		selector.setBackground(Colores.BLANCO);
		selector.add(lblActividad);
		selector.add(cmbActividad);

		// construir el bloque superior para titulo y selector
		JPanel superior = new JPanel(new BorderLayout(10, 10));
		superior.setBackground(Colores.BLANCO);
		superior.add(lblTitulo, BorderLayout.NORTH);
		superior.add(selector, BorderLayout.CENTER);

		add(superior, BorderLayout.NORTH);

		// Barra vertical de 0 a 100 porciento
		barra = new JProgressBar(SwingConstants.VERTICAL, 0, 100);
		barra.setPreferredSize(new Dimension(160, 250));
		barra.setForeground(Colores.VERDE_MEDIO);
		barra.setBackground(Colores.BLANCO);
		barra.setBorder(BorderFactory.createLineBorder(Colores.VERDE_OSCURO, 2));

		JPanel panelBarra = new JPanel(new FlowLayout(FlowLayout.CENTER));
		panelBarra.setBackground(Colores.BLANCO);
		panelBarra.add(barra);

		add(panelBarra, BorderLayout.CENTER);

		// Porcentaje debajo de la barra
		lblPorcentaje = new JLabel("", SwingConstants.CENTER);
		lblPorcentaje.setFont(new Font("Arial", Font.BOLD, 18));
		lblPorcentaje.setForeground(Colores.VERDE_OSCURO);
		add(lblPorcentaje, BorderLayout.SOUTH);

		// Evento del JComboBox
		cmbActividad.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				actualizarDatos();
			}
		});

		// Animacion: la barra sube o baja de 1 en 1 cada 25 milisegundos hasta llegar al objetivo
		timer = new Timer(25, new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				if (valorActual < objetivo) {
					valorActual++;
				} else if (valorActual > objetivo) {
					valorActual--;
				} else {
					timer.stop();
				}

				barra.setValue(valorActual);

				// El color cambia segun el valor por el que va la barra
				if (valorActual >= 80) {
					barra.setForeground(Colores.ROJO);        // alta o completa
				} else if (valorActual >= 50) {
					barra.setForeground(Colores.NARANJA);     // media
				} else {
					barra.setForeground(Colores.VERDE_MEDIO); // baja
				}
			}
		});

		// Cada vez que se abre esta pestaña se vuelve a generar, por si hay reservas nuevas
		addComponentListener(new ComponentAdapter() {
			public void componentShown(ComponentEvent e) {
				actualizarDatos();
			}
		});

		actualizarDatos();
	}

	// Calcula el porcentaje de ocupacion de la actividad elegida y arranca la animacion
	private void actualizarDatos() {

		Actividad actividad = (Actividad) cmbActividad.getSelectedItem();

		// Plazas que totales de la actividad en la semana
		int plazasSemana = actividad.getAforoMaximo() * 7;
		int ocupadas = listaReservas.plazasOcupadasSemana(actividad);

		objetivo = ocupadas * 100 / plazasSemana;

		lblPorcentaje.setText("Ocupación semanal: " + objetivo + "%  (" + ocupadas + " de " + plazasSemana + " plazas)");

		if (timer.isRunning()) {
			timer.stop();
		}

		valorActual = barra.getValue();
		timer.start();
	}
}
