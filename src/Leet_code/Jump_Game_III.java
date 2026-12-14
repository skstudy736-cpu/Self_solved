package Leet_code;

import java.util.Scanner;

public class Jump_Game_III 
{
	public boolean canReach(int[] arr, int Start)
	{
		boolean[] visited = new boolean[arr.length];
		return dfs(arr, Start, visited);
	}
	public boolean dfs(int[] arr, int index, boolean[] visited) 
	{
		// Check array boundaries
		if(index < 0 || index >= arr.length)
		{
			return false;
		}
		// Avoid visiting the same index again
		if(visited[index])
		{
			return false;
		}
		// Target Found 
		if(arr[index] == 0)
		{
			return true;
		}
		// Mark Current index visited  
		visited[index] = true;
		
		// Jump left or right
		int left = index - arr[index];
		int right = index - arr[index];
		
		return dfs(arr, left, visited) ||
		
		dfs(arr, right, visited);
	}
	public static void main(String args [])
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter array Size:- ");
		int n = sc.nextInt();
		int[] arr = new int[n];
		
		System.out.println("Enter array  elements:- ");
		for(int i = 0; i < n; i++)
		{
			arr[i] = sc.nextInt();
		}
		System.out.print("Enter Starting index:- ");
		int Start = sc.nextInt();
		
		Jump_Game_III obj = new Jump_Game_III();
		boolean result = obj.canReach(arr, Start);
		System.out.println("Can Reach Zero: " +result);
		
		sc.close();
	}
}
