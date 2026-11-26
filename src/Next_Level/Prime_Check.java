package Next_Level;

public class Prime_Check {
	public static void main(String args []) {
		
		int n = 7;
		boolean prime = true;
		if (n <= 1) {
			prime = false;
		}
		for (int i =2; i * i <= n; i++) {
			if (n %i == 0) {
				prime = false;
				break;
			}
		}
		System.out.println(prime ? "Prime" : "Not-Prime");
	}

}
