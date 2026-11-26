package CHAR_ARRAY;

public class DemoStrArr {
    public static void main(String[] args)
    {
        //prints text as it is
        char[] temp = {'A' ,'B'};
        System.out.println(temp);

        //String also  prints text as its object
        String name="java";
        System.out.println(name);

        //int array gives address as per the disign by java developers 
        int[] numbers = {1,2,3};
        System.out.println(numbers);

        //emoji length - it gives Number of UTF-16 code points as output that is length of emoji
        String emoji ="☺️";
        System.out.println(emoji.length());



    }
}
