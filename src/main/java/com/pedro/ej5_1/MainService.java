package com.pedro.ej5_1;

public class MainService {
    
    public static boolean verificarPrimo(int numero) {
        // Los números menores o iguales a 1 no son primos.
        if (numero <= 1) {
            return false;
        }
        // El número 2 es el único número primo par.
        if (numero == 2) {
            return true;
        }
        // Si el número es par, no es primo (excepto el 2, que ya fue manejado).
        if (numero % 2 == 0) {
            return false;
        }

        // Iteramos desde 3 hasta la raíz cuadrada del número, saltando los números pares.
        // Si encontramos un divisor, el número no es primo.
        for (int i = 3; i <= Math.sqrt(numero); i += 2) {
            if (numero % i == 0) {
                return false;
            }
        }

        // Si no se encontraron divisores, el número es primo.
        return true;
    }

    public void aa(){

    
    if(verificarPrimo(1)){

    }
}
}
