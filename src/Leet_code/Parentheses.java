package Leet_code;

import java.util.*;

public class Parentheses
{
	public static List<Integer> diffwaysTocomppute(String expression)
	{
		List<Integer> result = new ArrayList<>();
		for(int i = 0; i < expression.length(); i++)
		{
			char ch = expression.charAt(i);
			if(ch == '+' || ch == '-' || ch == '*')
			{
				String left = expression.substring(0, i);
				String right = expression.substring(i + 1);
				List<Integer> leftResults =  diffwaysTocomppute(left);
				List<Integer> rightResults = diffwaysTocomppute(right);
				
				for (int a : leftResults)
				{
					for (int b : rightResults)
					{
						if(ch == '+')
						{
							result.add(a + b);
						}
						else if (ch == '-')
						{
							result.add(a - b);
						}
						else if (ch == '*')
						{
							result.add(a * b);
						}
					}
				}
			}
		}
		
		// Base case: Expression contains only a number
		if(result.isEmpty())
		{
			result.add(Integer.parseInt(expression));
		}
		return result;
	}
	public static void main(String args [])
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter expression: ");
		String expression = sc.nextLine();
		
		List<Integer> answer = diffwaysTocomppute(expression);
		
		System.out.println("Possible result: " + answer);
		
		sc.close();
	}
}