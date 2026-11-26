package STACK;

public class BraceProblem {

    static boolean isBalancedExpression(String exp)
    {
        if(exp == null)       
        return false;

        MyStack myStack = new MyStack(exp.length());
        boolean isBalanaced = true;; // cout judge

        //Read one char at a time from exp
        //loop start = 0; end = len 
        for(int i = 0; i < exp.length() ; i++) // police find the evidence 
        {
            char ch  = exp.charAt(i);
            if(ch == '(')
            {
              myStack.push(ch);
              continue;
            }
            else if(ch == ')')
            {
               if(myStack.peek() == -1)
               {
                 isBalanaced = false;
                 break;
               }
               myStack.pop();
            }
        }

        if(myStack.peek() == -1)
        {
            isBalanaced = false;
        }
        return isBalanaced;
    }
    public static void main(String[] args)
    {
        String exp = "(((()))";
        System.out.println(isBalancedExpression(exp));

    }
}
