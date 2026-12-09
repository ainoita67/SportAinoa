package Modelo;

public class Reserva {

	// Dias de la semana en los que se puede reservar (los usan el formulario y la grafica)
	public static final String[] DIAS = {"Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo"};

	private Socio socio;
	private Actividad actividad;
	private String dia;       
	private int plazas;       

	// Constructor completo
	public Reserva(Socio socio, Actividad actividad, String dia, int plazas) {
		this.socio = socio;
		this.actividad = actividad;
		this.dia = dia;
		this.plazas = plazas;
	}

	// Getters y setters
	public Socio getSocio() {
		return socio;
	}

	public void setSocio(Socio socio) {
		this.socio = socio;
	}

	public Actividad getActividad() {
		return actividad;
	}

	public void setActividad(Actividad actividad) {
		this.actividad = actividad;
	}

	public String getDia() {
		return dia;
	}

	public void setDia(String dia) {
		this.dia = dia;
	}

	public int getPlazas() {
		return plazas;
	}

	public void setPlazas(int plazas) {
		this.plazas = plazas;
	}

	// Texto con toda la informacion de la reserva
	@Override
	public String toString() {
		return "Socio: " + socio.getNombre() + " " + socio.getApellidos()
				+ "\nActividad: " + actividad.getNombre()
				+ "\nDía: " + dia
				+ "\nPlazas: " + plazas;
	}
}
