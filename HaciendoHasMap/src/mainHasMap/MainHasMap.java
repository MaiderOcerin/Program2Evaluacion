package mainHasMap;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Scanner;
import gestionAlumnos.Alumno;
import gestionAlumnos.Ciclo;
import gestionAlumnos.Profesor;
public class MainHasMap {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HashMap<String,Alumno> alumnosH=new HashMap<String,Alumno>();
		Alumno alumnoPrimero=new Alumno ("nif1", "nombre", LocalDate.parse("2000-01-01"), Ciclo.DAM, true);
		Alumno alumnoSegundo=new Alumno ("nif2", "nombre2", LocalDate.parse("2000-11-01"), Ciclo.DAW, false);
		
		alumnosH.put("nif1", alumnoPrimero);
		alumnosH.put("nif2", alumnoSegundo);
		
		Iterator<HashMap.Entry<String, Alumno>> itAlumnosH = alumnosH.entrySet().iterator();
		while (itAlumnosH.hasNext()) {
		    HashMap.Entry<String, Alumno > parejaClaveValor = itAlumnosH.next();
		    String nif = parejaClaveValor.getKey();
		    Alumno alumno = parejaClaveValor.getValue();
		    System.out.println(alumno);
		}
		
		HashMap<String,Profesor> profesoresH=new HashMap<String,Profesor>();
		Profesor profePrimero= new Profesor (1, "nombre1");
		Profesor profeSegundo= new Profesor (2, "nombre2");
		Profesor profeTercero= new Profesor (3, null);
		Profesor profeCuarto= new Profesor (4, "nombre2");
		
		profesoresH.put("nombre1", profePrimero);
		profesoresH.put("nombre2", profeSegundo);
		profesoresH.put(null, profeTercero);
		profesoresH.put("nombre2", profeCuarto);//como tiene el mismo nombre lo sobreescribe

		
		System.out.println(profesoresH.isEmpty());//para ver si está vacio
		System.out.println(profesoresH.size());//me da el tamaño en un entero
		
		Iterator<Map.Entry<String, Profesor>> itProfesoresH= profesoresH.entrySet().iterator();
		
		while (itProfesoresH.hasNext()) {
			Map.Entry<String, Profesor> nombreProfesor = itProfesoresH.next();
			String nombre= nombreProfesor.getKey();
			Profesor profesor= nombreProfesor.getValue();
			if (profesor!= null) {
			profesor.setGrado(profesor.getGrado()+100);
			}
			System.out.println(profesor + "\n***********");
			itProfesoresH.remove();		
		}
		//compruebo que lo he borrado bien
		System.out.println("Después de borrar queda esto");
		System.out.println(profesoresH.size());
		
		//vuelvo a comporbar que lo he borrado. Si no hay nada, NO ENTRA 
		Iterator<Map.Entry<String, Profesor>> itProfesores2H= profesoresH.entrySet().iterator();
		while (itProfesores2H.hasNext()) {
			Map.Entry<String, Profesor> nombreProfesor = itProfesores2H.next();
			String nombre= nombreProfesor.getKey();
			Profesor profesor= nombreProfesor.getValue();
			
			System.out.println(profesor + "\n***********");
				
		}


	}
}