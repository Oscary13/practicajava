package com.practica.java.obb.practicajava.ejercicio;


// ROT13 es un cifrado simple de sustitución de letras que reemplaza una letra por la que le sigue 13 letras en el alfabeto. ROT13 es un ejemplo del cifrado César.

// Cree una función que tome una cadena y la devuelva cifrada con Rot13. Si la cadena contiene números o caracteres especiales, se devolverán tal cual. Solo se deben cambiar las letras del alfabeto latino/inglés, como en la implementación original de Rot13.

public class Kata {
    public static String rot13(String s) {
        StringBuilder r = new StringBuilder(s.length());
        for (char c : s.toCharArray())
            r.append((c >= 'A' && c <= 'Z') ? (char) ((c - 'A' + 13) % 26 + 'A') :
                    (c >= 'a' && c <= 'z') ? (char) ((c - 'a' + 13) % 26 + 'a') : c);
        return r.toString();
    }
}


// Explicación paso a paso
// 1. Definición de la clase y método
// Se define la clase Rot13Cipher.
// Dentro, el método estático rot13 recibe una cadena s y devolverá la versión cifrada con ROT13.
// 2. Creación del StringBuilder
// Java
// StringBuilder r = new StringBuilder(s.length());
// Se crea un StringBuilder llamado r del tamaño de la cadena de entrada.
// StringBuilder es eficiente porque permite ir agregando caracteres sin crear nuevos objetos en cada paso.
// 3. Recorrido de cada carácter
// Java
// for (char c : s.toCharArray())
// Convierte la cadena a un arreglo de caracteres y recorre cada carácter uno por uno.
// 4. Lógica de cifrado y construcción del resultado
// Java
// r.append((c >= 'A' && c <= 'Z') ? (char) ((c - 'A' + 13) % 26 + 'A') :
//         (c >= 'a' && c <= 'z') ? (char) ((c - 'a' + 13) % 26 + 'a') : c);
// ¿Es una letra mayúscula?
// Si el carácter está entre 'A' y 'Z', se le aplica ROT13 para mayúsculas:
// c - 'A' convierte la letra en un número del 0 al 25.
// + 13 suma 13 posiciones.
// % 26 asegura que si pasa de la 'Z', vuelve a empezar en 'A'.
// + 'A' reconvierte el número a letra mayúscula.
// ¿Es una letra minúscula?
// Si el carácter está entre 'a' y 'z', se aplica la misma lógica pero con 'a' como base.
// ¿No es letra?
// Si el carácter no es una letra (por ejemplo, espacio, coma, número), se deja igual.
// 5. Devolver el resultado
// Java
// return r.toString();
// Convierte el StringBuilder a una cadena y la retorna.