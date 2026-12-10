package lineales;

import java.util.Stack;
import models.Persona;

public class StackEjemplos {

    public StackEjemplos() {
        runEjemplo1();
        runEjemplo2();
        runEjemplo3();
        runEjemplo4();
    }

    private void runEjemplo4() {
        System.out.println("Ejemplo 4: Validador");

        String c = "(()[]";
        Stack<Character> s = new Stack<Character>();
        boolean esValido = true;

        for(char chr : c.toCharArray()){
            if(chr == '(' || chr == '[' || chr == '{' ){
                s.push(chr);
            } else if (chr == ')' || chr == ']' || chr == '}'){
                if(s.isEmpty()){
                    esValido = false;
                    break;
                }
            }
            
        }
        if(!s.isEmpty()){
            esValido = false;
        }
        if (esValido){
            System.out.println("La cadena es valida");
        } else {
            System.out.println("La cadena no es valida");
        }
    }

    private void runEjemplo3() {
        System.out.println("Ejemplo 3: Stack con objetos");
        
        Stack<Persona> stack = new Stack<>();

        stack.push(new Persona(1, "Juan", 20));
        stack.push(new Persona(2, "María", 22));
        stack.push(new Persona(3, "Ana", 24));
        stack.push(new Persona(4, "Pedro", 25));
        stack.push(new Persona(5, "Luis", 30));

        System.out.println("Stack\t" + stack);
        Persona p = stack.pop();
        stack.pop();
        System.out.println(stack.pop());
        Persona p2 = stack.peek();
        stack.push(p);
        System.out.println("Size\t" + stack.size());
        
    }

    private void runEjemplo1() {
        
        System.out.println("Ejemplo 1: Stack con arreglo");

        int[] stack = new int[5];
        int size = 0;

        stack[size++] = 10;
        stack[size++] = 20;
        stack[size++] = 30;

        System.out.println("Top: " + stack[size - 1]);

        int value = stack[--size];

        System.out.println("Popped: " + value);
        System.out.println("New Top: " + stack[size - 1]);
        System.out.println("Stack size: " + size);
        System.out.println("Stack contents: " + stack.length);
    }
    
    private void runEjemplo2() {
        System.out.println("Ejemplo 2: Stack");

        Stack<Integer> stack = new Stack<>();
        int size = 0;

        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);
        stack.push(50);
        size += 5;

        System.out.println("Size\t" + size);
        System.out.println("Top\t" + stack.peek());
        System.out.println("Size\t" + stack.size());
        System.out.println("Top\t" + stack.pop());
        System.out.println("Size\t" + stack.size());
        System.out.println("Stack\t" + stack);


    }
}
