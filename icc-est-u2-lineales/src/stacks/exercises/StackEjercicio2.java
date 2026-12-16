package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackEjercicio2 {

    public String reverse(String text){
        if(text ==null){
            throw new IllegalStateException("cadena no puede ser nula");
        }
//asci menor o igual a 127
        Deque<Character> pila = new ArrayDeque<>();

        for(int i =0;i<text.length();i++){
            char c = text.charAt(i);

            if(c>127){
                throw new IllegalArgumentException("solo caracteres ascii");
            }
            pila.push(c);

        }
        //sacar las letra/salen al reves
        String resultado ="";
        while(!pila.isEmpty()){
            resultado= resultado+pila.pop();
        }
        return resultado;


    }

    public void run(){
        System.out.println("2.inversion de caracteres");
        System.out.println("Java->"+reverse("Java"));
        System.out.println("a b ->"+reverse("a b "));
        System.out.println("cadena vacia->"+reverse(""));

        //caso adicional
        System.out.println("hola Mundo->"+reverse("hola Mundo"));
        System.out.println();


    }
    
}
