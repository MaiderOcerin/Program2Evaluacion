package gimnasio;

import java.time.LocalDate;
import java.util.Iterator;
import java.util.Map;
import entrenamiento.ClienteTREEmap;
import entrenamiento.Entrenamientos;

public class MainTreeMap {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       
		// CREAR CLIENTE

        ClienteTREEmap cliente1 = new ClienteTREEmap("12345678A", "Maider", LocalDate.parse("2026-01-01"));
        ClienteTREEmap cliente2 = new ClienteTREEmap("12345678B", "Iker", LocalDate.parse("2026-10-01"));


        // CREAR ENTRENAMIENTOS

        Entrenamientos entreno1 = new Entrenamientos(LocalDate.parse("2026-01-01"), "sentadilla", 20);

        Entrenamientos entreno2 = new Entrenamientos(LocalDate.parse("2026-12-01"), "burpee", 15);

        Entrenamientos entreno3 = new Entrenamientos(LocalDate.parse("2026-12-16"), "flexiones", 35);

        // AÑADIR ENTRENAMIENTOS AL CLIENTE

        cliente1.anadirEntrenamiento(entreno1);
        cliente1.anadirEntrenamiento(entreno2);
        cliente1.anadirEntrenamiento(entreno3);
        cliente2.anadirEntrenamiento(entreno3);


        // 1. MOSTRAR CLIENTE Y ENTRENAMIENTOS
        //si estoy con tree map me los saca ordenados de manera ascendente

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
        
        //4. MOSTRAR ENTRENAMIENTOS ORDENADOS ALREVES
        Iterator<Map.Entry<String, Entrenamientos>> itAlReves = cliente1.getEntrenamientoH()
        		.descendingMap().entrySet().iterator();
        while (itAlReves.hasNext()) {
        	System.out.println(itAlReves.next().getKey());//asi solo imprime el codigo
        	//System.out.println(itAlReves.next());  asi me imprime todo
        }
        
		
	}

}
