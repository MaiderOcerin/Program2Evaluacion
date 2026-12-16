package entrenamiento;

import java.time.LocalDate;

public class Entrenamientos {
	private LocalDate fechaEntreno;
	private String nombreEjercicio;
	private int numRepeticiones;
	
	public Entrenamientos(LocalDate fechaEntreno, String nombreEjercicio, int numRepeticiones) {
		super();
		this.fechaEntreno = fechaEntreno;
		this.nombreEjercicio = nombreEjercicio;
		this.numRepeticiones = numRepeticiones;
	}
	public LocalDate getFechaEntreno() {
		return fechaEntreno;
	}
	public void setFechaEntreno(LocalDate fechaEntreno) {
		this.fechaEntreno = fechaEntreno;
	}
	public String getNombreEjercicio() {
		return nombreEjercicio;
	}
	public void setNombreEjercicio(String nombreEjercicio) {
		this.nombreEjercicio = nombreEjercicio;
	}
	public int getNumRepeticiones() {
		return numRepeticiones;
	}
	public void setNumRepeticiones(int numRepeticiones) {
		this.numRepeticiones = numRepeticiones;
	}
	@Override
	public String toString() {
		return "Entrenamientos [fechaEntreno=" + fechaEntreno + ", nombreEjercicio=" + nombreEjercicio
				+ ", numRepeticiones=" + numRepeticiones + "]";
	}
	
	
	
	
}
