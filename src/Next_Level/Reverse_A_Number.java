package Next_Level;

public class Reverse_A_Number {
	public static void main(String args []) {
		
		
		int n = 1234;
		int reverse = 0;
		
		while (n > 0) {
			int digit = n % 10;
			reverse = reverse * 10 + digit;
			n /= 10;
		}
		System.out.println(reverse);
	}

}
