package Leet_code;

import java.util.ArrayList;
import java.util.List;

public class SubSet2
{
	public static List<List<Integer>> subset(int[] nums)
	{
		List<List<Integer>> result = new ArrayList<>();
		backtrack(0, nums, new ArrayList<>(), result);
		return result;
	}
	private static void backtrack(
			int index,
			int[] nums,
			List<Integer> current,
			List<List<Integer>> result)
	{
		// Base case
		if(index == nums.length)
		{
			result.add(new ArrayList<> (current));
			return;
		}
		// Choice 1 : Include current element
		current.add(nums[index]);
		backtrack(index + 1, nums, current, result);
		// Backtrack : Remove current element
		current.remove(current.size() - 1);
		// Choice 2 : Exclude current element
		backtrack(index + 1, nums, current, result);
	}
	
	public static void main(String args [])
	{
		int[] nums = {1, 2, 3};
		List<List<Integer>> result = subset(nums);
		System.out.println("All subsets: ");
		for(List<Integer> subset : result)
		{
			System.out.println(subset);
		}
	}
			
}