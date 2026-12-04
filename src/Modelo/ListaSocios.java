package Modelo;

import java.util.ArrayList;

public class ListaSocios {

	// Aqui se guardan todos los socios
	private ArrayList<Socio> socios;

	public ListaSocios() {
		socios = new ArrayList<Socio>();
	}

	// Añade un socio al final de la lista
	public void anadirSocio(Socio socio) {
		socios.add(socio);
	}

	// Cambia el socio que hay en esa posicion por el nuevo
	public void editarSocio(int posicion, Socio socio) {
		socios.set(posicion, socio);
	}

	// Borra el socio que hay en esa posicion
	public void eliminarSocio(int posicion) {
		socios.remove(posicion);
	}

	// Devuelve el socio que hay en esa posicion
	public Socio getSocio(int posicion) {
		return socios.get(posicion);
	}

	// Devuelve un texto con toda la informacion del socio de esa posicion
	public String verSocio(int posicion) {
		return socios.get(posicion).toString();
	}

	// Numero de socios guardados
	public int getCantidad() {
		return socios.size();
	}

	// Devuelve la lista completa (para rellenar la tabla)
	public ArrayList<Socio> getSocios() {
		return socios;
	}
}
