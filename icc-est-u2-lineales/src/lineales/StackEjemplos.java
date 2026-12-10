package lineales;

import java.util.Stack;

import models.Person;

public class StackEjemplos {
    public StackEjemplos(){
        runEjemplo1();
        runEjemplo2();
        runEjemplo3();
        runEjemplo4();
    }


//ejemplo tarea true or false

    private void runEjemplo4() {
        System.out.println("\nE4 -> validador ");
        
        String cadena = "{[()]}";
        boolean valido =true;

        Stack <Character> s = new Stack<>();
        for (char c : cadena.toCharArray()) {

            if(c == '('|| c == '[' || c == '{' ){
                s.push(c);

            
            
        }

        if(c ==')'|| c ==']'|| c =='}'){
            if(s.isEmpty()){
                valido=false;
                break;

                
                
            }
            char u = s.pop();

            if(c==')'&& u!='('||c==']'&& u!='['||c=='}'&&u!='{'){
                valido=false;
                break;
            }


            
        }
        
        

        }

        if(valido&&s.isEmpty()){
            System.out.println(true);
        }else{
            System.out.println(false);
        }
        

    

    }



    private void runEjemplo3() {
        System.out.println("\nE3 -> stack de objetos");
        Stack<Person> stack= new Stack<>();

        stack.push(new Person(1,"juan",20));
        stack.push(new Person(2,"maria",22));
        stack.push(new Person(3,"ana",24));
        stack.push(new Person(4,"pedro",25));
        stack.push(new Person(4,"juan",30));

        System.out.println("pila\t" +stack);
        Person p = stack.pop();
        stack.pop();
        System.out.println(stack.pop());
        Person p2 = stack.peek();
        stack.push(p);
        System.out.println("tamanio\t"+stack.size());

    }



    private void runEjemplo2() {

        System.out.println("\nE2-> stack ");
        Stack<Integer> stack= new Stack<>();

        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);
        stack.push(50);

        System.out.println("tamanio\t"+stack.size());
        System.out.println("tope\t"+stack.peek());
        System.out.println("tamanio\t"+stack.size());
        System.out.println("tope\t"+stack.pop());
        System.out.println("tamanio\t"+stack.size());
        System.out.println("pila\t"+stack);
        
    }



    private void runEjemplo1() {
        System.out.println("E1-stack con arreglo");

        int[] stack = new int[5];
        int size=0;

        stack[size++]=10;
        stack[size++]=20;
        stack[size++]=30;

        //peak
        System.out.println("top " +stack[size-1]);

        //pop
        int value= stack[--size];
        System.out.println("Saque -> "+value);
        System.out.println("New top -> "+stack[size-1]);
        System.out.println("Tamanio-> "+size);
        System.out.println("Tamanio -> "+stack.length);
        
        
    }

    
    
}
