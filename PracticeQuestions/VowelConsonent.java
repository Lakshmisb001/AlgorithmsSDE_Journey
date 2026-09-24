import java.util.*;
public class VowelConsonent {
    static void check(char character)
    {
      if(character == 'A' || character == 'E' || character == 'I' ||
      character == 'O' || character == 'U' ||
      character == 'a' || character == 'e' || character == 'i' ||
      character == 'o' || character == 'u')
        System.out.println("Vowel");
     else
        System.out.println("Consenent");
     
    }
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Chaacter");
        char character = sc.next().charAt(0);
        check(character);
    }
}
