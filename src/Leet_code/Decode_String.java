5package Leet_code;

import java.util.Stack;

public class Decode_String 
{
	public static String decodeString(String s)
	{
		Stack<Integer> countStack = new Stack<>();
		Stack<StringBuilder>StringStack = new Stack<>();
		
		int k = 0;
		StringBuilder current = new StringBuilder();
		for(char ch : s.toCharArray()) 
		{
			if(Character.isDigit(ch))
			{
				k = k * 10 + (ch - '0');
			}
			else if(ch == '[')
			{
				countStack.push(k);
				StringStack.push(current);
				k = 0;
				current = new StringBuilder();
			}
			else if(ch == ']')
			{
				int repeat = countStack.pop();
				StringBuilder previous = StringStack.pop();
				
				for(int i = 0; i < repeat; i++)
				{
					previous.append(current);
				}
				current = previous;
			}
			else
			{
				current.append(ch);
			}
		}
		return current.toString();
	}
	public static void main(String args [])
	{
		String s = "3[b2[c]]";
		String result = decodeString(s);
		System.out.println("Decoded string: " +result);
	}
}