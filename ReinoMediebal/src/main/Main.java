package main;

import java.util.ArrayList;

import personajes.*;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Personaje personaje=new Personaje("maider", 5, 55);
		personaje.presentarse();	
		personaje.play();

		Personaje mago=new Mago("maider", 5, 55, 10, Ataque.FUEGO);
		mago.play();
		mago.presentarse();

		Personaje soldado=new Soldado("Paco", 5, 55, "lanza", 35);
		soldado.play();
		soldado.recibirDanio(5);
		soldado.metodoSoloPersonaje();
		//soldado.mejorarArmadura(10); no me deja utilizar un metodo que es solo del soldado
		if (soldado instanceof Soldado) {
			((Soldado)soldado).mejorarArmadura(10); //castear y así me deja utilizarlo
		}

		Personaje campesino=new Campesino ("Iker", 5, 55, "hoz", 20);
		campesino.play();
		//campesino.venderCosecha();
		if (campesino instanceof Campesino) {
			((Campesino)campesino).venderCosecha();
		}
		System.out.println("El numero de personajes introducidos es: " + Personaje.getNumeroDePersonajes());
		
		Personaje [] personajes= new Personaje[3];
		rellenarArray(personajes);
		personajes[0].presentarse();
		
		ArrayList<Personaje> personajesAL = new ArrayList<Personaje>();
		//rellenar
		for (int i=0; i<4; i++) {
			personajesAL.add(new Campesino ("Campesino" + i, 5, 55, "Hoz", 20));
		}
		//mostrar el array list
		for (int i =0; i<personajesAL.size(); i++) {
			personajesAL.get(i).presentarse();
		}
		//eliminar campesino1
		personajesAL.remove(1);
		for (int i =0; i<personajesAL.size(); i++) {
			if (personajesAL.get(i)!=null) {
				personajesAL.get(i).presentarse();
			}
			else {
				System.out.println("Es null");
			}
		}

		
	}

		
		public static void rellenarArray(Personaje[] personajes) {
			personajes[0]=new Mago("maider", 5, 55, 10, Ataque.FUEGO);
			personajes[1]= new Soldado("Paco", 5, 55, "lanza", 35);
			personajes[2]= new Campesino ("Iker", 5, 55, "hoz", 20);
			System.out.println(personajes[1] instanceof Mago);
			System.out.println(personajes[2] instanceof Campesino);
		}
		
		public static void recorrerArrayMostrandoCampesino(Personaje[] personajes) {
			for (int i=0; i< personajes.length; i++) {
				if(personajes[i]!=null && personajes[i] instanceof Campesino) {
					personajes[i].presentarse();
				}
			}
		}
	
}
