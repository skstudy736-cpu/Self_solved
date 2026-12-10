package Leet_code;

import java.util.Scanner;

public class Pow_X_N
{
	public double mypow(double x, int n)
	{
		long power = n;
		if(power < 0)
		{
			x = 1 / x;
			power = -power;
		}
		double ans = 1.0;
		while (power > 0)
		{
			if (power % 2 == 1)
			{
				ans = ans * x;
			}
			x = x * x;
			power = power / 2;
		}
		return ans;
	}
	public static void main(String args [])
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Number x: ");
		double x = sc.nextDouble();
		System.out.print("Enter power n: ");
		int n = sc.nextInt();
		
		Pow_X_N obj = new Pow_X_N();
		double result = obj.mypow(x,n);
		System.out.println("Power of " + x + ": " +result);

		sc.close();
	}
}
