package ordenar;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;

public class Ordenar {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList <String> nombresAL = new ArrayList <String>();
		nombresAL.add("Pepe");
		nombresAL.add("Alba");
		nombresAL.add("Aratz");

			for (String nombre:nombresAL)
				System.out.println(nombre);
		
			Collections.sort(nombresAL);
		
			//para ordenar a la inversa de la Z a la A
			//Collections.sort(nombresAL, Collections.reverseOrder());
			
			for (String nombre:nombresAL)
				System.out.println(nombre);
			
			System.out.println(nombresAL.get(0).compareToIgnoreCase(nombresAL.get(1)));
			System.out.println(nombresAL.get(1).compareToIgnoreCase(nombresAL.get(0)));

			/*solo me interesa si es positivo o negativo
			esto me da un entero negativo si al comparar el de la izquierda es menor que el de la derecha (está ordenado alfabeticamente)
			me da un entero positivo si al comparar el izquierdo es mayor que el de la derecha (está sin ordenar de la z a la a)
			me da 0 si son iguales*/
			
			ArrayList <Alumno> alumnos = new ArrayList <Alumno>();
			alumnos.add (new Alumno ("nif2", "Pepe", LocalDate.of(2000, 3, 4), Ciclo.DAW, false));
			alumnos.add (new Alumno ("nif1", "Alba", LocalDate.of(1996, 3, 4), Ciclo.DAM, true));
			alumnos.add (new Alumno ("nif3", "Maider", LocalDate.of(1996, 3, 4), Ciclo.DAM, true));
			alumnos.add (new Alumno ("nif4", "Jose", LocalDate.of(1996, 3, 4), Ciclo.DAM, true));



			for (Alumno alumno : alumnos) {
				System.out.println(alumno.toString());
			}
			Collections.sort(alumnos); //el orden predeterminado es de menor a mayor
			for (Alumno alumno : alumnos) {
				System.out.println(alumno.toString());
			}
			
	}

}
