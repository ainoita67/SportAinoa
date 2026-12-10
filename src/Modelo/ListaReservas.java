package Modelo;

import java.util.ArrayList;

public class ListaReservas {

	// Aqui se guardan todas las reservas
	private ArrayList<Reserva> reservas;

	public ListaReservas(ListaSocios socios, ListaActividades actividades) {
		reservas = new ArrayList<Reserva>();

		// Lunes: 5 reservas
		reservas.add(new Reserva(socios.getSocio(0), actividades.getActividad(6), "Lunes", 1));
		reservas.add(new Reserva(socios.getSocio(1), actividades.getActividad(8), "Lunes", 2));
		reservas.add(new Reserva(socios.getSocio(3), actividades.getActividad(9), "Lunes", 1));
		reservas.add(new Reserva(socios.getSocio(5), actividades.getActividad(3), "Lunes", 4));
		reservas.add(new Reserva(socios.getSocio(2), actividades.getActividad(4), "Lunes", 3));

		// Martes: 3 reservas
		reservas.add(new Reserva(socios.getSocio(2), actividades.getActividad(7), "Martes", 1));
		reservas.add(new Reserva(socios.getSocio(5), actividades.getActividad(5), "Martes", 1));
		reservas.add(new Reserva(socios.getSocio(1), actividades.getActividad(3), "Martes", 4));

		// Miércoles: 6 reservas
		reservas.add(new Reserva(socios.getSocio(0), actividades.getActividad(3), "Miércoles", 2));
		reservas.add(new Reserva(socios.getSocio(4), actividades.getActividad(6), "Miércoles", 1));
		reservas.add(new Reserva(socios.getSocio(1), actividades.getActividad(0), "Miércoles", 3));
		reservas.add(new Reserva(socios.getSocio(3), actividades.getActividad(8), "Miércoles", 1));
		reservas.add(new Reserva(socios.getSocio(4), actividades.getActividad(3), "Miércoles", 2));
		reservas.add(new Reserva(socios.getSocio(0), actividades.getActividad(4), "Miércoles", 4));

		// Jueves: 4 reservas
		reservas.add(new Reserva(socios.getSocio(2), actividades.getActividad(8), "Jueves", 2));
		reservas.add(new Reserva(socios.getSocio(5), actividades.getActividad(7), "Jueves", 1));
		reservas.add(new Reserva(socios.getSocio(4), actividades.getActividad(9), "Jueves", 1));
		reservas.add(new Reserva(socios.getSocio(3), actividades.getActividad(3), "Jueves", 4));

		// Viernes: 7 reservas
		reservas.add(new Reserva(socios.getSocio(0), actividades.getActividad(0), "Viernes", 4));
		reservas.add(new Reserva(socios.getSocio(1), actividades.getActividad(5), "Viernes", 2));
		reservas.add(new Reserva(socios.getSocio(2), actividades.getActividad(8), "Viernes", 1));
		reservas.add(new Reserva(socios.getSocio(3), actividades.getActividad(3), "Viernes", 2));
		reservas.add(new Reserva(socios.getSocio(4), actividades.getActividad(6), "Viernes", 1));
		reservas.add(new Reserva(socios.getSocio(5), actividades.getActividad(3), "Viernes", 2));
		reservas.add(new Reserva(socios.getSocio(1), actividades.getActividad(4), "Viernes", 4));

		// Sábado: 6 reservas
		reservas.add(new Reserva(socios.getSocio(1), actividades.getActividad(0), "Sábado", 6));
		reservas.add(new Reserva(socios.getSocio(5), actividades.getActividad(5), "Sábado", 2));
		reservas.add(new Reserva(socios.getSocio(3), actividades.getActividad(4), "Sábado", 2));
		reservas.add(new Reserva(socios.getSocio(2), actividades.getActividad(1), "Sábado", 3));
		reservas.add(new Reserva(socios.getSocio(4), actividades.getActividad(6), "Sábado", 1));
		reservas.add(new Reserva(socios.getSocio(0), actividades.getActividad(3), "Sábado", 2));

		// Domingo: 3 reservas
		reservas.add(new Reserva(socios.getSocio(5), actividades.getActividad(6), "Domingo", 1));
		reservas.add(new Reserva(socios.getSocio(2), actividades.getActividad(3), "Domingo", 2));
		reservas.add(new Reserva(socios.getSocio(4), actividades.getActividad(4), "Domingo", 3));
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

	// Suma las plazas reservadas de una actividad en toda la semana
	public int plazasOcupadasSemana(Actividad actividad) {
		int ocupadas = 0;
		for (Reserva reserva : reservas) {
			if (reserva.getActividad() == actividad) {
				ocupadas += reserva.getPlazas();
			}
		}
		return ocupadas;
	}

	// Cuenta cuantas reservas hay en un dia (de todas las actividades)
	public int reservasPorDia(String dia) {
		int total = 0;
		for (Reserva reserva : reservas) {
			if (reserva.getDia().equals(dia)) {
				total++;
			}
		}
		return total;
	}

	// Cuenta cuantas reservas hay de una actividad (de todos los dias)
	public int reservasPorActividad(Actividad actividad) {
		int total = 0;
		for (Reserva reserva : reservas) {
			if (reserva.getActividad() == actividad) {
				total++;
			}
		}
		return total;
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
