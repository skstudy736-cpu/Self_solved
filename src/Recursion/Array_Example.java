package Recursion;
   import java.util.Scanner;

public class Array_Example {
	public static void main(String args []) {
		
		int[] a = {10,20,30,40,50};
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Size of Array b: ");
		int n = sc.nextInt();
		int[] b = new int[n];
		
		System.out.println("Enter " +(n - 1) + " no. of elements: ");
		for(int i = 0; i < n - 1; i++)
		{
			b[i] = sc.nextInt();
		}
		int i, pos = 2, ele = 100;
		int arr[] = new int[6];
		for(i = 0; i < pos; i++)
			arr[i] = a[i];
		arr[i] = ele;
		for(i = pos; i < 5; i++)
			arr[i + 1] = a[i];
		System.out.println("\n After insertion, first array is: ");
		for(i = 0; i < 6; i++)
			System.out.print(arr[i] + " ");
		for(i= n - 2; i >= pos; i--)
			b[i + 1] = b[i];
		b[pos] = ele;
		System.out.println("\n After insertion, Second array is: ");
		for(i = 0; i < n; i++)
			System.out.print(b[i] + " ");
	sc.close();
	}

}
