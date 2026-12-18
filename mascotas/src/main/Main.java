package main;

import java.util.ArrayList;

import mascotas.Gato;
import mascotas.Mascota;
import mascotas.Perro;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<Mascota> mascotas = new ArrayList<Mascota>();
		Perro p1= new Perro("eki", 2, 21, 5);
		Perro p2= new Perro("nala", 1, 12.5, 3);
		System.out.println(p1.calcularComidaDiaria());
		System.out.println(p1.necesitaVacuna());
		
		Gato g1= new Gato ("Lufy", 5, 15, true);
		Gato g2= new Gato ("Sanggy", 7, 10, false);
		System.out.println(g1.calcularComidaDiaria());
		System.out.println(g1.cortarUnas());
		
		mascotas.add(p1);
		mascotas.add(p2);
		mascotas.add(g1);
		mascotas.add(g2);
		
		System.out.println("Número de mascotas: " + mascotas.size());
		int comidaTotal=0;
		int vacunados=0;
		int uñas=0;
		for (Mascota mascota : mascotas) {
			comidaTotal+=mascota.calcularComidaDiaria();
			System.out.println(mascota);
		
		
		
		 // 2. Comprobamos si la mascota actual es un Perro
		    if (mascota instanceof Perro) {
		    	
		        // 3. Lo convertimos a Perro para acceder a su método específico y hago el casteo (Perro)
		        Perro p = (Perro) mascota;
		        if (p.necesitaVacuna()) {
		            vacunados++;
		        }
		    } 
		    if (mascota instanceof Gato) {
		    	Gato g = (Gato) mascota;
		    	if (g.cortarUnas()) {
		    		uñas++;
		    	}
		    }
		}
		System.out.println("Total de comida para el refugio: " + comidaTotal + "gramos");
		System.out.println("Número de perros que necesitan vacuna: " + vacunados);
		System.out.println("Número de gatos que necesitan cortar uñas: " + uñas);

	}

}
