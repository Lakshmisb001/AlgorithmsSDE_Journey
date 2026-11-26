package LearnStrings;

//Leetcode 557
public class ReverseWord {
    public static void main(String[] args)
    {
        char[] ch = {'L' ,'e', 't' ,'\'','s' ,' ' ,'c' ,'o','d','e'};
        System.out.println(ch);
        int start = 0;
        for(int end = 0; end <= ch.length ; end++)
        {
            if(end == ch.length || ch[end] == ' ')
            {
            int left = start;
            int right = end - 1;
            while(left < right)
            {
                char temp = ch[left];
                ch[left] = ch[right];
                ch[right] = temp;

                left++;
                right--;
            }
            start = end+1; // this is for next word start is set
        }
    }
    
      System.out.println("Reversed word");
      for(char x : ch)
      {
        System.out.print(x);
      }



    }
}
