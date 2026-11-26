package LINKEDLIST;

public class SinglyLinkedList
{  
    static Node inserAtMiddle(int value,Node head , int key)
    {
        Node newNode = new Node();
        newNode.data = value;
        newNode.next = null;

        if(head == null)
        {
            return head;
        }
        if(head.data == key)
        {
            newNode.next = head.next;  // New node points to the node that was originally after head
            head.next = newNode;       // Head now points to the new node
            return head;               // Return head because head itself has not changed
        }
        Node temp = head;
        while(temp != null && temp.data != key)
        {
           temp = temp.next;
        }
        if(temp == null)
        {
           return head; 
        }
        newNode.next = temp.next;
        temp.next = newNode;
         
        return head;
    }

    static Node insertAtEnd(int value,Node head)
    {
        Node lastNode = new Node();
        lastNode.data = value;
        lastNode.next = null;

        if(head == null)
        {
            return lastNode;
        }
    

        // this code is not needed to separately because 
        // its work can be done in below code it written just to understand the testcases
        // if(head.next == null)  
        // {
        //     head.next.next = lastNode;
        //     return head;
        // }

        Node CurrentLastNode = head;
        while(CurrentLastNode.next != null)
        {
            CurrentLastNode = CurrentLastNode.next;
        }   
            CurrentLastNode.next = lastNode;
        
        return head;
    }

    static void printList(Node head)
    {
        Node temp = head;
        System.out.print("\n head ->");
        while(temp != null)
        {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.print(" null");
    }
    public static Node insertAtStart(int value , Node currentHead)
    { 
        //creation of new Node
        Node newNode = new Node();
        newNode.data = value;
        newNode.next = null;
        
        // Test case-1 - head is null or list is empty

        // if(currentHead == null)
        // {
        //     return newNode;
        // }
        // else
        // {
        //     // // test case -2 list is not empty or there are one or more nodes
        //     newNode.next = currentHead;
        //     return newNode;

        // }
        
        if(currentHead != null)
         {
           newNode.next = currentHead;
           //currentHead = newNode;  // not needed beacause we are returning newNode to the head directly
         }

         return newNode;
    }

     public static void main(String[] args) {

        Node head = null;
        printList(head);
        

        //Method invocation
        head = insertAtStart(100 , head) ;
        printList(head);
       
            
        head = insertAtStart(101 , head) ;
        head = insertAtStart(102 , head) ;
        head = insertAtStart(103 , head) ;
        head = insertAtStart(104 , head) ;
        printList(head);
    

        head = insertAtEnd( 105, head);
        printList(head);

        head = insertAtEnd( 106, head);
        head = insertAtEnd( 107, head);
        head = insertAtEnd( 108, head);
        printList(head);

        head = inserAtMiddle(109 ,head ,104);
        printList(head);

    }

}