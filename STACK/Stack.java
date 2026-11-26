package STACK;

public class Stack {
    int size; //object variable 
    int top;
    int[] stack;

    Stack(int size)
    {
        this.size = size; // current size or imporatance to constructor variable
        top = -1;
        stack = new int[size]; //Array creted aagiroda
    }

    //isEmpty()
    boolean isEmpty()
    {
        return top == -1;
    }

    //isFull()
    boolean isFull()
    {
        return top == size -1;
    }

    //push()
    void push(int value)
    {
        if(isFull())
        {
           System.out.println("Stack overflow");
           return;
        }

        top++;
        stack[top] = value;

        System.out.println(value + " Inserted into stack");
    }
    //pop()
    int pop()
    {
        if(isEmpty())
        {
           System.out.println("Stack is empty");
           return -1;
        }
        int value = stack[top];
        top--;
        return value;
    }

    //stackTop()
    int StackTop()
    {
        if(isEmpty())
        {
            System.out.println("Stack is empty");
            return -1;

        }
        return stack[top];
    }

    //peek()
    int peek(int position)
    {
        int index = top - position +1;
        if(index < 0 || index > top)
        {
            System.out.println("Invalid position");
            return -1;
        }
        return stack[index];

    }
    //display()
    void display()
    {
        if(isEmpty())
        {
            System.out.println("stack is empty");
            return;
        }
        System.out.println("stack elments are : ");

        for(int i = top; i >= 0 ; i--)
        {
            System.out.println(stack[i]);
        }
    }
}
