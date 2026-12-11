package gestionEquipos;

import java.util.ArrayList;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<Equipos> equipos =new ArrayList<Equipos>();
		
		Equipos equipo1 = new Equipos ("Dragones", "Valorant",new ArrayList<Jugador>());
		equipo1.agregarJugador(new Jugador("Maider", 30, 100));
		equipo1.agregarJugador(new Jugador("Irene", 25, 80));
		equipo1.agregarJugador(new Jugador("Etxahun", 20, 150));

		Equipos equipo2 = new Equipos ("Personas", "Mario Card",new ArrayList<Jugador>());
		equipo2.agregarJugador(new Jugador("Maider", 30, 100));
		equipo2.agregarJugador(new Jugador("Irene", 25, 80));
		equipo2.agregarJugador(new Jugador("Etxahun", 20, 150));
		
		Equipos equipo3 = new Equipos ("Magos", "Tenis",new ArrayList<Jugador>());
		equipo3.agregarJugador(new Jugador("Maider", 30, 100));
		equipo3.agregarJugador(new Jugador("Irene", 25, 80));
		equipo3.agregarJugador(new Jugador("Etxahun", 20, 150));

		equipos.add(equipo1);
		equipos.add(equipo2);
		equipos.add(equipo3);
		
		//ArrayList<Jugador> jugadores=new ArrayList<Jugador>();
		for (int i=0; i<equipos.size(); i++) {
			Equipos equipo= equipos.get(i);
			System.out.println("Equipo : " + equipo.getNombreEquipo());
			System.out.println("Videojuego : " + equipo.getNombreVideojuego());
			System.out.println("Jugadores:");
			
			ArrayList<Jugador> jugadores=equipos.get(i).getJugadores();
			for(int j=0; j<jugadores.size(); j++) {
				Jugador jugador=jugadores.get(j);
				System.out.println("-Nombre : " + jugador.getNombre()
					+ " | Edad : " + jugador.getEdad()
					+ " | Puntuacion : " + jugador.getPuntuacionObtenida());
			}
			System.out.println();//esto es solo para hacer un salto de linea
		}

	}

}
