package Recursion;

public class Tail_Recursion {
	
	static int sum(int n, int result) {
		if (n == 0)
			return result;
		return sum(n - 1, result + n);
		
	}
	public static void main(String args []) {
		System.out.println(sum(5,0));
	}

}
