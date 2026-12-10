package Recursion;

import java.util.Scanner;

public class Array_Deletion_Example
         {
	public static void main(String args []) 
	{
		System.out.println("Enter size array: ");
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] b = new int[n];
		System.out.println("Enter " +n+ " no. of Emements: ");
		for(int i = 0; i < n; i++)
		{
			b[i] = sc.nextInt();
		}
		int i, pos = 2;
		for(i = pos + 1; i < n; i++)
		{
			b[i - 1] = b[i];
		}
		b[n - 1] = 0;
		System.out.println("After Delection, Array is: ");
		for(i = 0; i < n - 1; i++)
			System.out.print(b[i] + " ");
		sc.close();
	}
}
