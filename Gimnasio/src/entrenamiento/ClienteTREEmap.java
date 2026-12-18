package entrenamiento;

import java.time.LocalDate;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

public class ClienteTREEmap extends Persona{
	private LocalDate fechaAlta;
	private TreeMap<String,Entrenamientos> entrenamientoH=new TreeMap<String,Entrenamientos>();
	private int contadorCodigo=100;
	
	public ClienteTREEmap(String dni, String nombre, LocalDate fechaAlta) {
		super (dni, nombre);
		this.fechaAlta = fechaAlta;
		this.entrenamientoH = new TreeMap<String, Entrenamientos>();
	}
	public LocalDate getFechaAlta() {
		return fechaAlta;
	}
	public void setFechaAlta(LocalDate fechaAlta) {
		this.fechaAlta = fechaAlta;
	}
	public TreeMap<String, Entrenamientos> getEntrenamientoH() {
		return entrenamientoH;
	}
	public void setEntrenamientoH(TreeMap<String, Entrenamientos> entrenamientoH) {
		this.entrenamientoH = entrenamientoH;
	}
	@Override
	public String toString() {
		return "Cliente : " + getNombre() + " DNI: " + getDni()  + "\nFechaAlta=" + fechaAlta + ", entrenamientoH=" + entrenamientoH;
	}
	@Override
	public void visualizar() {
		// TODO Auto-generated method stub
		  System.out.println(this.toString());

		    for (String codigo : entrenamientoH.keySet()) {
		        System.out.println(codigo + " : " + entrenamientoH.get(codigo));
		    }
	}
	public void anadirEntrenamiento(Entrenamientos entreno) {
		String codigo = "WOD-" + contadorCodigo;

        entrenamientoH.put(codigo, entreno);

        contadorCodigo++;	
        }
	public void modificarFecha() {
		Iterator<Map.Entry<String, Entrenamientos>> it= entrenamientoH.entrySet().iterator();
		while (it.hasNext()) {
			Map.Entry<String, Entrenamientos> entrada = it.next();
			Entrenamientos entrenamiento = entrada.getValue();
			LocalDate fechaNueva = entrenamiento.getFechaEntreno().plusDays(1);
			entrenamiento.setFechaEntreno(fechaNueva);
		}
	}

	
}
