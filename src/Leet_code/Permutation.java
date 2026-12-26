package Leet_code;

import java.util.ArrayList;
import java.util.List;

public class Permutation
{
	public static List<List<Integer>> permute(int[] nums)
	{
		List<List<Integer>> result = new ArrayList<>();
		boolean[] used = new boolean[nums.length];
		backtrack(nums, used, new ArrayList<>(), result);
		return result;
	}
	private static void backtrack(
			int[] nums,
			boolean[] used,
			List<Integer> current,
			List<List<Integer>> result)
	{
		// Base case : Permutation is complete
		if(current.size() == nums.length)
		{
			result.add(new ArrayList<>(current));
			return;
		}
		// Try every card number
		for(int i = 0; i < nums.length; i++)
		{
			if(used[i])
			{
				continue;
			}
			// Choose
			used[i] = true;
			current.add(nums[i]);
			// Explore
			backtrack(nums, used, current, result);
			// Backtrack
			current.remove(current.size() - 1);
			used[i] = false;
		}
	}
	public static void main(String args [])
	{
		int[] nums = {1, 2, 3};
		List<List<Integer>> result = permute(nums);
		System.out.println("All permutation: ");
		for(List<Integer> permutation : result)
		{
			System.out.println(permutation);
		}
	}
	
}