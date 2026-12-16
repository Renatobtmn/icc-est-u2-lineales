package stacks.exercises;

import java.util.Arrays;

public class StackEjercicio4 {

    private int[] datos;
    private int tope = 0;

    public StackEjercicio4() {
        this(1);
    }

    public StackEjercicio4(int capacidad) {
        if (capacidad <= 0) {
            throw new IllegalArgumentException("Capacidad debe ser positiva");
        }
        datos = new int[capacidad];
    }

    public void push(int valor) {
        if (tope == datos.length) {
            throw new IllegalStateException("Pila llena");
        }
        datos[tope++] = valor;
    }

    public int pop() {
        if (isEmpty()) {
            throw new IllegalStateException("Pila vacía");
        }
        return datos[--tope];
    }

    public int peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Pila vacía");
        }
        return datos[tope - 1];
    }

    public int size() {
        return tope;
    }

    public boolean isEmpty() {
        return tope == 0;
    }

    public String estado() {
        // Copia solo los elementos activos de 0 hasta el tope y los formatea como [a, b]
        return Arrays.toString(Arrays.copyOf(datos, tope));
    }

    public void run() {
        System.out.println(" 4.Pila de capacidad fija");

        StackEjercicio4 p1 = new StackEjercicio4(2);
        p1.push(4);
        p1.push(5);
        try {
            p1.push(6);
        } catch (IllegalStateException e) {
            System.out.println("Rechazar 6: " + e.getMessage());
        }
        System.out.println(p1.estado());

        StackEjercicio4 p2 = new StackEjercicio4(1);
        p2.push(8);
        int retorno = p2.pop();
        p2.push(9);
        System.out.println("Retorno ->" + retorno + "; " + p2.estado());

        try {
            new StackEjercicio4(2).pop();
        } catch (IllegalStateException e) {
            System.out.println("extra-> " + e.getMessage());
        }
        System.out.println();
    }




}
    

