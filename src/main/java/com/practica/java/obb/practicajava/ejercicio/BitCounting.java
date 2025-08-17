package com.practica.java.obb.practicajava.ejercicio;

// Escriba una función que tome un entero como entrada y devuelva el número de bits iguales a uno en la representación binaria de ese número. Puede garantizar que la entrada sea no negativa.

// Ejemplo : La representación binaria de 1234es 10011010010, por lo que la función debería retornar 5en este caso

public class BitCounting {
    public static int countBits(int n) {
        int count = 0;
        while (n != 0) {
            n &= (n - 1);
            count++;
        }
        return count;
    }

    //Esta opcion es la mas optima xD
    public static int countBitsMejorOption(int n) {
        return Integer.bitCount(n);
    }
}

// El operador &= en Java es un operador de asignación bit a bit “AND”.
// No es un operador “e” (en español), sino que combina dos operaciones:

// El & es el operador bit a bit AND.
// El = es el operador de asignación.
// ¿Qué hace? Hace una operación bit a bit AND entre la variable del lado
// izquierdo y el valor del lado derecho, y luego asigna el resultado a la
// variable de la izquierda.

// int a = 6; // binario: 110
// int b = 3; // binario: 011
// a &= b; // igual que: a = a & b;
// System.out.println(a); // imprime 2 (binario: 010)
// Explicación:

// 6 & 3 en binario es 110 & 011 = 010 (que es 2 en decimal).