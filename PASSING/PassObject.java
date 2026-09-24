package PASSING;

public class PassObject {

    static void update(int b[])
    {
        b[0] = 100; // 100,20,30,40

        System.out.println("Inside update :" + b[0] );
    }
    public static void main(String[] args)
    {
        int a[] = {10,20,30,40}; // 1000
        System.out.println("Before method call:" + a[0] ); // 10,20,30,40

        update(a);

        System.out.println("After method call:" + a[0] );
    }
}
