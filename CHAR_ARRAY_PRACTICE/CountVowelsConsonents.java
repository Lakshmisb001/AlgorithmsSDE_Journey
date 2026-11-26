package CHAR_ARRAY_PRACTICE;

public class CountVowelsConsonents {
  
  public static int[] CountOfVowelsAndConsonents(char[] letters)
  {
    if(letters == null)
    {
      return null;
    }
    if(letters.length == 0)
    {
      return new int[]{0 ,0};
    }

    int Vowels = 0;
    int Consonents = 0;
    for(char ch : letters)
    {
      if((ch >= 'A' && ch <= 'Z') || (ch >= 'a' && ch <= 'z'))
     {
         if(ch =='a' || ch =='e' || ch =='i' || ch =='o' || ch =='u' || 
            ch =='A' ||ch =='E' || ch =='I' || ch =='O' || ch == 'U' )
          {
            Vowels++;
          }
          else
          {
            Consonents++;
          }
     }
    }
     return new int[] {Vowels , Consonents};
  }
       
    public static void main(String[] args)
    {
      char[] letters = {'a' , 'p' , 'p' ,'l' ,'e'};
      int[] result = CountOfVowelsAndConsonents(letters);
      if(result == null)
      {
        System.out.println("Invalid Array");
      }
      else{
        System.out.println("Voewls: " + result[0]);
        System.out.println("Consonenets: " + result[1]);
      }
      
    }
}
