package stacks.exercises;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Deque;
import java.util.List;

public class StackEjercicio6 {
    public Deque<Integer> copiar(Deque<Integer> original) {
        if (original == null) {
            throw new IllegalArgumentException("La pila no puede ser nula");
        }

        Deque<Integer> aux = new ArrayDeque<>();
        Deque<Integer> copia = new ArrayDeque<>();

        
        while (!original.isEmpty()) {
            aux.push(original.pop());
        }

        
        while (!aux.isEmpty()) {
            int valor = aux.pop();
            original.push(valor);
            copia.push(valor);
        }

        return copia;
    }

    // Muestra el contenido de base a tope sin modificar la pila
    private String estado(Deque<Integer> pila) {
        List<Integer> lista = new ArrayList<>(pila);
        Collections.reverse(lista);
        return lista.toString();
    }

    public void run() {
        System.out.println("6.Copia independiente de una pila ");

        Deque<Integer> o1 = new ArrayDeque<>(Arrays.asList(3, 2, 1)); 
        Deque<Integer> c1 = copiar(o1);
        System.out.println("[1, 2, 3] -> original " + estado(o1) + ", copia " + estado(c1));

        Deque<Integer> o2 = new ArrayDeque<>();
        Deque<Integer> c2 = copiar(o2);
        System.out.println("[] -> original " + estado(o2) + ", copia " + estado(c2));

        Deque<Integer> o3 = new ArrayDeque<>(Arrays.asList(5, 5));
        Deque<Integer> c3 = copiar(o3);
        System.out.println("[5, 5] -> original " + estado(o3) + ", copia " + estado(c3));

        // Caso adicional/modificar la copia no afecta a la original
        c1.push(99);
        System.out.println("extra push 99 en copia -> original " + estado(o1) + ", copia " + estado(c1));
        System.out.println();
    }
    
}
