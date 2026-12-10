package src.lineales;

public class StackEjemplos {
    public StackEjemplos(){
        runEjemplo1();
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
