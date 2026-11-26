package Next_Level;

public class Sum_Of_Digit_Of_n {
	public static void main(String args []) {
		int n = 1234;
		int sum = 0;
		
		while (n > 0) {
			int digit = n % 10;
			sum += digit;
			n /= 10;
		}
		System.out.println(sum);
	}

}
