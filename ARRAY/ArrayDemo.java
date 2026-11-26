public class ArrayDemo
{
    public static void main(String[] args)
    {
        MyArry myArray = new MyArry();

        System.out.println("Initial Array");
        myArray.printElements();

        // ===================== Insertion =====================

        myArray.insertAtEnd(10);
        myArray.insertAtEnd(20);
        myArray.insertAtEnd(30);
        myArray.insertAtEnd(40);
        myArray.insertAtEnd(50);

        System.out.println("After Inserting 10 and 20 at the end");
        myArray.printElements();

        myArray.insertAtStart(5);

        System.out.println("After inserting 5 at start");
        myArray.printElements();

        myArray.InsertAtAnyPosition(2, 15);

        System.out.println("After inserting 15 At Position 2");
        myArray.printElements();

        // invalid positions
        myArray.InsertAtAnyPosition(-1, 99);
        myArray.InsertAtAnyPosition(7, 100);

        // ===================== Deletion =====================

        myArray.deleteFromEnd();

        System.out.println("After Deleting From End");
        myArray.printElements();

        myArray.deleteFromStart();

        System.out.println("After Deleting From Start");
        myArray.printElements();

        myArray.deleteFromAnyPosition(2);

        System.out.println("After deleting from any position");
        myArray.printElements();
    }
}