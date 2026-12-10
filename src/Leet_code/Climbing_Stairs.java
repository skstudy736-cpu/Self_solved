package Leet_code;

import java.util.Scanner;

public class Climbing_Stairs
{
	public int climbstairs(int n) 
	{
		if (n <= 2)
		{
			return n;
		}
		int a = 1;
		int b = 2;
		
		for (int i = 3; i <= n; i++)
		{
			int c = a + b;
			a = b;
			b = c;
		}
		return b;
	}
	
	public static void main(String args [])
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter number of stairs: ");
		int n = sc.nextInt();
		
		Climbing_Stairs obj = new Climbing_Stairs();
		int result = obj.climbstairs(n);
		System.out.println("Total way: " + result);
		
		sc.close();
	}
}
