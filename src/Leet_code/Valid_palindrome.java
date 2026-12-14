package Leet_code;

import java.util.Scanner;

public class Valid_palindrome 
{
	public boolean ispalindrome(String s)
	{
		int left = 0;
		int right = s.length() - 1;
		while(left < right)
		{
			// Skip non-alphanumeric character from left
			while(left < right && !Character.isLetterOrDigit(s.charAt(left)))
			{
				left++;
			}
			// Skip non-alphanumeric character from right
			while(left < right && !Character.isLetterOrDigit(s.charAt(right)))
			{
				right--;
			}
			// Compare character without case sensitive
			 if (Character.toLowerCase(s.charAt(left)) !=
		                Character.toLowerCase(s.charAt(right)))
			 {
				 return false;
			 }
			 left++;
			 right--;
		}
		return true;
	}
	
	public static void main(String args [])
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a String:- ");
		
		String s = sc.nextLine();
		
		Valid_palindrome obj = new Valid_palindrome();
		boolean result = obj.ispalindrome(s);
		System.out.println("Is Palindrome: " +result);
		sc.close();
	}
}
