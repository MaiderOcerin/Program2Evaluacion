package mascotas;

public class Perro extends Mascota{

	private int actividad;
	public Perro(String nombre, int edad, double peso, int actividad) {
		super(nombre, edad, peso);
		this.actividad = actividad;
	}
	public int getActividad() {
		return actividad;
	}
	public void setActividad(int actividad) {
		this.actividad = actividad;
	}
	@Override
	public String toString() {
		return super.toString() + "Perro [actividad=" + actividad + "]";
	}
	@Override
	public int calcularComidaDiaria() {
		return super.calcularComidaDiaria()+actividad*2;
	}
	public boolean necesitaVacuna() {
		boolean encontrado=false;
		if (getEdad()<3) {
			encontrado=true;
		}else {
			encontrado= false;
		}
			
		return encontrado;
	}
}

