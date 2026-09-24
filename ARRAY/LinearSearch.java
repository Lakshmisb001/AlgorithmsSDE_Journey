package ARRAY;

public class LinearSearch {

     boolean search(int[] arr , int key)
    {
      for(int x : arr)
      {
        if(x == key)
        {
         return true;
        }
      }
      return false;
    }
    public static void main(String[] args)
    {
       int[] arr = {10,20,30,40,50};
        LinearSearch obj = new LinearSearch();
        System.out.println(obj.search(arr , 30)); // true
        System.out.println(obj.search(arr , 60)); // false
    }
}
