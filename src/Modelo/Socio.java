package Modelo;

public class Socio {

	private String nombre;
	private String apellidos;
	private int telefono;
	private int edad;
	private String tipoCuota;   // "Básica", "Completa" o "Estudiante"

	// Constructor completo
	public Socio(String nombre, String apellidos, int telefono, int edad, String tipoCuota) {
		this.nombre = nombre;
		this.apellidos = apellidos;
		this.telefono = telefono;
		this.edad = edad;
		this.tipoCuota = tipoCuota;
	}

	// Getters y setters
	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApellidos() {
		return apellidos;
	}

	public void setApellidos(String apellidos) {
		this.apellidos = apellidos;
	}

	public int getTelefono() {
		return telefono;
	}

	public void setTelefono(int telefono) {
		this.telefono = telefono;
	}

	public int getEdad() {
		return edad;
	}

	public void setEdad(int edad) {
		this.edad = edad;
	}

	public String getTipoCuota() {
		return tipoCuota;
	}

	public void setTipoCuota(String tipoCuota) {
		this.tipoCuota = tipoCuota;
	}

	// Texto con toda la informacion del socio
	@Override
	public String toString() {
		return "Nombre: " + nombre
				+ "\nApellidos: " + apellidos
				+ "\nTeléfono: " + telefono
				+ "\nEdad: " + edad
				+ "\nTipo de cuota: " + tipoCuota;
	}
}
