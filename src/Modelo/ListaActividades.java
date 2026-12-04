package Modelo;

import java.util.ArrayList;

public class ListaActividades {

	// Catalogo de actividades del centro
	private ArrayList<Actividad> actividades;

	public ListaActividades() {
		actividades = new ArrayList<Actividad>();

		// Listado precargado de actividades con su aforo maximo
		actividades.add(new Actividad("Fútbol", 22));
		actividades.add(new Actividad("Baloncesto", 10));
		actividades.add(new Actividad("Voleibol", 12));
		actividades.add(new Actividad("Pádel", 4));
		actividades.add(new Actividad("Tenis", 4));
		actividades.add(new Actividad("Natación", 20));
		actividades.add(new Actividad("Yoga", 15));
		actividades.add(new Actividad("Pilates", 15));
		actividades.add(new Actividad("Spinning", 20));
		actividades.add(new Actividad("CrossFit", 12));
	}

	// Devuelve la actividad que hay en esa posicion
	public Actividad getActividad(int posicion) {
		return actividades.get(posicion);
	}

	// Numero de actividades del catalogo
	public int getCantidad() {
		return actividades.size();
	}

	// Devuelve la lista completa (para rellenar la tabla)
	public ArrayList<Actividad> getActividades() {
		return actividades;
	}
}
