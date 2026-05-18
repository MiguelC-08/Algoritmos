
package com.mycompany.HackathonJava;

import java.util.Scanner; 

public class Reto01 {

    public static void main(String[] args) {
        // El main sigue limpio, solo arranca la prueba interactiva
        probarReto1();
    }

    // Función que solo imprime el saludo final en pantalla
    public static void saludar(String nombre, int edad) {
        System.out.println("¡Hola " + nombre + "! Tienes " + edad + " anios.");
    }

    // Función que decide el saludo según la hora (0 a 23)
    public static String obtenerSaludo(int hora) {
        if (hora >= 0 && hora <= 11) {
            return "Buenos dias";
        } else if (hora >= 12 && hora <= 17) {
            return "Buenas tardes";
        } else if (hora >= 18 && hora <= 23) {
            return "Buenas noches";
        } else {
            return "Hora invalida";
        }
    }

    // Junta la hora, el nombre y la edad para imprimir todo fluido
    public static void saludarCompleto(String nombre, int edad, int hora) {
        String saludoTiempo = obtenerSaludo(hora);
        System.out.print(saludoTiempo + ". ");
        saludar(nombre, edad);
    }

    // Aquí metemos el Scanner para pedir los datos en orden
    public static void probarReto1() {
        System.out.println("\n=== RETO 01: EL SALUDADOR INTELIGENTE (INTERACTIVO) ===");
        Scanner teclado = new Scanner(System.in);

        System.out.print("Escribe tu nombre: ");
        String nombre = teclado.nextLine(); // Lee texto completo

        System.out.print("Escribe tu edad: ");
        int edad = teclado.nextInt(); // Lee un número entero

        System.out.print("Escribe la hora actual (0-23): ");
        int hora = teclado.nextInt(); // Lee otro número entero

        System.out.println("\n--- Resultado ---");
        // Le pasamos a la función los datos que el usuario escribió
        saludarCompleto(nombre, edad, hora);
        
        teclado.close(); // Cerramos el scanner al terminar
    }
}

