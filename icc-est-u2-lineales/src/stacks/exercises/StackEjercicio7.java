package stacks.exercises;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Deque;
import java.util.List;

public class StackEjercicio7 {

    public int eliminar(Deque<Integer> pila, int objetivo) {
        if (pila == null) {
            throw new IllegalArgumentException("La pila no puede ser nula");
        }

        Deque<Integer> aux = new ArrayDeque<>();
        int eliminados = 0;

        
        while (!pila.isEmpty()) {
            int actual = pila.pop();
            if (actual == objetivo) {
                eliminados++;
            } else {
                aux.push(actual);
            }
        }

       
        while (!aux.isEmpty()) {
            pila.push(aux.pop());
        }

        return eliminados;
    }

    // Muestra el contenido de base a tope sin alterar la pila
    private String estado(Deque<Integer> pila) {
        List<Integer> lista = new ArrayList<>(pila);
        Collections.reverse(lista);
        return lista.toString();
    }

    public void run() {
        System.out.println("7.Eliminación de un valor ");

        Deque<Integer> p1 = new ArrayDeque<>(Arrays.asList(7, 2, 4, 2)); 
        int c1 = eliminar(p1, 2);
        System.out.println("[2, 4, 2, 7]; 2 " + estado(p1) + "; " + c1);

        Deque<Integer> p2 = new ArrayDeque<>(Arrays.asList(3, 1)); 
        int c2 = eliminar(p2, 8);
        System.out.println("[1, 3]; 8  " + estado(p2) + "; " + c2);

        Deque<Integer> p3 = new ArrayDeque<>(Arrays.asList(5, 5));
        int c3 = eliminar(p3, 5);
        System.out.println("[5, 5]; 5 " + estado(p3) + "; " + c3);

        // Caso adicional
        Deque<Integer> p4 = new ArrayDeque<>(Arrays.asList(2, 3, 3, 1, 3)); 
        int c4 = eliminar(p4, 3);
        System.out.println("extra [3, 1, 3, 3, 2]; 3  " + estado(p4) + "; " + c4);
        System.out.println();
    }
    
}
