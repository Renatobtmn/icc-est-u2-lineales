package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackEjercicio5 {
    public String toBinary(int numero) {
        if (numero < 0) {
            throw new IllegalArgumentException("Número negativo");
        }
        if (numero == 0) {
            return "0";
        }

        Deque<Integer> pila = new ArrayDeque<>();

        //  Dividir sucesivamente entre 2 y apilar cada residuo 0 o 1
        while (numero > 0) {
            pila.push(numero % 2);
            numero /= 2;
        }

        // 2. Desapilar los bits para armar el binario en el orden correcto 
        String binario = "";
        while (!pila.isEmpty()) {
            binario += pila.pop();
        }

        return binario;
    }

    public void run() {
        System.out.println("5.Decimal a binario");
        System.out.println("13 ->" + toBinary(13));
        System.out.println("8  ->" + toBinary(8));
        System.out.println("0 -> " + toBinary(0));
        System.out.println("extra 10  ->" + toBinary(10));
        System.out.println();
    }
    
}
