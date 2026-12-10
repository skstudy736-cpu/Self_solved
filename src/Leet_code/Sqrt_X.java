package Leet_code;

import java.util.Scanner;

public class Sqrt_X 

{
	public int mySqrt(int x) 
	{
		if (x < 2)
		{
			return x;
		}
		
		int low = 1;
		int high = x / 2;
		int ans = 0;
		
		while (low <= high) 
		{
			int mid = low + (high - low) / 2;
			
			if (mid <= x / mid)
			{
				ans = mid;
				low = mid + 1;
			} else {
				high = mid - 1;
			}
		}
		
		return ans;
	}
	
	public static void main(String args [])
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter x: ");
		int x = sc.nextInt();
		
		Sqrt_X obj = new Sqrt_X();
		
		
		int result = obj.mySqrt(x);
		
		System.out.println("Square Root: " + result);
		
		sc.close();
	}
}
