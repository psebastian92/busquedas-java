package arraysBusquedaLineal;

import java.util.Iterator;
import java.util.Scanner;

public class arraysBusquedaLineal {
	public static void main(String[] args) {
		Scanner lectura = new Scanner(System.in);
		
		// Variable para indicar cuantos elementos tendra cada array
		System.out.println("Ingrese la cantidad de personas a ingresar: ");
		int cantidadPersonas = lectura.nextInt();
		
		// Variable para determinar si se encontró algún elemento a buscar
		// La iniciamos en "false" por defecto.
		boolean esEncontrado = false;
	
		// Array por PROGRAMA (SOLO a modo de ejemplo, para repasar arrays)
		String[] nombres = {"Celia", "Mili", "Facu"};
		
		// Array por usuario
		String[] apellidos = new String[cantidadPersonas];
		
		// Array para edades
		int[] edades = new int[cantidadPersonas];
		
		for (int i = 0; i < nombres.length; i++) {
			
			System.out.println("Ingresa su apellido: ");
			apellidos[i] = lectura.next();
			// {"Benitez", "Flores", "Florentin"}
			System.out.println("Ingrese su edad: ");
			edades[i] = lectura.nextInt();
		}
		
		for (int i = 0; i < apellidos.length; i++) {
			System.out.println("Nombre: "+ nombres[i] +" " + apellidos[i] );
			System.out.println("Edades: "+ edades[i] );
		}
		
		System.err.println("----------------");
		
		System.out.println("Que apellido desea buscar?");
		String apellidoBuscado = lectura.next();
		// Benitez
		
		// Búsqueda lineal
		for (int i = 0; i < apellidos.length; i++) {
			
			// String NO se compara como cualquier otro tipo de dato
			// En vez de "==", se utiliza  equalsIgnoreCase()
			
			if(apellidoBuscado.equalsIgnoreCase(apellidos[i]) ) {
				System.out.println("Se encontro el apellido " + apellidos[i] +
						 " en la posicion " + i );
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
