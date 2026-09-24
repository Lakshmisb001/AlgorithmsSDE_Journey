//package OPERATORS;

public class BitwiseOperators {
    public static void main(String[] args) {

        int x = 10;
        int y = 6;

        System.out.println("AND: " + (x & y));
        System.out.println("OR: " + (x | y));
        System.out.println("XOR: " + (x ^ y));
        System.out.println("NOT Y: " + (~y));

        System.out.println("Left Shift");

        int a = 10;
        System.out.println("Shift by 1 place: " + (a << 1));
        System.out.println("Shift by 2 places: " + (a << 2));
        System.out.println("Shift by 3 places: " + (a << 3));

        System.out.println("Right Shift");

        int b = 50;
        System.out.println("Shift by 1 place: " + (b >> 1));
        System.out.println("Shift by 2 places: " + (b >> 2));
        System.out.println("Shift by 3 places: " + (b >> 3));

        System.out.println("Unsigned Right Shift");

        int c = -10;
        System.out.println("Shift by 1 place: " + (c >>> 1));
        System.out.println("Shift by 2 places: " + (c >>> 2));
        System.out.println("Shift by 3 places: " + (c >>> 3));
    }
}