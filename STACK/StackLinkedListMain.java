package STACK;

public class StackLinkedListMain {

    public static void main(String[] args)
    {
       StackLinkedList stack = new StackLinkedList();

       System.out.println("\n------");
       System.out.println("Initially");
       System.out.println("------");

       stack.display();
       System.out.println();
       System.out.println("is Empty : " + stack.isEmpty());

       System.out.println("\n------");
       System.out.println("Push operation");
       System.out.println("------");

       stack.push(10);
       stack.push(20);
       stack.push(30);
       stack.push(40);
       stack.push(50);

       stack.display();

       System.out.println("\n------");
       System.out.println("Peek top elemenet");
       System.out.println("------");

       System.out.println("Top Elemenet : " + stack.peek());

       System.out.println("\n------");
       System.out.println("Peek by position");
       System.out.println("------");

       System.out.println(" positon 1 :  " + stack.peek(1) );
       System.out.println(" position 2 :  " + stack.peek(2) );
       System.out.println(" position 3 :  " + stack.peek(3) );
       System.out.println(" position 4 :  " + stack.peek(4) );
       System.out.println(" position 5 :  " + stack.peek(5) );
       System.out.println(" position 6 :  " + stack.peek(6) );

       System.out.println("\n------");
       System.out.println("pop operation");
       System.out.println("------");

       System.out.println("poped element : " +stack.pop());

       System.out.println();

       stack.display();

       System.out.println("\n------");
       System.out.println("Top after pop");
       System.out.println("------");

       System.out.println("Top Elemenet : " + stack.peek());

       System.out.println("\n------");
       System.out.println("Top after pop");
       System.out.println("------");

       System.out.println(stack.pop());
       System.out.println(stack.pop());
       System.out.println(stack.pop());
       System.out.println(stack.pop());


       System.out.println();

       stack.display();

       System.out.println("Is empty :  " + stack.isEmpty());

       System.out.println();

       System.out.println("try one more pop");

       System.out.println(stack.pop());

       System.out.println();

       System.out.println("Try peek on empty stack");

       System.out.println(stack.peek());

    }
    
}
