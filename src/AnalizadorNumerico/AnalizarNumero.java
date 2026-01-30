package AnalizadorNumerico;

import java.util.Scanner;
/**
 * Codigo que permite introducir una serie de numeros y realizar un conteo de los mismos, ademas de realizar una serie de operaciones entre ellos.
 * @author Alejandro
 * 
 * */


public class AnalizarNumero {
	/**
	 * Inicializa las variables
	 * */

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        Scanner sc = new Scanner(System.in);
        int contador = 0; // Contador guarda la cantidad de numeros que se han introducido, se le suma 1 por cada numero introducido.
        int suma = 0; // Suma se encarga de sumar cada numero introducido, la cual recibe un valor diferente por cada suma realizada en el bucle hasta terminar.  
        int mayor = Integer.MIN_VALUE; // A mayor se le asigna el valor mas pequeño que el usuario puede meter. 
        int menor = Integer.MAX_VALUE; // A menor se le asigna, en este caso, el valor mas grande que puede meter el usuario.
        int numero; // Numero que introducimos mas tarde

        System.out.println("Introduce números enteros (0 para terminar):");

        // Bucle principal de entrada
        while (true) {
            numero = sc.nextInt(); // Validación básica de entrada (se asume entrada correcta de enteros)
            if (numero == 0) { // Condición de salida
                break;
            }

            suma += numero; // Operaciones de acumulación
            contador++;

            if (numero > mayor) { // Determinación de máximos y mínimos 
                mayor = numero;
            }
            if (numero < menor) {
                menor = numero;
            }
        }

        if (contador > 0) { // Mostrar resultados si hubo datos
            double promedio = calcularPromedio(suma, contador);
            int digitos = contarDigitos(mayor);
            int sumaCifras = sumarCifras(menor);

            System.out.println("\nResultados:");
            System.out.println("Cantidad de números: " + contador);
            System.out.println("Suma total: " + suma);
            System.out.println("Promedio: " + promedio);
            System.out.println("Número mayor: " + mayor);
            System.out.println("Número menor: " + menor);
            System.out.println("El número mayor tiene " + digitos + " dígitos.");
            System.out.println("La suma de las cifras del número menor es " + sumaCifras);
        } else {
            System.out.println("No se introdujeron números válidos.");
        }

        System.out.println("\nSecuencia de conteo descendente desde el mayor:");
        mostrarCuentaAtras(mayor);

        sc.close();
    }
	
	/**
     * Calcula el promedio aritmético de un conjunto de datos.
     *
     * @param suma     La suma total de los números ingresados.
     * @param cantidad La cantidad total de números ingresados.
     * @return El promedio como valor de punto flotante (double).
     */
    public static double calcularPromedio(int suma, int cantidad) {
        return (double) suma / cantidad;
    }

    // La siguiente funcion guarda la cantidad de digitos que posee el numero mas grande de la lista.
    public static int contarDigitos(int numero) {
        int contador = 0;
        if (numero == 0) return 1;
        if (numero < 0) numero *= -1;
        while (numero > 0) {
            numero /= 10;
            contador++;
        }
        return contador;
    }
    
    /**
     * Cuenta la cantidad de dígitos que tiene un número entero.
     * El método maneja números negativos convirtiéndolos a positivos temporalmente.
     * El número 0 se considera que tiene 1 dígito.
     * @param numero El número entero a analizar.
     * @return La cantidad total de dígitos.
     */
    public static int sumarCifras(int numero) {
        int suma = 0;
        if (numero < 0) numero *= -1; // Convertir a positivo para el conteo
        while (numero > 0) {
            int digito = numero % 10;
            suma += digito;
            numero /= 10;
        }
        return suma;
    }

    /**
     * Imprime en consola una cuenta regresiva desde el número indicado hasta 1.
     * Si el número inicial es menor a 1, muestra un mensaje indicando que 
     * no hay cuenta atrás disponible.
     * @param desde El número entero desde donde comienza la cuenta atrás.
     */
    public static void mostrarCuentaAtras(int desde) {
        if (desde < 1) {
            System.out.println("No hay cuenta atrás disponible.");
            return;
        }
        for (int i = desde; i >= 1; i--) {
            System.out.print(i + " ");
        }
        System.out.println();
    }


}


