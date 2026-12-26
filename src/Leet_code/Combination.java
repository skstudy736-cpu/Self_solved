package Leet_code;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Combination
{
	public static List<List<Integer>> combinationsum(int[] candidates, int target)
	{
		List<List<Integer>> result = new ArrayList<>();
		Arrays.sort(candidates);
		backtrack(0, candidates, target, new ArrayList<>(), result);
		return result;
	}
	private static void backtrack(
			int startIndex,
			int[] candidates,
			int remaining,
			List<Integer>current,
			List<List<Integer>> result)
	{
		// Base case : Target reached
		if(remaining == 0)
		{
			result.add(new ArrayList<>(current));
			return;
		}
		// Try candidates
		for(int i = startIndex; i < candidates.length; i++) 
		{
			// pruning
			if(candidates[i] > remaining)
			{
				break;
			}
			// Choose
			current.add(candidates[i]);
			// Explore(i allow reuse of the same number)
			backtrack(
					i,
					candidates,
					remaining - candidates[i],
					current,
					result);
			// Backtrack
			current.remove(current.size() - 1);
		}
	}
	public static void main(String args [])
	{
		int[] candidates = {2, 3, 6, 7};
		int target = 7;
		List<List<Integer>> result = combinationsum(candidates, target);
		System.out.println("Combination sum: ");
		for(List<Integer> combination : result)
		{
			System.out.println(combination);
		}
	}
	
}