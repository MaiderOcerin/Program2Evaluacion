package mascotas;

public class Gato extends Mascota{
	private boolean microchip;
	public Gato(String nombre, int edad, double peso, boolean microchip) {
		super(nombre, edad, peso);
		this.microchip = microchip;
	}
	public boolean isMicrochip() {
		return microchip;
	}
	public void setMicrochip(boolean microchip) {
		this.microchip = microchip;
	}
	@Override
	public String toString() {
		return super.toString() + "Gato [microchip=" + microchip + "]";
	}
	@Override
	public int calcularComidaDiaria() {
		int comida=0;
		if (microchip==true) {
			comida=super.calcularComidaDiaria();
		}else {
			comida=super.calcularComidaDiaria()-20;
		}
		return comida;
	}
	public boolean cortarUnas () {
		boolean encontrado=false;
		if (getEdad()>2) {
			encontrado=true;
		}else {
			encontrado= false;
		}
			
		return encontrado;
	}

}
