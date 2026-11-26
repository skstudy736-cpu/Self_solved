package Next_Level2;

public class Armstrong_Number {
	
	public static void main(String args []) {
		int n = 153;
		int original = n;
		int sum = 0;
		
		while (n > 0) {
			int digit = n % 10;
			sum += digit * digit * digit;
			n /= 10;
			
		}
		
		if (sum == original) {
			System.out.println("Armstrong Number");
		}else {
			System.out.println("Not Armstrong Number");
		}
	}

}
