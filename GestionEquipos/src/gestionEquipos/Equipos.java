package gestionEquipos;

import java.util.ArrayList;

public class Equipos {
	private String nombreEquipo;
	private String nombreVideojuego;
	private ArrayList<Jugador> jugadores;
	
	public Equipos(String nombreEquipo, String nombreVideojuego, ArrayList<Jugador> jugadores) {
		super();
		this.nombreEquipo = nombreEquipo;
		this.nombreVideojuego = nombreVideojuego;
		this.jugadores = jugadores;
	}

	@Override
	public String toString() {
		return "Equipos [nombreEquipo=" + nombreEquipo + ", nombreVideojuego=" + nombreVideojuego + ", jugadores="
				+ jugadores + "]";
	}

	public String getNombreEquipo() {
		return nombreEquipo;
	}
	public void setNombreEquipo(String nombreEquipo) {
		this.nombreEquipo = nombreEquipo;
	}
	public String getNombreVideojuego() {
		return nombreVideojuego;
	}
	public void setNombreVideojuego(String nombreVideojuego) {
		this.nombreVideojuego = nombreVideojuego;
	}
	public ArrayList<Jugador> getJugadores() {
		return jugadores;
	}
	public void setJugadores(ArrayList<Jugador> jugadores) {
		this.jugadores = jugadores;
	}
	public void agregarJugador (Jugador jugador) {
		jugadores.add(jugador);
	}
	
}
