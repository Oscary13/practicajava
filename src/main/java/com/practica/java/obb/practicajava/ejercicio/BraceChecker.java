package com.practica.java.obb.practicajava.ejercicio;

import java.util.ArrayDeque;


// Escriba una función que tome una cadena de llaves y determine si el orden de las llaves es válido. Debería devolver truesi la cadena es válida y falsesi no lo es.

// Este kata es similar al kata de paréntesis válidos , pero introduce nuevos caracteres: corchetes []y llaves {}. ¡Gracias @arnedagpor la idea!

// Todas las cadenas de entrada no estarán vacías y solo consistirán en paréntesis, corchetes y llaves: ()[]{}.

// ¿Qué se considera válido?
// Una cadena de llaves se considera válida si todas las llaves coinciden con la llave correcta.

// Ejemplos
// "(){}[]"   =>  True
// "([{}])"   =>  True
// "(}"       =>  False
// "[(])"     =>  False
// "[({})](]" =>  False

public class BraceChecker {
    public boolean isValid(String braces) {
        ArrayDeque<Character> stack = new ArrayDeque<>();
        for (char c : braces.toCharArray()) {
            if (c == '(' || c == '[' || c == '{')
                stack.push(c);
            else if (stack.isEmpty() || "([{".indexOf(stack.pop()) != ")]}".indexOf(c))
                return false;
        }
        return stack.isEmpty();
    }

}

// 2. Definir la función principal
// Java
// public static boolean isValid(String s) {
//     ArrayDeque<Character> stack = new ArrayDeque<>();
//     ...
// }
// Se define el método isValid que recibe una cadena s.
// Se crea una pila vacía llamada stack.
// 3. Recorrer cada carácter
// Java
// for (char c : s.toCharArray()) {
//     ...
// }
// Se convierte la cadena en un arreglo de caracteres y se recorre cada uno.
// 4. Si es un símbolo de apertura, apilar
// Java
// if (c == '(' || c == '[' || c == '{') stack.push(c);
// Si el carácter es un paréntesis, corchete o llave de apertura, lo mete en la pila.
// 5. Si es un símbolo de cierre:
// Java
// else if (stack.isEmpty() || "([{".indexOf(stack.pop()) != ")]}".indexOf(c)) return false;
// Si el carácter es de cierre:
// Primero: Si la pila está vacía, no hay con qué emparejar → retorna false.
// Segundo: Se saca el último símbolo de apertura de la pila y se compara si es del mismo tipo que el actual cierre:
// "([{".indexOf(stack.pop()) busca la posición (0, 1 o 2) del símbolo abierto.
// ")]}".indexOf(c) busca la posición del símbolo de cierre.
// Si esas posiciones no coinciden, los símbolos no hacen pareja → retorna false.
// 6. Comprobar si la pila quedó vacía
// Java
// return stack.isEmpty();
// Al terminar, si la pila está vacía significa que todos los símbolos se emparejaron correctamente → retorna true.
// Si queda algo en la pila, significa que hubo símbolos abiertos sin cerrar → retorna false.
// 7. Ejemplo de uso
// Java
// public static void main(String[] args) {
//     System.out.println(isValid("(){}[]"));    // true
//     System.out.println(isValid("([{}])"));    // true
//     System.out.println(isValid("(}"));        // false
//     System.out.println(isValid("[(])"));      // false
//     System.out.println(isValid("[({})](]"));  // false
// }
// Se prueban varios ejemplos y se imprime si cada uno es válido o no.
