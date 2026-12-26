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
		if(digit == null || digits.isEmpty())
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
		String letter = KEYPAD(digits.charAt(index) - '0');
		
	}
}