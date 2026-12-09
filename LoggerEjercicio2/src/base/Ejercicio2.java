package base;

import java.util.logging.*;
import java.io.IOException;

public class Ejercicio2 {

		public static void main(String[] args) {
			//1. crear instancia logger
			Logger logger = Logger.getLogger(Ejercicio2.class.getName());

			//2. evitar duplicado con el logger raiz, desactivo las caracteristicas que tendria la libreria para utilizar la mia
			logger.setUseParentHandlers(false);

			//3. crear consoleHandler es file o console
			try
			{
				FileHandler fileHandler= new FileHandler("./log/ficheroLog.log" , true);
				logger.addHandler(fileHandler);

				//4. defino el nivel
				fileHandler.setLevel(Level.INFO);
			}catch(IOException e){
				
				
			}
			
		
			//5. defino los mensajes
			logger.info("iniciando el programa");
			Calculator calc = new Calculator();
			logger.info("suma de 3 mas 4");
			double r1 = calc.add(3, 4);
			logger.info("resultado suma" + r1);

			logger.info("Resta 7 menos 4");
			double r4 = calc.sub(7, 4);
			logger.info("Resultado resta" + r4);

			logger.info("Multiplicacion de 5 por 2");
			double r2 = calc.mul(5, 2);
			logger.info("Resultado multiplicacion" + r2);

			try {
				calc.div(10, 0);
			}catch (ArithmeticException e) { //si no me se el error pongo solo exception e
				logger.severe("Error de division: " + e.getMessage());
			}
			logger.info("Programa finalizado");
		}
	}
	

			
