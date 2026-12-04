package Modelo;

import java.util.ArrayList;

public class ListaReservas {

	// Aqui se guardan todas las reservas
	private ArrayList<Reserva> reservas;

	public ListaReservas() {
		reservas = new ArrayList<Reserva>();
	}

	// Añade una reserva al final de la lista
	public void anadirReserva(Reserva reserva) {
		reservas.add(reserva);
	}

	// Borra la reserva que hay en esa posicion
	public void eliminarReserva(int posicion) {
		reservas.remove(posicion);
	}

	// Devuelve la reserva que hay en esa posicion
	public Reserva getReserva(int posicion) {
		return reservas.get(posicion);
	}

	// Devuelve un texto con toda la informacion de la reserva de esa posicion
	public String verReserva(int posicion) {
		return reservas.get(posicion).toString();
	}

	// Suma las plazas ya reservadas de una actividad en un dia
	public int plazasOcupadas(Actividad actividad, String dia) {
		int ocupadas = 0;
		for (Reserva reserva : reservas) {
			if (reserva.getActividad() == actividad && reserva.getDia().equals(dia)) {
				ocupadas += reserva.getPlazas();
			}
		}
		return ocupadas;
	}

	// Plazas que quedan libres de una actividad en un dia
	public int plazasDisponibles(Actividad actividad, String dia) {
		return actividad.getAforoMaximo() - plazasOcupadas(actividad, dia);
	}

	// Numero de reservas guardadas
	public int getCantidad() {
		return reservas.size();
	}

	// Devuelve la lista completa
	public ArrayList<Reserva> getReservas() {
		return reservas;
	}
}
