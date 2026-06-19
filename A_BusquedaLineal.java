package Busqueda;

import java.util.Iterator;
import java.util.Scanner;

public class A_BusquedaLineal {
	public static void main(String[] args) {
		Scanner lectura = new Scanner(System.in);
		

		// Variable para determinar si se encontró algún elemento a buscar
		// La iniciamos en "false" por defecto.
		boolean esEncontrado = false;
	
		// Array por PROGRAMA (SOLO a modo de ejemplo, para repasar arrays)
		String[] nombres = {"Celia", "Mili", "Facu"};
		
		int[] DNI = {1111, 4444, 5555};
		
		
		System.err.println("----------------");
		
		System.out.println("Que DNI desea buscar?");
		int DNIBuscado = lectura.nextInt();
		//5555
		
		// Búsqueda lineal
		for (int i = 0; i < DNI.length; i++) {
			
		
			if(DNIBuscado == DNI[i] ) {
				System.out.println("Se encontro el individuo " + nombres[i] +
				" con DNI: " +	DNI[i]	 +" en la posicion " + i );
				esEncontrado = true;
				// Si se encuentra el elemento buscado, pasamos la variable
				// esEncontrado a "true", porque es VERDAD que se encontró.
			} 
			
		}
		
		// 
		if(esEncontrado == false) {
			System.err.println("No se encontro el apellido");
		}
	}
}
