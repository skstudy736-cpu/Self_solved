package Leet_code;

import java.util.Scanner;

public class Power_Of_Two
{
	public boolean ispoweroftwo(int n)
	{
		if (n <= 0)
		{
			return false;
		}
		while (n % 2 == 0)
		{
			n = n / 2;
		}
		return n == 1;
	}
	public static void main(String args [])
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a Number: ");
		int n = sc.nextInt();
		Power_Of_Two obj = new Power_Of_Two();
		boolean result = obj.ispoweroftwo(n);
		
		System.out.println("Is Power of Two: " +result);
		sc.close();
	}
}
