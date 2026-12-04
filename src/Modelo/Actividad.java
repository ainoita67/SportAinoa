package Modelo;

public class Actividad {

	private String nombre;
	private int aforoMaximo;   // plazas maximas que tiene la actividad

	// Constructor completo
	public Actividad(String nombre, int aforoMaximo) {
		this.nombre = nombre;
		this.aforoMaximo = aforoMaximo;
	}

	// Getters y setters
	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public int getAforoMaximo() {
		return aforoMaximo;
	}

	public void setAforoMaximo(int aforoMaximo) {
		this.aforoMaximo = aforoMaximo;
	}

	// Texto con la informacion de la actividad
	@Override
	public String toString() {
		return nombre;
	}
}
