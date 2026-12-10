package Recursion;

import java.util.ArrayList;

public class SubSet_Generation {
	static void generateSubsets(int[] arr, int index, ArrayList<Integer>current) {
		
		// Base condition
		if (index == arr.length) {
			System.out.println(current);
			return;
		}
		
		// STEP 1: INCLUDE the current element
		current.add(arr[index]);
		
		// STEP 2: EXPLORE the include decision
		generateSubsets(arr, index + 1, current);
		
		// STEP 3: UNDO the include decision
		current.remove(current.size() - 1);
		
		// STEP 4: EXCLUDE the current Element
		generateSubsets(arr, index + 1, current);
	}
	
	public static void main(String args []) {
		int[] arr = {1, 2, 3};
		ArrayList<Integer>current = new ArrayList<>();
		
		System.out.println("All possible Subsets: ");
		generateSubsets(arr, 0, current);
		}
	}
