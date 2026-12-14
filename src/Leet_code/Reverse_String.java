package Leet_code;

import java.util.Arrays;
import java.util.Scanner;

public class Reverse_String
{
	public void reverseString(char[] s)
	{
		int left = 0;
		int right = s.length - 1;
		while (left < right)
		{
			// Swap Characters
			char temp = s[left];
			s[left] = s[right];
			s[right] = temp;
			
			// Move pointer
			left++;
			right--;
		}
	}
	public static void main(String args [])
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter a String:- ");
		String str = sc.nextLine();
		char[] s = str.toCharArray();
		Reverse_String obj = new Reverse_String();
		obj.reverseString(s);
		System.out.println("Reversed String: " +Arrays.toString(s));
		
		sc.close();
	}
}
