package Recursion;

import java.util.Scanner;

public class Array_Updation_Example 
{
	public static void main(String args [])
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Array Size: ");
		int n = sc.nextInt();
		int[] b = new int[n];
		System.out.println("Enter "+n+ " no. of elements: ");
		for(int i = 0; i < n; i++)
		{
			b[i] = sc.nextInt();
		}
		
		int i, pos = 2, data = 42;
		b[pos] = data;
		System.out.println("After Updation Elements: ");
		for(i = 0; i < n; i++)
		{
			System.out.print(b[i] + " ");
		}
		sc.close();
	}
}