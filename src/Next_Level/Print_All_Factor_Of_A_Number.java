package Next_Level;

public class Print_All_Factor_Of_A_Number {
	public static void main(String args []) {
		
		int n = 12;
		for (int i = 1; i <= n; i++) {
			if (n % i == 0) {
				System.out.print(i + " ");
			}
		}
	}

}
