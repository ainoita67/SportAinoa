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

import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.border.TitledBorder;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;

import Modelo.CentroDeportivo;
import Modelo.ListaSocios;
import Modelo.Socio;

public class PanelSocios extends JPanel {

	private JTextField txtNombre, txtApellidos, txtTelefono, txtEdad;
	private JRadioButton rbBasica, rbCompleta, rbEstudiante;
	private JButton btnAlta, btnModificar, btnEliminar;

	private JTable tabla;
	private DefaultTableModel modelo;

	// Listado de socios (se recibe desde fuera, no se crea aqui)
	private ListaSocios lista;

	public PanelSocios(CentroDeportivo centro) {

		lista = centro.getSocios();

		setLayout(new BorderLayout(10, 10));
		setBackground(Colores.BLANCO);
		setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

		// Titulo de la pantalla
		JLabel lblTitulo = new JLabel("GESTIÓN DE SOCIOS", SwingConstants.CENTER);
		lblTitulo.setFont(new Font("Arial", Font.BOLD, 20));
		lblTitulo.setForeground(Colores.VERDE_OSCURO);

		JPanel formulario = new JPanel(new GridBagLayout());
		formulario.setBackground(Colores.BLANCO);

		// Borde con titulo en verde en el formulario
		TitledBorder borde = BorderFactory.createTitledBorder(
				BorderFactory.createLineBorder(Colores.VERDE_MEDIO, 2), "Datos del socio");
		borde.setTitleFont(new Font("Arial", Font.BOLD, 14));
		borde.setTitleColor(Colores.VERDE_OSCURO);
		formulario.setBorder(BorderFactory.createCompoundBorder(
				borde, BorderFactory.createEmptyBorder(10, 10, 10, 10)));

		GridBagConstraints c = new GridBagConstraints();
		c.insets = new Insets(5, 5, 5, 5);
		c.anchor = GridBagConstraints.WEST;

		// fila 0 columna 0
		JLabel lblNombre = new JLabel("Nombre :");
		lblNombre.setFont(new Font("Arial", Font.BOLD, 14));
		lblNombre.setForeground(Colores.NEGRO);
		c.gridx = 0;
		c.gridy = 0;
		c.weightx = 0.0;
		c.fill = GridBagConstraints.NONE;
		formulario.add(lblNombre, c);

		// fila 0 columna 1
		txtNombre = new JTextField(20);
		c.gridx = 1;
		c.weightx = 1.0;
		c.fill = GridBagConstraints.HORIZONTAL;
		formulario.add(txtNombre, c);

		// fila 0 columna 2
		JLabel lblApellidos = new JLabel("Apellidos :");
		lblApellidos.setFont(new Font("Arial", Font.BOLD, 14));
		lblApellidos.setForeground(Colores.NEGRO);
		c.gridx = 2;
		c.gridy = 0;
		c.weightx = 0.0;
		c.fill = GridBagConstraints.NONE;
		formulario.add(lblApellidos, c);

		// fila 0 columna 3
		txtApellidos = new JTextField(20);
		c.gridx = 3;
		c.weightx = 1.0;
		c.fill = GridBagConstraints.HORIZONTAL;
		formulario.add(txtApellidos, c);

		// fila 1 columna 0
		JLabel lblTelefono = new JLabel("Teléfono :");
		lblTelefono.setFont(new Font("Arial", Font.BOLD, 14));
		lblTelefono.setForeground(Colores.NEGRO);
		c.gridx = 0;
		c.gridy = 1;
		c.weightx = 0.0;
		c.fill = GridBagConstraints.NONE;
		formulario.add(lblTelefono, c);

		// fila 1 columna 1 (numero entero)
		txtTelefono = new JTextField(20);
		c.gridx = 1;
		c.weightx = 1.0;
		c.fill = GridBagConstraints.HORIZONTAL;
		formulario.add(txtTelefono, c);

		// fila 1 columna 2
		JLabel lblEdad = new JLabel("Edad :");
		lblEdad.setFont(new Font("Arial", Font.BOLD, 14));
		lblEdad.setForeground(Colores.NEGRO);
		c.gridx = 2;
		c.gridy = 1;
		c.weightx = 0.0;
		c.fill = GridBagConstraints.NONE;
		formulario.add(lblEdad, c);

		// fila 1 columna 3 (numero entero)
		txtEdad = new JTextField(20);
		c.gridx = 3;
		c.weightx = 1.0;
		c.fill = GridBagConstraints.HORIZONTAL;
		formulario.add(txtEdad, c);

		// fila 2 columna 0
		JLabel lblCuota = new JLabel("Tipo de cuota :");
		lblCuota.setFont(new Font("Arial", Font.BOLD, 14));
		lblCuota.setForeground(Colores.NEGRO);
		c.gridx = 0;
		c.gridy = 2;
		c.weightx = 0.0;
		c.fill = GridBagConstraints.NONE;
		formulario.add(lblCuota, c);

		// radio buttons (solo se puede elegir una cuota)
		rbBasica = new JRadioButton("Básica", true);
		rbBasica.setFont(new Font("Arial", Font.PLAIN, 14));
		rbBasica.setBackground(Colores.BLANCO);
		rbBasica.setForeground(Colores.NEGRO);
		rbBasica.setFocusPainted(false);

		rbCompleta = new JRadioButton("Completa");
		rbCompleta.setFont(new Font("Arial", Font.PLAIN, 14));
		rbCompleta.setBackground(Colores.BLANCO);
		rbCompleta.setForeground(Colores.NEGRO);
		rbCompleta.setFocusPainted(false);

		rbEstudiante = new JRadioButton("Estudiante");
		rbEstudiante.setFont(new Font("Arial", Font.PLAIN, 14));
		rbEstudiante.setBackground(Colores.BLANCO);
		rbEstudiante.setForeground(Colores.NEGRO);
		rbEstudiante.setFocusPainted(false);

		// Creamos un grupo
		ButtonGroup grupoCuota = new ButtonGroup();
		grupoCuota.add(rbBasica);
		grupoCuota.add(rbCompleta);
		grupoCuota.add(rbEstudiante);

		// fila 2 columna 1
		c.gridx = 1;
		c.gridy = 2;
		c.fill = GridBagConstraints.NONE;
		formulario.add(rbBasica, c);

		// fila 2 columna 2
		c.gridx = 2;
		formulario.add(rbCompleta, c);

		// fila 2 columna 3
		c.gridx = 3;
		formulario.add(rbEstudiante, c);

		// BOTONES
		JPanel botones = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 5));
		botones.setBackground(Colores.BLANCO);

		btnAlta = new JButton("Alta");
		btnAlta.setFont(new Font("Arial", Font.BOLD, 14));
		btnAlta.setBackground(Colores.VERDE_MEDIO);
		btnAlta.setForeground(Colores.BLANCO);
		btnAlta.setFocusPainted(false);
		btnAlta.setOpaque(true);
		btnAlta.setBorderPainted(false);
		btnAlta.setPreferredSize(new Dimension(130, 35));

		btnModificar = new JButton("Modificar");
		btnModificar.setFont(new Font("Arial", Font.BOLD, 14));
		btnModificar.setBackground(Colores.VERDE_MEDIO);
		btnModificar.setForeground(Colores.BLANCO);
		btnModificar.setFocusPainted(false);
		btnModificar.setOpaque(true);
		btnModificar.setBorderPainted(false);
		btnModificar.setPreferredSize(new Dimension(130, 35));

		btnEliminar = new JButton("Eliminar");
		btnEliminar.setFont(new Font("Arial", Font.BOLD, 14));
		btnEliminar.setBackground(Colores.NEGRO);
		btnEliminar.setForeground(Colores.BLANCO);
		btnEliminar.setFocusPainted(false);
		btnEliminar.setOpaque(true);
		btnEliminar.setBorderPainted(false);
		btnEliminar.setPreferredSize(new Dimension(130, 35));

		botones.add(btnAlta);
		botones.add(btnModificar);
		botones.add(btnEliminar);

		// construir el bloque completo de lo que se ve
		JPanel superior = new JPanel(new BorderLayout(10, 10));
		superior.setBackground(Colores.BLANCO);
		superior.add(lblTitulo, BorderLayout.NORTH);
		superior.add(formulario, BorderLayout.CENTER);
		superior.add(botones, BorderLayout.SOUTH);

		add(superior, BorderLayout.NORTH);

		// TABLA DE SOCIOS
		String[] columnas = {"Nombre", "Apellidos", "Teléfono", "Edad", "Tipo de cuota"};
		// creamos un modelo con 0 filas, para que empiece vacia
		modelo = new DefaultTableModel(columnas, 0) {

			@Override
			public boolean isCellEditable(int fila, int columna) {
				// sobreescribe para que no se puedan modificar los datos directamente desde la tabla
				return false;
			}
		};

		tabla = new JTable(modelo);
		tabla.setRowHeight(25);
		tabla.setFont(new Font("Arial", Font.PLAIN, 14));
		tabla.setForeground(Colores.NEGRO);
		tabla.setGridColor(Colores.VERDE_MEDIO);
		tabla.setSelectionBackground(Colores.VERDE_CLARO);
		tabla.setSelectionForeground(Colores.NEGRO);

		// Permitir seleccionar una sola fila
		tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

		// Evitar cambiar el orden visual de las columnas
		tabla.getTableHeader().setReorderingAllowed(false);

		// Cabecera de la tabla en verde oscuro con letras blancas
		tabla.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));
		tabla.getTableHeader().setBackground(Colores.VERDE_OSCURO);
		tabla.getTableHeader().setForeground(Colores.BLANCO);

		// El JScrollPane muestra la cabecera y permite desplazarse
		JScrollPane scroll = new JScrollPane(tabla);
		scroll.getViewport().setBackground(Colores.BLANCO);
		scroll.setBorder(BorderFactory.createLineBorder(Colores.VERDE_MEDIO, 2));

		add(scroll, BorderLayout.CENTER);

		// Mostrar en la tabla los socios que ya existen
		actualizarTabla();

		// Evento del boton Alta
		btnAlta.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				altaSocio();
			}
		});

		// Evento del boton Modificar
		btnModificar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				modificarSocio();
			}
		});

		// Evento del boton Eliminar
		btnEliminar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				eliminarSocio();
			}
		});

		// Al seleccionar una fila de la tabla se cargan sus datos en el formulario
		tabla.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
			public void valueChanged(ListSelectionEvent e) {
				// Esperar a que termine el ajuste de la seleccion
				if (!e.getValueIsAdjusting()) {
					cargarSocioSeleccionado();
				}
			}
		});
	}

	// ACCIONES DE LOS BOTONES

	private void altaSocio() {

		if (!validarFormulario()) {
			return;
		}

		lista.anadirSocio(leerFormulario());
		actualizarTabla();
		limpiarFormulario();
	}

	private void modificarSocio() {

		int fila = tabla.getSelectedRow();

		if (fila == -1) {
			mostrarAviso("Selecciona en la tabla el socio que quieres modificar.");
			return;
		}

		if (!validarFormulario()) {
			return;
		}

		lista.editarSocio(fila, leerFormulario());
		actualizarTabla();
		limpiarFormulario();
	}

	private void eliminarSocio() {

		int fila = tabla.getSelectedRow();

		if (fila == -1) {
			mostrarAviso("Selecciona en la tabla el socio que quieres eliminar.");
			return;
		}

		// Pedir confirmacion mostrando la informacion del socio
		int respuesta = JOptionPane.showConfirmDialog(PanelSocios.this,
				"¿Seguro que quieres eliminar este socio?\n\n" + lista.verSocio(fila),
				"Eliminar socio", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);

		if (respuesta == JOptionPane.YES_OPTION) {
			lista.eliminarSocio(fila);
			actualizarTabla();
			limpiarFormulario();
		}
	}

	// METODOS AUXILIARES

	// Crea un Socio con los datos escritos en el formulario
	private Socio leerFormulario() {

		String nombre = txtNombre.getText().trim();
		String apellidos = txtApellidos.getText().trim();
		int telefono = Integer.parseInt(txtTelefono.getText().trim());
		int edad = Integer.parseInt(txtEdad.getText().trim());

		String tipoCuota;
		if (rbCompleta.isSelected()) {
			tipoCuota = "Completa";
		} else if (rbEstudiante.isSelected()) {
			tipoCuota = "Estudiante";
		} else {
			tipoCuota = "Básica";
		}

		return new Socio(nombre, apellidos, telefono, edad, tipoCuota);
	}

	// Vuelve a rellenar la tabla con los socios de la lista
	private void actualizarTabla() {

		// Borra todas las filas
		modelo.setRowCount(0);

		for (Socio socio : lista.getSocios()) {
			modelo.addRow(new Object[] {
					socio.getNombre(),
					socio.getApellidos(),
					socio.getTelefono(),
					socio.getEdad(),
					socio.getTipoCuota()
			});
		}
	}

	// Pasa los datos del socio seleccionado en la tabla al formulario
	private void cargarSocioSeleccionado() {

		int fila = tabla.getSelectedRow();

		if (fila == -1) {
			return;
		}

		Socio socio = lista.getSocio(fila);

		txtNombre.setText(socio.getNombre());
		txtApellidos.setText(socio.getApellidos());
		txtTelefono.setText(String.valueOf(socio.getTelefono()));
		txtEdad.setText(String.valueOf(socio.getEdad()));

		if (socio.getTipoCuota().equals("Completa")) {
			rbCompleta.setSelected(true);
		} else if (socio.getTipoCuota().equals("Estudiante")) {
			rbEstudiante.setSelected(true);
		} else {
			rbBasica.setSelected(true);
		}
	}

	// Deja el formulario vacio y quita la seleccion de la tabla
	private void limpiarFormulario() {

		txtNombre.setText("");
		txtApellidos.setText("");
		txtTelefono.setText("");
		txtEdad.setText("");
		rbBasica.setSelected(true);

		tabla.clearSelection();
		txtNombre.requestFocusInWindow();
	}

	// Comprueba que todos los campos esten rellenos y que telefono y edad sean numeros enteros
	private boolean validarFormulario() {

		if (txtNombre.getText().trim().isEmpty()) {
			mostrarAviso("Escribe el nombre del socio.");
			txtNombre.requestFocusInWindow();
			return false;
		}

		if (txtApellidos.getText().trim().isEmpty()) {
			mostrarAviso("Escribe los apellidos del socio.");
			txtApellidos.requestFocusInWindow();
			return false;
		}

		if (txtTelefono.getText().trim().isEmpty()) {
			mostrarAviso("Escribe el teléfono del socio.");
			txtTelefono.requestFocusInWindow();
			return false;
		}

		if (txtEdad.getText().trim().isEmpty()) {
			mostrarAviso("Escribe la edad del socio.");
			txtEdad.requestFocusInWindow();
			return false;
		}

		if (!rbBasica.isSelected() && !rbCompleta.isSelected() && !rbEstudiante.isSelected()) {
			mostrarAviso("Elige un tipo de cuota.");
			return false;
		}

		try {
			int telefono = Integer.parseInt(txtTelefono.getText().trim());
		} catch (NumberFormatException ex) {
			mostrarAviso("El teléfono tiene que ser un número entero.");
			txtTelefono.requestFocusInWindow();
			return false;
		}

		try {
			int edad = Integer.parseInt(txtEdad.getText().trim());
		} catch (NumberFormatException ex) {
			mostrarAviso("La edad tiene que ser un número entero.");
			txtEdad.requestFocusInWindow();
			return false;
		}

		return true;
	}

	private void mostrarAviso(String mensaje) {
		JOptionPane.showMessageDialog(PanelSocios.this, mensaje,
				"Revisa los datos", JOptionPane.WARNING_MESSAGE);
	}
}
