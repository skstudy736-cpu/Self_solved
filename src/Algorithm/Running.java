package Algorithm;

import java.util.Scanner;

public class Running
{
	public static void main(String args [])
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter Number a: ");
		int a = sc.nextInt();
		
		System.out.print("Enter Nummber b: ");
		int b = sc.nextInt();
		
		int sum = a + b;
		
		System.out.println(sum);
		
		sc.close();
	}
}
