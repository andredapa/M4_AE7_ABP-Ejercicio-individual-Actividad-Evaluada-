package com.utilidad;

public class UtilidadesMatematicas {

	 // Método que verifica si un número es par
    public static boolean esPar(int numero) {
        return numero % 2 == 0;
    }

    // Método que calcula el factorial de un número
    public static long obtenerFactorial(int numero) {
        if (numero < 0) {
            throw new IllegalArgumentException("El factorial no está definido para números negativos");
        }
        long resultado = 1;
        for (int i = 1; i <= numero; i++) {
            resultado *= i;
        }
        return resultado;
    }

    // Método que determina si un número es primo
    public static boolean esPrimo(int numero) {
        if (numero <= 1) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(numero); i++) {
            if (numero % i == 0) {
                return false;
            }
        }
        return true;
    }

    // Método que obtiene el Máximo Común Divisor (MCD)
    public static int obtenerMCD(int a, int b) {
        if (a < 0 || b < 0) {
            throw new IllegalArgumentException("El MCD no está definido para números negativos");
        }
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
}