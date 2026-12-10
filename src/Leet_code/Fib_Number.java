package Leet_code;

import java.util.Scanner;

public class Fib_Number 
{
	public int fib(int n)
	{
		if(n <= 1)
		{
			return n;
		}
		return fib(n - 1) + fib(n - 2);
	} 
	public static void main(String args [])
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter n: ");
		int n = sc.nextInt();
		
		Fib_Number obj = new Fib_Number();
		System.out.println("Fibonacci Number: " + obj.fib(n));
		sc.close();
	}
}