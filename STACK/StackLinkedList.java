package STACK;

 class Node {
    int data;
    Node next;

    Node(int data)
    {
        this.data = data;
        next = null;
    }
}

//we will not write isFull() method here beacuase no need to check this because
//linked list grow dynamically if full also oit will grow and insert
public class StackLinkedList {
    Node top;

    StackLinkedList()
    {
        top = null; //no node is creted
    }

    //push()
    public void push(int value)
    {
        Node newNode = new Node(value); //creted a node that should be inseretd
        newNode.next = top; //its holding heads address
        top = newNode; // head is now pointing to new node  head - 40 - 30 - 20 - 10

        System.out.println(value + "push");

    }

    //pop()
    public int pop()
    {
        if(isEmpty())
        {
            System.out.println("Stack is empty");
            return -1;
        }

        int value = top.data; // store value which is deleteing so that we dont lose data

        top = top.next; //this deletes first value

        return value; //temporarily we had stored value in variable which was deleted 
    }

    //peep(top element)
    public int peek()
    {
        if(isEmpty())
        {
            System.out.println("Stack is empty");
            return -1;
        }

        return top.data; // 30 is here because 40 was deleted
    }

    // peek at position
    //position starts from 1(top == position 1)

    public int peek(int position)
    {
        if(position <= 0)
        {
            System.out.println("Invalid Position");
            return -1;

        }

        Node temp = top;
        int count = 1 ; //count remember the position of temp

        while(temp != null && count < position)
        {
            temp = temp.next;
            count++;
        }
        if(temp == null)
        {
            System.out.println("Position does not exist");
            return -1;
        }
        return temp.data;
    }

    //isEmpty()
    public boolean isEmpty()
    {
        return top == null;
    }

    //display()
    public void display()
    {
        if(isEmpty())
        {
            System.out.println("Stack is empty");
            return ;
        }

        Node temp = top;

        while(temp != null)
        {
            System.out.println(temp.data);
            System.out.println("------");
            temp = temp.next;
        }
    }
}
