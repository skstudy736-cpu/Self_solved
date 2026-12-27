package Leet_code;

import java.util.ArrayList;
import java.util.List;

public class parentheses2 
{
   public List <String> generateParenthesis(int n)
   {
        List<String> result = new ArrayList<>();
        backtrack(result, "", 0, 0,  n);
        return result;
   }
   public void backtrack(List<String> result, String current, int open, int close, int n)
   {
        // Base condition
        if(current.length() == 2*n)
        {
            result.add(current);
            return;
        }
        // Add opening bracket
        if(open < n)
        {
            backtrack(result, current + "(", open + 1, close, n);
        }
        // Add closing bracket
        if(close < open)
        {
            backtrack(result, current + ")", open, close + 1, n);
        }
   }
   public static void main(String args [])
   {
    parentheses2 par = new parentheses2();
    int n = 3;
    List<String> output = par.generateParenthesis(n);
    System.out.println("Combination for n = " +n + ":");

    System.out.println(output);
   }
}