package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class StackEjercicio3 {

    public int[] extraerUltimos(Deque<Integer> pila, int k) {
        if (k < 0) throw new IllegalArgumentException("k negativo");
        
        int[] resultado = new int[Math.min(k, pila.size())];
        for (int i = 0; i < resultado.length; i++) {
            resultado[i] = pila.pop();
        }
        return resultado;
    }

    public void run() {
        System.out.println("3.Últimos k elementos");

        Deque<Integer> p1 = new ArrayDeque<>(Arrays.asList(3, 2, 1)); // cima = 3
        System.out.println("[1, 2, 3]; 2 -> " + Arrays.toString(extraerUltimos(p1, 2)) + "; " + p1);

        Deque<Integer> p2 = new ArrayDeque<>(Arrays.asList(1));
        System.out.println("[1]; 5 -> " + Arrays.toString(extraerUltimos(p2, 5)) + "; " + p2);

        Deque<Integer> p3 = new ArrayDeque<>(Arrays.asList(1));
        System.out.println("[1]; 0 -> " + Arrays.toString(extraerUltimos(p3, 0)) + "; " + p3);

        // Caso adicional
        Deque<Integer> p4 = new ArrayDeque<>(Arrays.asList(7, 6, 5, 4)); // cima = 7
        System.out.println("extra [4, 5, 6, 7]; 3 -> " + Arrays.toString(extraerUltimos(p4, 3)) + "; " + p4);
        System.out.println();
    }
    
}
