package Leet_code;

import java.util.Scanner;

public class Fact 
{
	public int trailingzeroes(int n)
	{
		int count = 0;
		while (n >= 5)
		{
			n = n / 5;
			
			count = count + n;
		}
		return count;
	}
	public static void main(String args [])
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter n: ");
		int n = sc.nextInt();
		
		Fact obj = new Fact();
		int result = obj.trailingzeroes(n);
		
		System.out.println("Trailing Zeroes: " +result);
		
		
		sc.close();
	}
}