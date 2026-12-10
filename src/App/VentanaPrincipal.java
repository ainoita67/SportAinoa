package App;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JTabbedPane;
import javax.swing.SwingConstants;
import javax.swing.UIManager;

import Modelo.CentroDeportivo;

public class VentanaPrincipal extends JFrame {

	private JTabbedPane pestanas;

	private JMenuItem itmSalir;

	public VentanaPrincipal() {

		setTitle("SportAinoa - Gestion del centro deportivo");
		setSize(900, 600);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLocationRelativeTo(null);

		setLayout(new BorderLayout());
		getContentPane().setBackground(Colores.BLANCO);

		// Titulo superior
		JLabel titulo = new JLabel("SPORTAINOA", SwingConstants.CENTER);
		titulo.setFont(new Font("Arial", Font.BOLD, 22));
		titulo.setOpaque(true);
		titulo.setBackground(Colores.VERDE_OSCURO);
		titulo.setForeground(Colores.BLANCO);
		titulo.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		add(titulo, BorderLayout.NORTH);

		// Barra de menu
		JMenuBar barraMenu = new JMenuBar();
		barraMenu.setBackground(Colores.BLANCO);

		// Menu Archivo
		JMenu mnuArchivo = new JMenu("Archivo");
		mnuArchivo.setForeground(Colores.VERDE_OSCURO);
		itmSalir = new JMenuItem("Salir");
		mnuArchivo.add(itmSalir);

		barraMenu.add(mnuArchivo);
		setJMenuBar(barraMenu);

		// Panel de pestañas con las cuatro pantallas
		pestanas = new JTabbedPane();
		pestanas.setFont(new Font("Arial", Font.BOLD, 14));
		pestanas.setBackground(Colores.BLANCO);
		pestanas.setForeground(Colores.VERDE_OSCURO);

		// Datos de la aplicacion: se crean una sola vez y se pasan a las pantallas
		CentroDeportivo centro = new CentroDeportivo();

		pestanas.addTab("Gestión de socios", new PanelSocios(centro));
		pestanas.addTab("Actividades y reservas", new PanelActividades(centro));
		pestanas.addTab("Gráficas", new PanelGraficas(centro));
		pestanas.addTab("Ocupación", new PanelOcupacion(centro));

		add(pestanas, BorderLayout.CENTER);

		// El boton cierra la ventana
		itmSalir.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.exit(0);
			}
		});
	}

	public static void main(String[] args) {
		// Color que se ve en los botones mientras se pulsan (tiene que ir antes de crear la ventana)
		UIManager.put("Button.select", Colores.VERDE_OSCURO);

		VentanaPrincipal ventana = new VentanaPrincipal();
		ventana.setVisible(true);
	}
}
