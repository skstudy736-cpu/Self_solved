package Leet_code;

import java.util.Scanner;

public class kthGramm
{
	public static int kthGrammer(int n, int k)
	{
		int count = 0;
		int num = k - 1;
		while (num > 0)
		{
			count += num%2;
			num = num/2;
		}
		return count % 2;
	}
	public static void main(String args [])
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter row Number(n): ");
		int n = sc.nextInt();
		
		System.out.print("Enter position(k): ");
		int k = sc.nextInt();
		
		// Declaration of result
		int result = kthGrammer(n, k);
		
		System.out.print("k-th Symbol: " +result);
		
		sc.close();
	}
}