package main;
import java.time.LocalDate;
import java.util.*;

import gestionAlumnos2.Ciclo;
import gestionAlumnos2.Alumno;

public class main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner teclado = new Scanner(System.in);

		ArrayList<Alumno> alumnosAL = new ArrayList<Alumno>();
		alumnosAL.add(new Alumno ("16094808y", "nombre", null, Ciclo.DAM, true));
		alumnosAL.add(new Alumno ("16094808y", "nombre", null, Ciclo.DAW, false));
			int opcion=0;
			do {
				System.out.println("\n--- MENU ---");
				System.out.println ("1. Matricular Alumno.");
				System.out.println("2. Mostrar listado de alumnos.");
				System.out.println("3. Mostrar informacion de un alumno concreto a partir del nif");
				System.out.println("4. Modificar datos de un alumno.");
				System.out.println("5. Modificar campo repetidor de los alumnos de DAW.");	
				System.out.println("6. Dar de baja a un alumno.");
				System.out.println("7. Salir.");
				opcion = teclado.nextInt();
				teclado.nextLine();
				
				//por si no hay ningun alumno: puedo igualar alumnosAL.size==0 para ver si está vacio
				if (opcion>=2 && opcion<=6 && alumnosAL.isEmpty()) {
					System.out.println("No hay alumnos guardados, primero introducelos");
					
				}else {
				
					switch (opcion) {
					case 1:
						matricularAlumno(teclado, alumnosAL);
						break;
					case 2:
						mostrarAlumnos (teclado, alumnosAL);
						break;
					case 3:
						mostrarAlumnoConcreto (teclado, alumnosAL);
						break;
					case 4:
						modificar(teclado, alumnosAL);
						break;
					case 5:
						modificarRepetidor(teclado, alumnosAL);
						break;
					case 6:
						bajaAlumno(teclado, alumnosAL);
						break;
					case 7:
						System.out.println("Has salido");
						break;
					default:
						System.out.println("Opcion no válida");
					
					}
				}
			}while (opcion!=7);
			
			teclado.close();
		
	}
	public static void mostrarAlumnoConcreto(Scanner teclado, ArrayList<Alumno> alumnosAL) {
		// TODO Auto-generated method stub
		if (alumnosAL.isEmpty()) {
			System.out.println("AVISO, no hay alumnos registrados");
			return;
		}else {
			System.out.println("introduce el nif del alumno a buscar");
			String nif=teclado.nextLine().toUpperCase();
			boolean encontrado=false;
			for (int i =0; i<alumnosAL.size(); i++) {
				if(alumnosAL.get(i).getNif().equalsIgnoreCase(nif)) {
					System.out.println(alumnosAL.get(i).toString());
					encontrado=true;
				}
			}
			if (!encontrado) {
				System.out.println("Ese alumno no está matriculado");
			}
		}
	
	}
	public static void mostrarAlumnos(Scanner teclado, ArrayList<Alumno> alumnosAL) {
		// TODO Auto-generated method stub
		for (int i =0; i<alumnosAL.size(); i++) {
			System.out.println(alumnosAL.get(i).toString());
		}
	}
	public static void modificarRepetidor(Scanner teclado, ArrayList<Alumno> alumnosAL) {
		// TODO Auto-generated method stub
		if (alumnosAL.isEmpty()) {
			System.out.println("AVISO, no hay alumnos registrados");
		
		}else {
		System.out.println("Introduce la edad del alumno");
		int edad=Integer.parseInt(teclado.nextLine());
		boolean encontrado=false;
		int anio=0;
		for (int i=0; i<alumnosAL.size(); i++) {
			if (LocalDate.now().getYear() - alumnosAL.get(i).getFechaNac().getYear() == edad && alumnosAL.get(i).getCiclo()==Ciclo.DAW) {
				encontrado=true;
				anio=LocalDate.now().getYear();
			
				alumnosAL.get(i).setRepetidor(!alumnosAL.get(i).isRepetidor());
				System.out.println("Estado repetidor cambiado");
			}
	
		}
		if (!encontrado) {
			System.out.println("Ese alumno no existe");
		}
		}
	}
	public static void matricularAlumno(Scanner teclado, ArrayList<Alumno> alumnosAL) {
		// TODO Auto-generated method stub
		String continuar="S";
		do {
			System.out.println("Introduce el Nif del alumno a matricular");
			String nif=teclado.nextLine().toUpperCase();
			//Busco si el nif ya existe
			int contador=0;
			Ciclo cicloMatriculado = null;
			Ciclo cicloNuevo=null;
			for (int i =0; i<alumnosAL.size(); i++) {
				if (alumnosAL.get(i).getNif().equalsIgnoreCase(nif)) {
					contador ++;
					cicloMatriculado=alumnosAL.get(i).getCiclo();
				}
			}
			//si encuentra 2 nif iguales no se puede matricular mas
			if (contador>=2) {
				System.out.println("Ya estas matriculado en todos los ciclos posibles");
			}else {

				//si solo está una vez, le matriculo en el otro grado
				if (contador == 1) {
					if(cicloMatriculado==Ciclo.DAM) {
						cicloNuevo=Ciclo.DAW;
					} else {
						cicloNuevo=Ciclo.DAM;
					}
				}
				//si el nif no existe le pregunto en cual se quiere matricular	
				else {
					System.out.println("En que ciclo te quiere matricular? DAM o DAW");
					cicloNuevo = Ciclo.valueOf(teclado.nextLine().toUpperCase());	
				}
				System.out.println("Introduce el nombre");
				String nombre=teclado.nextLine();
				System.out.println("introduce la fecha de nacimiento (AAAA-MM-DD)");
				LocalDate fechaNac=LocalDate.parse(teclado.nextLine());
				System.out.print("Es repetidor? (true / false): ");
				boolean repetidor = teclado.nextBoolean();
				teclado.nextLine();

				alumnosAL.add(new Alumno (nif, nombre, fechaNac, cicloNuevo, repetidor));
				System.out.println("Alumno matriculado correctamente");
			}
			System.out.print("\nQuieres matricular a otro alumno? (S/N): ");
			continuar = teclado.nextLine();
		} while (continuar.equalsIgnoreCase("S"));
	}
	
	public static void modificar(Scanner teclado, ArrayList<Alumno> alumnosAL) {
		// TODO Auto-generated method stub
		if (alumnosAL.isEmpty()) {
			System.out.println("AVISO, no hay alumnos registrados");
		
		}else {
		System.out.println("introduce el nif");
		String nif=teclado.nextLine();
		boolean encontrado=false;
				
		for (int i=0; i<alumnosAL.size(); i++) {
			if (alumnosAL.get(i).getNif().equalsIgnoreCase(nif)) {
				System.out.println("Que quieres modificar? nif, nombre, fecha o repetidor");
				String modificar=teclado.nextLine();
				encontrado=true;
				if (modificar.equalsIgnoreCase("nif")) {
					System.out.println("introduce el nuevo nif");
					String nuevoNif=teclado.nextLine();
					alumnosAL.get(i).setNif(nuevoNif);
				}else if (modificar.equalsIgnoreCase("nombre")) {
					System.out.println("introduce el nuevo nombre");
					String nuevoNombre=teclado.nextLine();
					alumnosAL.get(i).setNombre(nuevoNombre);
				}else if (modificar.equalsIgnoreCase("fecha")) {
					System.out.println("Introduce la nueva fecha de nacimeinto");
					LocalDate nuevaFecha = LocalDate.parse(teclado.nextLine());					
					alumnosAL.get(i).setFechaNac(nuevaFecha);
				}else if (modificar.equalsIgnoreCase("repetidor")) {
					System.out.println("introduce el nuevo estado de repetidor. true o false");
					boolean nuevoRepetidor=teclado.nextBoolean();
					alumnosAL.get(i).setRepetidor(nuevoRepetidor);
				}
			}
		}
		if (!encontrado) {
			System.out.println("Ese alumno no existe");
		}
		}
	}
	public static void bajaAlumno (Scanner teclado, ArrayList<Alumno> alumnosAL) {
		if (alumnosAL.isEmpty()) {
			System.out.println("AVISO, no hay alumnos registrados");
			return;
		}else {
		System.out.println("introduce el nif del alumno");
		String nif=teclado.nextLine();
		boolean encontrado=false;
		
		ListIterator<Alumno> itAlumno=alumnosAL.listIterator();
		while (itAlumno.hasNext()) {
			Alumno alumno=itAlumno.next();
			if (alumno.getNif().equalsIgnoreCase(nif)) {
				encontrado=true;
				itAlumno.remove();
			}
		}
		if (encontrado==false) {
			System.out.println("Error, el alumno no existe");
			return;
		}
		//recorro el array list con un for each y que me saque la lista y comrpuebo que ha borrado bien
		for (Alumno alumno : alumnosAL) { 
			System.out.println("Quedan en la lista: " + alumno.toString());
		}
	}
	}
	}


