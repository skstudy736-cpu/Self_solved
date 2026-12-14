package Algorithm;

import java.util.Scanner;

public class Search1
{
	public static void main(String args [])
	{
		Scanner sc = new Scanner(System.in);
		int[] arr = {10, 20, 30, 50, 60, 70, 80, 87};
		
		System.out.print("Enter Serching element:- ");
		int target = sc.nextInt();
		
		int low = 0;
		int high = arr.length - 1;
		
		while (low <= high)
		{
			int mid = low + (high - low) / 2;
			
			if(arr[mid] == target)
			{
				System.out.println("Found");
				break;
			}
			else if (arr[mid] < target)
			{
				low = mid + 1;
			}
			else
			{
				high = mid - 1;
			}
		}
		
		
	}
}
