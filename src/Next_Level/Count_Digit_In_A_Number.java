package Next_Level;

public class Count_Digit_In_A_Number {
	
	public static void main(String args []) {
		int n = 123456789;
		int count = 0;
		while (n > 0) {
			count++;
			n /= 10;
		}
		System.out.println(count);
	}

}
