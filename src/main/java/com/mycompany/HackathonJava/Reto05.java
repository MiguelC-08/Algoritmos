package com.mycompany.HackathonJava;

import java.util.Scanner;
import java.util.Arrays;

public class Reto05 {

    public static void main(String[] args) {
        // El main se queda limpio, solo arranca la simulacion interactiva
        probarInventario();
    }

    // Esta funcion dibuja una tabla en la pantalla con los productos y sus precios actuales
    public static void mostrarInventario(String[] prods, int[] precios) {
        System.out.printf("%-4s %-15s %-12s%n", "No.", "Producto", "Precio");
        System.out.println("-----------------------------------");
        for (int i = 0; i < prods.length; i++) {
            System.out.printf("%-4d %-15s $%d%n", (i + 1), prods[i], precios[i]);
        }
    }

    // Suma todos los precios para saber cuanto vale todo el inventario junto
    public static double calcularValorTotal(int[] precios) {
        double total = 0;
        for (int p : precios) {
            total += p;
        }
        return total;
    }

    // Busca un producto por su nombre y nos dice en que posicion de la lista esta
    public static int buscarProducto(String[] prods, String nombre) {
        for (int i = 0; i < prods.length; i++) {
            if (prods[i].equalsIgnoreCase(nombre)) {
                return i; // Lo encontro, devuelve la posicion
            }
        }
        return -1; // No existe en la lista
    }

    // Revisa los precios y nos dice el nombre del articulo mas costoso
    public static String productoMasCaro(String[] prods, int[] precios) {
        int posicionDelMasCaro = 0;
        for (int i = 1; i < precios.length; i++) {
            if (precios[i] > precios[posicionDelMasCaro]) {
                posicionDelMasCaro = i;
            }
        }
        return prods[posicionDelMasCaro];
    }

    // Nos devuelve una lista nueva solo con los precios menores o iguales al maximo que digitemos
    public static int[] filtrarPorPrecio(int[] precios, int maximo) {
        int cuantosCuestanMenos = 0;
        for (int p : precios) {
            if (p <= maximo) {
                cuantosCuestanMenos++;
            }
        }

        int[] listaFiltrada = new int[cuantosCuestanMenos];
        int posicionNueva = 0;
        for (int p : precios) {
            if (p <= maximo) {
                listaFiltrada[posicionNueva++] = p;
            }
        }
        return listaFiltrada;
    }

    // Modifica los precios restandoles el porcentaje de descuento que el usuario decida
    public static void aplicarDescuento(int[] precios, double porcentaje) {
        for (int i = 0; i < precios.length; i++) {
            precios[i] -= (int) (precios[i] * (porcentaje / 100.0));
        }
    }

    // Aqui usamos el Scanner para crear un sistema interactivo por consola
    public static void probarInventario() {
        Scanner teclado = new Scanner(System.in);

        // Cargamos los datos iniciales que pide el taller (Audifonos escrito sin letra enie)
        String[] productos = {"Laptop", "Mouse", "Teclado", "Monitor", "Audifonos"};
        int[] precios = {2500000, 45000, 120000, 890000, 200000};

        int opcion;

        // Estructura do-while para repetir el menu hasta que el usuario decida salir
        do {
            System.out.println("\n=========================================");
            System.out.println("     SISTEMA DE INVENTARIO INTERACTIVO   ");
            System.out.println("=========================================");
            System.out.println("1. Mostrar lista de productos y precios");
            System.out.println("2. Ver valor total del inventario");
            System.out.println("3. Buscar un producto por nombre");
            System.out.println("4. Ver cual es el producto mas caro");
            System.out.println("5. Filtrar precios (Ver menores a un valor)");
            System.out.println("6. Aplicar descuento general a todo");
            System.out.println("7. Salir del programa");
            System.out.print("Selecciona una opcion (1-7): ");
            opcion = teclado.nextInt();
            System.out.println("-----------------------------------------");

            switch (opcion) {
                case 1:
                    System.out.println("\n--- INVENTARIO ACTUAL ---");
                    mostrarInventario(productos, precios);
                    break;
                case 2:
                    System.out.println("\nEl valor total de la mercancia es: $" + calcularValorTotal(precios));
                    break;
                case 3:
                    System.out.print("\nEscribe el nombre del producto que buscas: ");
                    String buscar = teclado.next(); // Lee la palabra que digite el usuario
                    int posicion = buscarProducto(productos, buscar);
                    if (posicion != -1) {
                        System.out.println("Encontrado. Esta en la posicion " + posicion + " y cuesta $" + precios[posicion]);
                    } else {
                        System.out.println("El producto " + buscar + " no existe en la tienda.");
                    }
                    break;
                case 4:
                    System.out.println("\nEl articulo mas costoso de la tienda es: " + productoMasCaro(productos, precios));
                    break;
                case 5:
                    System.out.print("\nVer precios menores o iguales a: $");
                    int precioMaximo = teclado.nextInt();
                    int[] filtrados = filtrarPorPrecio(precios, precioMaximo);
                    System.out.println("Precios encontrados: " + Arrays.toString(filtrados));
                    break;
                case 6:
                    System.out.print("\nQue porcentaje de descuento quieres aplicar (Ej: 10): ");
                    double porcentaje = teclado.nextDouble();
                    aplicarDescuento(precios, porcentaje);
                    System.out.println("Descuento aplicado con exito. Elige la opcion 1 para ver los nuevos precios.");
                    break;
                case 7:
                    System.out.println("Saliendo del inventario... Feliz dia.");
                    break;
                default:
                    System.out.println("Opcion incorrecta. Digita un numero del 1 al 7.");
            }
        } while (opcion != 7);

        teclado.close();
    }
}






    
   

