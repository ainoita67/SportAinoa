package App;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.border.TitledBorder;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;

import Modelo.Actividad;
import Modelo.CentroDeportivo;
import Modelo.ListaActividades;
import Modelo.ListaReservas;
import Modelo.ListaSocios;
import Modelo.Reserva;
import Modelo.Socio;

public class PanelActividades extends JPanel {

	private JTable tablaActividades;
	private DefaultTableModel modeloActividades;

	private JComboBox<String> cmbSocio;
	private JComboBox<Actividad> cmbActividad;
	private JComboBox<String> cmbDia;
	private JTextField txtPlazas;
	private JButton btnReservar;

	private String[] dias = {"Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo"};

	// Listas de datos (se reciben desde fuera, no se crean aqui)
	private ListaActividades listaActividades;
	private ListaSocios listaSocios;
	private ListaReservas listaReservas;

	public PanelActividades(CentroDeportivo centro) {

		listaActividades = centro.getActividades();
		listaSocios = centro.getSocios();
		listaReservas = centro.getReservas();

		setLayout(new BorderLayout(10, 10));
		setBackground(Colores.BLANCO);
		setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

		// Titulo de la pantalla
		JLabel lblTitulo = new JLabel("ACTIVIDADES Y RESERVAS", SwingConstants.CENTER);
		lblTitulo.setFont(new Font("Arial", Font.BOLD, 20));
		lblTitulo.setForeground(Colores.VERDE_OSCURO);

		// TABLA DE ACTIVIDADES
		String[] columnas = {"Actividad", "Aforo máximo"};
		// creamos un modelo con 0 filas y luego se rellena con el catalogo
		modeloActividades = new DefaultTableModel(columnas, 0) {

			@Override
			public boolean isCellEditable(int fila, int columna) {
				// sobreescribe para que no se puedan modificar los datos directamente desde la tabla
				return false;
			}
		};

		// Rellenar la tabla con las actividades del catalogo
		for (Actividad actividad : listaActividades.getActividades()) {
			modeloActividades.addRow(new Object[] {
					actividad.getNombre(),
					actividad.getAforoMaximo()
			});
		}

		tablaActividades = new JTable(modeloActividades);
		tablaActividades.setRowHeight(25);
		tablaActividades.setFont(new Font("Arial", Font.PLAIN, 14));
		tablaActividades.setForeground(Colores.NEGRO);
		tablaActividades.setGridColor(Colores.VERDE_MEDIO);
		tablaActividades.setSelectionBackground(Colores.VERDE_CLARO);
		tablaActividades.setSelectionForeground(Colores.NEGRO);

		// Permitir seleccionar una sola fila
		tablaActividades.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

		// Evitar cambiar el orden visual de las columnas
		tablaActividades.getTableHeader().setReorderingAllowed(false);

		// Cabecera de la tabla en verde oscuro con letras blancas
		tablaActividades.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));
		tablaActividades.getTableHeader().setBackground(Colores.VERDE_OSCURO);
		tablaActividades.getTableHeader().setForeground(Colores.BLANCO);

		// El JScrollPane muestra la cabecera y permite desplazarse
		JScrollPane scroll = new JScrollPane(tablaActividades);
		scroll.getViewport().setBackground(Colores.BLANCO);
		scroll.setBorder(BorderFactory.createLineBorder(Colores.VERDE_MEDIO, 2));

		// Titulo sencillo encima de la tabla
		JLabel lblActividades = new JLabel("Actividades disponibles");
		lblActividades.setFont(new Font("Arial", Font.BOLD, 16));
		lblActividades.setForeground(Colores.VERDE_OSCURO);

		// Bloque de la tabla: titulo arriba y tabla debajo
		JPanel catalogo = new JPanel(new BorderLayout(5, 5));
		catalogo.setBackground(Colores.BLANCO);
		catalogo.add(lblActividades, BorderLayout.NORTH);
		catalogo.add(scroll, BorderLayout.CENTER);

		add(catalogo, BorderLayout.CENTER);

		// FORMULARIO DE RESERVA
		JPanel formulario = new JPanel(new GridBagLayout());
		formulario.setBackground(Colores.BLANCO);

		// Borde con titulo en verde en el formulario
		TitledBorder bordeReserva = BorderFactory.createTitledBorder(
				BorderFactory.createLineBorder(Colores.VERDE_MEDIO, 2), "Nueva reserva");
		bordeReserva.setTitleFont(new Font("Arial", Font.BOLD, 14));
		bordeReserva.setTitleColor(Colores.VERDE_OSCURO);
		formulario.setBorder(BorderFactory.createCompoundBorder(
				bordeReserva, BorderFactory.createEmptyBorder(10, 10, 10, 10)));

		GridBagConstraints c = new GridBagConstraints();
		c.insets = new Insets(5, 5, 5, 5);
		c.anchor = GridBagConstraints.WEST;

		// fila 0 columna 0
		JLabel lblSocio = new JLabel("Socio :");
		lblSocio.setFont(new Font("Arial", Font.BOLD, 14));
		lblSocio.setForeground(Colores.NEGRO);
		c.gridx = 0;
		c.gridy = 0;
		c.weightx = 0.0;
		c.fill = GridBagConstraints.NONE;
		formulario.add(lblSocio, c);

		// fila 0 columna 1 (se rellena con los socios existentes)
		cmbSocio = new JComboBox<String>();
		cmbSocio.setFont(new Font("Arial", Font.PLAIN, 14));
		cmbSocio.setBackground(Colores.BLANCO);
		c.gridx = 1;
		c.weightx = 1.0;
		c.fill = GridBagConstraints.HORIZONTAL;
		formulario.add(cmbSocio, c);

		// fila 0 columna 2
		JLabel lblActividad = new JLabel("Actividad :");
		lblActividad.setFont(new Font("Arial", Font.BOLD, 14));
		lblActividad.setForeground(Colores.NEGRO);
		c.gridx = 2;
		c.gridy = 0;
		c.weightx = 0.0;
		c.fill = GridBagConstraints.NONE;
		formulario.add(lblActividad, c);

		// fila 0 columna 3 (se ve el nombre gracias al toString de Actividad)
		cmbActividad = new JComboBox<Actividad>();
		for (Actividad actividad : listaActividades.getActividades()) {
			cmbActividad.addItem(actividad);
		}
		cmbActividad.setFont(new Font("Arial", Font.PLAIN, 14));
		cmbActividad.setBackground(Colores.BLANCO);
		c.gridx = 3;
		c.weightx = 1.0;
		c.fill = GridBagConstraints.HORIZONTAL;
		formulario.add(cmbActividad, c);

		// fila 1 columna 0
		JLabel lblDia = new JLabel("Día :");
		lblDia.setFont(new Font("Arial", Font.BOLD, 14));
		lblDia.setForeground(Colores.NEGRO);
		c.gridx = 0;
		c.gridy = 1;
		c.weightx = 0.0;
		c.fill = GridBagConstraints.NONE;
		formulario.add(lblDia, c);

		// fila 1 columna 1
		cmbDia = new JComboBox<String>(dias);
		cmbDia.setFont(new Font("Arial", Font.PLAIN, 14));
		cmbDia.setBackground(Colores.BLANCO);
		c.gridx = 1;
		c.weightx = 1.0;
		c.fill = GridBagConstraints.HORIZONTAL;
		formulario.add(cmbDia, c);

		// fila 1 columna 2
		JLabel lblPlazas = new JLabel("Plazas :");
		lblPlazas.setFont(new Font("Arial", Font.BOLD, 14));
		lblPlazas.setForeground(Colores.NEGRO);
		c.gridx = 2;
		c.gridy = 1;
		c.weightx = 0.0;
		c.fill = GridBagConstraints.NONE;
		formulario.add(lblPlazas, c);

		// fila 1 columna 3 (numero entero)
		txtPlazas = new JTextField(10);
		c.gridx = 3;
		c.weightx = 1.0;
		c.fill = GridBagConstraints.HORIZONTAL;
		formulario.add(txtPlazas, c);

		// BOTON RESERVAR
		JPanel botones = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 5));
		botones.setBackground(Colores.BLANCO);

		btnReservar = new JButton("Reservar");
		btnReservar.setFont(new Font("Arial", Font.BOLD, 14));
		btnReservar.setBackground(Colores.VERDE_MEDIO);
		btnReservar.setForeground(Colores.BLANCO);
		btnReservar.setFocusPainted(false);
		btnReservar.setOpaque(true);
		btnReservar.setBorderPainted(false);
		btnReservar.setPreferredSize(new Dimension(130, 35));
		botones.add(btnReservar);

		// construir el bloque superior: titulo, formulario y boton
		JPanel superior = new JPanel(new BorderLayout(10, 10));
		superior.setBackground(Colores.BLANCO);
		superior.add(lblTitulo, BorderLayout.NORTH);
		superior.add(formulario, BorderLayout.CENTER);
		superior.add(botones, BorderLayout.SOUTH);

		add(superior, BorderLayout.NORTH);

		// Rellenar el desplegable de socios
		actualizarSocios();

		// Evento del boton Reservar
		btnReservar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				reservar();
			}
		});

		// Al seleccionar una actividad en la tabla se elige tambien en el formulario
		tablaActividades.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
			public void valueChanged(ListSelectionEvent e) {
				if (!e.getValueIsAdjusting() && tablaActividades.getSelectedRow() != -1) {
					cmbActividad.setSelectedIndex(tablaActividades.getSelectedRow());
				}
			}
		});

		// Cada vez que se abre esta pestaña se recargan los socios,
		// por si se han dado de alta o eliminado en Gestion de socios
		addComponentListener(new ComponentAdapter() {
			public void componentShown(ComponentEvent e) {
				actualizarSocios();
			}
		});
	}

	// Hace la reserva si los datos son correctos y hay plazas suficientes
	private void reservar() {

		if (cmbSocio.getSelectedIndex() == -1) {
			mostrarAviso("No hay ningún socio. Da de alta uno en Gestión de socios.");
			return;
		}

		if (txtPlazas.getText().trim().isEmpty()) {
			mostrarAviso("Escribe el número de plazas a reservar.");
			txtPlazas.requestFocusInWindow();
			return;
		}

		int plazas;
		try {
			plazas = Integer.parseInt(txtPlazas.getText().trim());
		} catch (NumberFormatException ex) {
			mostrarAviso("Las plazas tienen que ser un número entero.");
			txtPlazas.requestFocusInWindow();
			return;
		}

		if (plazas <= 0) {
			mostrarAviso("Tienes que reservar al menos una plaza.");
			txtPlazas.requestFocusInWindow();
			return;
		}

		Socio socio = listaSocios.getSocio(cmbSocio.getSelectedIndex());
		Actividad actividad = (Actividad) cmbActividad.getSelectedItem();
		String dia = (String) cmbDia.getSelectedItem();

		// CONTROL DE AFORO
		int disponibles = listaReservas.plazasDisponibles(actividad, dia);

		if (plazas > disponibles) {
			JOptionPane.showMessageDialog(PanelActividades.this,
					"No hay plazas suficientes en " + actividad.getNombre() + " el " + dia + ".\n"
							+ "Plazas solicitadas: " + plazas + "\n"
							+ "Plazas disponibles: " + disponibles,
					"Aforo completo", JOptionPane.ERROR_MESSAGE);
			return;
		}

		Reserva reserva = new Reserva(socio, actividad, dia, plazas);
		listaReservas.anadirReserva(reserva);

		JOptionPane.showMessageDialog(PanelActividades.this,
				"Reserva realizada:\n\n" + reserva
						+ "\n\nPlazas que quedan libres: " + listaReservas.plazasDisponibles(actividad, dia),
				"Reserva confirmada", JOptionPane.INFORMATION_MESSAGE);

		txtPlazas.setText("");
	}

	// Vuelve a rellenar el desplegable con los socios de la lista
	private void actualizarSocios() {

		cmbSocio.removeAllItems();

		for (Socio socio : listaSocios.getSocios()) {
			cmbSocio.addItem(socio.getNombre() + " " + socio.getApellidos());
		}
	}

	private void mostrarAviso(String mensaje) {
		JOptionPane.showMessageDialog(PanelActividades.this, mensaje,
				"Revisa los datos", JOptionPane.WARNING_MESSAGE);
	}
}
