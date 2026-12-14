package External;

import java.util.Scanner;

public class Temp
{
	public static void main(String args [])
	{
		Scanner sc = new Scanner(System.in);
		
		int highest;
		
		System.out.print("Enter temp1:- ");
		int temp1 = sc.nextInt();
		
		System.out.print("Enter temp2:- ");
		int temp2 = sc.nextInt();
		
		if(temp1 > temp2)
			highest = temp1;
		
		else 
			highest = temp2;
		
		System.out.println("Highest Temperature:- " +highest);
		
		sc.close();
	}
}