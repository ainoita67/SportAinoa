package Modelo;

import java.util.ArrayList;

public class ListaSocios {

	// Aqui se guardan todos los socios
	private ArrayList<Socio> socios;

	public ListaSocios() {
		socios = new ArrayList<Socio>();

		// Socios de ejemplo precargados
		socios.add(new Socio("Ana", "García López", 612345678, 25, "Básica"));
		socios.add(new Socio("Luis", "Martínez Pérez", 655123987, 34, "Completa"));
		socios.add(new Socio("Marta", "Sánchez Ruiz", 699876543, 19, "Estudiante"));
		socios.add(new Socio("Javier", "Fernández Gil", 634567890, 42, "Completa"));
		socios.add(new Socio("Lucía", "Romero Díaz", 677234561, 21, "Estudiante"));
		socios.add(new Socio("Carlos", "Navarro Torres", 622998877, 56, "Básica"));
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
