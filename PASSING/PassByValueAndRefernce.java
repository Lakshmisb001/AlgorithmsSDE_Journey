package PASSING;

public class PassByValueAndRefernce {
    // pass by reference
    static void MakeItHalf(Data myData)
    {
      myData.number = myData.number/2;
    }
    
  // pass by value
   static int MakeItHalf(int num)
    {
        num = num/2;
        return num;
    }
     
    public static void main(String[] args)
    {
      // pass by value
       int number = 10;
       int result = MakeItHalf(number);
       System.out.println(result);
      
       // pass by refernce
       Data newData = new Data();  // we created Data.java file and creted data class to pass by refernce in this same folder 
       newData.number = 100;
       MakeItHalf(newData);
       System.out.println(newData.number);
    }
}
