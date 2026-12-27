package Leet_code;

import java.util.ArrayList;
import java.util.List;

public class Combination_Of_Phone
{
	private static final String[] KEYPAD = {
			"",                   //  0
			"",                  //  1
			"abc",              //  2
			"def",             //  3
			"ghi",            //  4
			"jkl",           //  5
			"mno",          //  6
			"pqrs",        //  7
			"tuv",        //  8
			"wxyz"       //  9
	 };
	public static List<String> letterCombination(String digits)
	{
		List<String> result = new ArrayList<>();
		if(digits == null || digits.isEmpty())
		{
			return result;
		}
		
		backtrack(0, digits, new StringBuilder(), result);
		return result;
	}
	private static void backtrack(
			int index,
			String digits,
			StringBuilder current,
			List<String> result)
	{
		// Base case
		if(index == digits.length())
		{
			result.add(current.toString());
			return;
		}
		
		// Get letter for current digit
		String letter = KEYPAD[digits.charAt(index) - '0'];
		for(int i = 0; i < letter.length(); i++)
		{
			// Choose
			current.append(letter.charAt(i));

			// Explore
			backtrack(index + 1, digits, current, result);

			// Backtrack
			current.deleteCharAt(current.length() - 1);
		}
	}
	public static void main(String args [])
	{
		String digits = "23";
		List<String> result = letterCombination(digits);
			System.out.println("Letter combination: ");
			System.out.println(result);
	}
}