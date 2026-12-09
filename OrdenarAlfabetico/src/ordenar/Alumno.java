package ordenar;

import java.time.LocalDate;

public class Alumno implements Comparable<Alumno>{
	private String nif;
	private String nombre;
	private LocalDate fechaNac;
	private Ciclo ciclo;
	private boolean repetidor;
	
	@Override
	public int compareTo(Alumno o) {
		// TODO Auto-generated method stub
		//return this.nombre.compareToIgnoreCase(o.nombre); PARA COMPARAR POR NOMBRE
		
		//return o.getFechaNac().getYear()-this.getFechaNac().getYear(); COMPARAR POR EDAD
		
		//return this.ciclo.compareTo(o.getCiclo()); COMPARAR ENUMERADOS, su orden predeterminado es el orden de mi clade enum y no alfabeticamente
		
		//return Boolean.compare(o.repetidor, this.repetidor); ordenar booleanos,por defecto primero me saca los true y luego false
		
		//ORDENAR POR CICLO Y DENTRO DE ESO POR NOMBRE
		if (o.getCiclo()==this.ciclo) {
			return this.nombre.compareToIgnoreCase(o.nombre);
		}
		return this.ciclo.compareTo(o.getCiclo());
	}
	
	public Alumno(String nif, String nombre, LocalDate fechaNac, Ciclo ciclo, boolean repetidor) {
		super();
		this.nif = nif;
		this.nombre = nombre;
		this.fechaNac = fechaNac;
		this.ciclo = ciclo;
		this.repetidor = repetidor;
	}
	public String getNif() {
		return nif;
	}
	public void setNif(String nif) {
		this.nif = nif;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public LocalDate getFechaNac() {
		return fechaNac;
	}
	public void setFechaNac(LocalDate fechaNac) {
		this.fechaNac = fechaNac;
	}
	public Ciclo getCiclo() {
		return ciclo;
	}
	public void setCiclo(Ciclo ciclo) {
		this.ciclo = ciclo;
	}
	public boolean isRepetidor() {
		return repetidor;
	}
	public void setRepetidor(boolean repetidor) {
		this.repetidor = repetidor;
	}
	@Override
	public String toString() {
		return "Alumno [nif=" + nif + ", nombre=" + nombre + ", fechaNac=" + fechaNac + ", ciclo=" + ciclo
				+ ", repetidor=" + repetidor + "]";
	}
	
}
