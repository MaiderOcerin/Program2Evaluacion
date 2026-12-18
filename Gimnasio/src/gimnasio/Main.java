package gimnasio;

import java.time.LocalDate;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

import entrenamiento.Cliente;
import entrenamiento.Entrenamientos;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       
		// CREAR CLIENTE

        Cliente cliente1 = new Cliente("12345678A", "Maider", LocalDate.parse("2026-01-01"));

        // CREAR ENTRENAMIENTOS

        Entrenamientos entreno1 = new Entrenamientos(LocalDate.parse("2026-01-01"), "sentadilla", 20);

        Entrenamientos entreno2 = new Entrenamientos(LocalDate.parse("2026-12-01"), "burpee", 15);

        Entrenamientos entreno3 = new Entrenamientos(LocalDate.parse("2026-12-16"), "flexiones", 35);

        // AÑADIR ENTRENAMIENTOS AL CLIENTE

        cliente1.anadirEntrenamiento(entreno1);
        cliente1.anadirEntrenamiento(entreno2);
        cliente1.anadirEntrenamiento(entreno3);


        // 1. MOSTRAR CLIENTE Y ENTRENAMIENTOS

        System.out.println("DATOS DEL CLIENTE Y SUS ENTRENAMIENTOS");

        cliente1.visualizar();


        // 2. MODIFICAR FECHAS AÑADIENDO UN DIA CON ITERATOR

        /*Iterator<Map.Entry<String, Entrenamientos>> it = cliente1.getEntrenamientoH().entrySet().iterator();

        while (it.hasNext()) {

            Map.Entry<String, Entrenamientos> entrada = it.next();

            Entrenamientos entreno = entrada.getValue();

            entreno.setFechaEntreno(entreno.getFechaEntreno().plusDays(1));
        }*/
       cliente1.modificarFecha();
        


        // 3. MOSTRAR LOS CAMBIOS

        System.out.println("\nENTRENAMIENTOS CON LAS FECHAS MODIFICADAS");

        cliente1.visualizar();
        
        //Recorre el hash map y le pregunta si tiene el codigo WOD-100, me devuelve true o false
        System.out.println(cliente1.getEntrenamientoH().containsKey ("WOD-100"));
        
        //4. PARA ORDENAR UN HASMAP CONSTRUYO UN TREE MAP
        TreeMap<String, Entrenamientos> entrenamientoT = new TreeMap<>(cliente1.getEntrenamientoH());
		
        System.out.println("\nVisualiza el TREE MAP *****\n");
		
        Iterator<Map.Entry<String, Entrenamientos>> itEntrenamientoT = entrenamientoT.descendingMap().entrySet().iterator();
		
        while (itEntrenamientoT.hasNext()) {
			System.out.println(itEntrenamientoT.next());
		}
	}

}
