package STACK;

public class StackMain {

    public static void main(String[] args)
    {
      // onject creation
            Stack stack = new Stack(5);//--> needs constructor
            System.out.println("Is Empty : " + stack.isEmpty());
            stack.push(10);
            stack.push(20);
            stack.push(30);
            stack.push(40);
            stack.push(50);

            System.out.println("--------------");
            stack.display();

            System.out.println("Top Element: " + stack.StackTop());

            System.out.println("Element at Pos1 : " + stack.peek(1));
            System.out.println("Element at Pos2 : " + stack.peek(2));
            System.out.println("Element at Pos3 : " + stack.peek(3));
            System.out.println("Element at Pos4 : " + stack.peek(4));
            System.out.println("Element at Pos5 : " + stack.peek(5));

            System.out.println();

            System.out.println("Deleted" + stack.pop());
            System.out.println("Deleted" + stack.pop());

            System.out.println();
            stack.display();

            System.out.println();



        }



    
}
