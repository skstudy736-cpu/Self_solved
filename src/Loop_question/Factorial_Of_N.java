package Loop_question;

public class Factorial_Of_N {
	
	public static void main(String args []) {
		int n = 4;
		int  fact = 1;
		
		for (int i = 1; i <= n; i++) {
			fact *= i;
		}
		System.out.println(fact);
	}

}
