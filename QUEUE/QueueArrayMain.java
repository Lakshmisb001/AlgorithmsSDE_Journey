package QUEUE;

public class QueueArrayMain {
    public static void main(String[] args)
    {
        QueueArray queue = new QueueArray(6);
         
        System.out.println("\n------");
        System.out.println("Initially");
        System.out.println("------");

        queue.display();
        System.out.println();
        System.out.println("is Empty : " + queue.isEmpty());

       System.out.println("\n------");
       System.out.println("enqueue operation");
       System.out.println("------");

       queue.enqueue(10);
       queue.enqueue(20);
       queue.enqueue(30);
       queue.enqueue(40);
       queue.enqueue(50);

       queue.display();

       System.out.println("\n------");
       System.out.println("First elemenet");
       System.out.println("------");

       System.out.println(queue.first());

       System.out.println("\n------");
       System.out.println("last element");
       System.out.println("------");

       System.out.println(queue.last());

       

       System.out.println("\n------");
       System.out.println("dequeue operation");
       System.out.println("------");

       System.out.println("dequeue element : " + queue.dequeue());

       System.out.println();

       System.out.println("First after Elemenet : " + queue.first());

       System.out.println("last after Elemenet : " + queue.last());

       queue.display();

       System.out.println("deleteing remaining : ");

       queue.dequeue();
       queue.dequeue();
       queue.dequeue();
       queue.dequeue();

       System.out.println();

       queue.display();


       System.out.println("queue isEmpty : " + queue.isEmpty());

       queue.dequeue();

       System.out.println("First Elemenet : " + queue.first());

       System.out.println("last Elemenet : " + queue.last());

    }
}
