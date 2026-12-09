package Modelo;

// Guarda todos los datos de la aplicacion.
// Se crea una sola vez en VentanaPrincipal y se pasa a cada pantalla por su constructor,
// asi todas las pestañas trabajan con las mismas listas.
public class CentroDeportivo {

	private ListaSocios socios;
	private ListaActividades actividades;
	private ListaReservas reservas;

	public CentroDeportivo() {
		socios = new ListaSocios();
		actividades = new ListaActividades();
		// las reservas de ejemplo usan los socios y actividades de arriba
		reservas = new ListaReservas(socios, actividades);
	}

	public ListaReservas getReservas() {
		return reservas;
	}

	public ListaSocios getSocios() {
		return socios;
	}

	public ListaActividades getActividades() {
		return actividades;
	}
}
