package Next_Level2;

public class Main {
	 static int factorial(int n) {
		// Base case
		 if (n == 0) {
		 return 1;
		 }
		 
		 //  Recursive case
		 return n * factorial(n - 1);
	}
	 public static void main(String args []) {
		 int result = factorial(12);
		 
		 System.out.println(result);
	 }

}
