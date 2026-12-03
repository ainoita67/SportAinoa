package App;

import java.awt.BorderLayout;
import java.awt.Font;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class PanelActividades extends JPanel {

	public PanelActividades() {

		setLayout(new BorderLayout(10, 10));
		setBackground(Colores.BLANCO);
		setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

		// Titulo de la pantalla
		JLabel lblTitulo = new JLabel("ACTIVIDADES Y RESERVAS", SwingConstants.CENTER);
		lblTitulo.setFont(new Font("Arial", Font.BOLD, 20));
		lblTitulo.setForeground(Colores.VERDE_OSCURO);
		add(lblTitulo, BorderLayout.NORTH);

	}
}
