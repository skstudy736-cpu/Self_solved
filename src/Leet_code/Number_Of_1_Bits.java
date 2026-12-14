package Leet_code;

import java.util.Scanner;

public class Number_Of_1_Bits 
{
	public long hamingweight(long n)
	{
		long count = 0;
		while(n != 0)
		{
			if(n % 2 == 1)
			{
				count++;
			}
			n = n >>> 1;
		}
		return count;
	}
	
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a Number:- ");
		long n = sc.nextLong();
		Number_Of_1_Bits obj = new Number_Of_1_Bits();
	    long result = obj.hamingweight(n);
		System.out.println("Number of 1 Bits: " +result);
		sc.close();
	}
}