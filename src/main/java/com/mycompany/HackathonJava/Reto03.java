
package com.mycompany.HackathonJava;

import java.util.Scanner;

public class Reto03 {

    public static void main(String[] args) {
        probarReto3();
    }

    // Verifica si la clave es lo bastante larga
    public static boolean tieneLongitudMinima(String pass, int min) {
        return pass.length() >= min;
    }

    // Revisa si hay alguna MAYÚSCULA
    public static boolean tieneMayuscula(String pass) {
        for (char c : pass.toCharArray()) {
            if (Character.isUpperCase(c)) {
                return true;
            }
        }
        return false;
    }

    // Revisa si hay alguna minúscula
    public static boolean tieneMinuscula(String pass) {
        for (char c : pass.toCharArray()) {
            if (Character.isLowerCase(c)) {
                return true;
            }
        }
        return false;
    }

    // Revisa si hay algún número
    public static boolean tieneDigito(String pass) {
        for (char c : pass.toCharArray()) {
            if (Character.isDigit(c)) {
                return true;
            }
        }
        return false;
    }

    // Revisa si hay símbolos especiales
    public static boolean tieneCaracterEspecial(String pass) {
        String especiales = "!@#$%&*";
        for (char c : pass.toCharArray()) {
            if (especiales.indexOf(c) != -1) {
                return true;
            }
        }
        return false;
    }

    // Evalúa los puntos de la clave
    public static String evaluarContrasena(String pass) {
        if (!tieneLongitudMinima(pass, 8)) {
            return "Débil (Debe tener mínimo 8 caracteres)";
        }

        int reglasCumplidas = 0;
        if (tieneMayuscula(pass)) {
            reglasCumplidas++;
        }
        if (tieneMinuscula(pass)) {
            reglasCumplidas++;
        }
        if (tieneDigito(pass)) {
            reglasCumplidas++;
        }
        if (tieneCaracterEspecial(pass)) {
            reglasCumplidas++;
        }

        if (reglasCumplidas == 4) {
            return "Fuerte";
        } else if (reglasCumplidas >= 2) {
            return "Media";
        } else {
            return "Débil";
        }
    }

    // Aquí usamos el Scanner para pedirle la contraseña al usuario
    public static void probarReto3() {
        System.out.println("\n=== RETO 03: VALIDADOR DE CONTRASEÑAS ===");
        Scanner teclado = new Scanner(System.in);

        System.out.print("Crea una contraseña para evaluar: ");
        String claveUsuario = teclado.nextLine(); // Registra lo que el usuario inventó

        // Enviamos la clave a la función evaluadora
        String resultado = evaluarContrasena(claveUsuario);

        System.out.println("\nNivel de seguridad de tu clave: " + resultado);

        teclado.close();
    }
}

