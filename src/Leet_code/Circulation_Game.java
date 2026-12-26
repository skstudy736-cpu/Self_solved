package Leet_code;

import java.util.Scanner;

public class Circulation_Game
{
	public static int findTheWinner(int n, int k)
	{
		int Winner = 0;
		for (int i = 1; i <= n; i++)
		{
			Winner = (Winner + k) % i;
		}
		return Winner + 1;
	}
	public static void main(String args [])
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter number of Friends(n): ");
		int n = sc.nextInt();
		
		System.out.print("Enter counting Number(k): ");
		int k = sc.nextInt();
		
		
		int result = findTheWinner(n, k);
		
		System.out.println("The Winner is Friend: " +result);
	}
}