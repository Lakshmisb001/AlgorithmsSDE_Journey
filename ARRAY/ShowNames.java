//package ARRAY;

public class ShowNames {

    static void showname(String...names)
    {
      for(String x : names)
      {
          System.out.println(x);
      }
    }
    public static void main(String[] args)
    {
        System.out.println("Team memebers name are "); 
        showname("Lakshmi","jaya","Meghana","Inchara","pritu","Rakshita");
    }
}
