package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;


public class StackEjercicio1 {

    private Deque<Integer>pila=new ArrayDeque<>();

    public void push(int valor){
        pila.push(valor);

    }
//en clase vimos que el pop saca y devuelve el ultimo numero 
    public int pop(){
        if (pila.isEmpty()){
            throw new IllegalStateException("PILA VACIA");
        }
        return pila.pop();
    }
//en clase ya vimos que el peek mira el ultimo numero sin sacarlo
    public int peek(){
        if(pila.isEmpty()){
            throw new IllegalStateException("PILA VACIA");
        }
        return pila.peek();
    }

 //cantidad de numeros guardados
 public int size(){
    return pila.size();
 }   


 public void run(){
    System.out.println("1.registro de numeros");

    StackEjercicio1 registro = new StackEjercicio1();
    registro.push(4);
    registro.push(7);
    System.out.println("peak"+registro.peek());
    System.out.println("pop"+registro.pop());
    System.out.println("size"+registro.size());


    //pop y peek sobre pila vacia

    StackEjercicio1 pilaVacia = new StackEjercicio1();
    try{
        pilaVacia.pop();
    }catch(IllegalStateException e){
        System.out.println("pop"+e.getMessage());

    }

    try{
        pilaVacia.peek();
    }catch(IllegalStateException e){
        System.out.println("peek"+e.getMessage());
    }

    //caso adicional
     StackEjercicio1 extra = new StackEjercicio1();
        extra.push(10);
        extra.push(20);
        System.out.println("extra pop: " + extra.pop());
        System.out.println("extra pop: " + extra.pop());
        try {
            extra.pop();
        } catch (IllegalStateException e) {
            System.out.println("(extra) pop: " + e.getMessage());
        }
        System.out.println("extra size: " + extra.size());

        System.out.println();
    
 }

    
    
}
