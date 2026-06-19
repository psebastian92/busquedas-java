package Busqueda;

import java.util.Scanner;

public class D_BusquedaBinariaStrings {
	public static void main(String[] args) throws InterruptedException {
		Scanner entrada = new Scanner(System.in);
		
		// Arreglo de Strings ORDENADOS alfabéticamente
		String[] palabras = { "Ana", "Carlos", "Daniel", "Elena", "Fernando", "Gaby", "Hugo", "Inés", "Jorge", "Laura" };

		// Texto que queremos buscar
		System.out.println("Ingrese la palabra a buscar: ");
		String buscado = entrada.nextLine();

		// Variables para los extremos del arreglo
		int inicio = 0;
		int fin = palabras.length - 1;

		// Variable para saber si encontramos el texto
		boolean encontrado = false;

		// Expresamos cuántos elementos tiene el array
		System.out.println("Se buscará entre " + palabras.length + " elementos");
		Thread.sleep(1000);
		
		/*-------BÚSQUEDA BINARIA--------*/
		while (inicio <= fin) {
			// Calculamos la posición del medio
			int medio = (inicio + fin) / 2;
			
			// Mostramos en consola qué posición y palabra estamos probando
			System.out.println("Probando posición " + medio + " con valor: " + palabras[medio]);
			Thread.sleep(2000);
			
			// Comparamos usando compareTo()
			int resultadoComparacion = palabras[medio].compareTo(buscado);
			
			// Si el resultado es 0, son exactamente iguales
			if (resultadoComparacion == 0) {
				System.out.println("\n---------");
				System.out.println("Palabra encontrada en la posición: " + medio);
				System.out.println("---------");
				encontrado = true;
				break; 
			}

			// Si el valor del medio es menor al buscado, vamos a la mitad derecha
			if (resultadoComparacion < 0) {
				System.err.println("La palabra buscada va después de: " + palabras[medio]);
				inicio = medio + 1;
			}
			// Si el valor del medio es mayor al buscado, vamos a la mitad izquierda
			else {
				System.err.println("La palabra buscada va antes de: " + palabras[medio]);
				fin = medio - 1;
			}
		}

		// Si salimos del bucle y no lo encontramos
		if (!encontrado) {
			System.err.println("Palabra NO encontrada.");
		}
		
		entrada.close();
	}
}
