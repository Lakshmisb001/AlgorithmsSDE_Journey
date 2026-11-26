public class demo1 {
    public static void main(String[] args){
        byte value = 127;
        System.out.println(value);
        value++;
        System.out.println(value);



        // below code it works with 2's complimnet beacuse it doest allow to integer overflow and it is wrapping back
        int x = -5;
        int y = 5;
        System.out.println("Bin"+Integer.toBinaryString(x));
        System.out.println("Bin"+Integer.toBinaryString(y));

      
       

    }
}
