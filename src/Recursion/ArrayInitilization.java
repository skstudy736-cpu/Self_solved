
package Recursion;

import java.util.Scanner;

public class ArrayInitilization {

    public static void main(String args[]) {

        int[] a = new int[5];
        int[] b = new int[4];

        // Array a: Static initialization
        a[0] = 10;
        a[1] = 20;
        a[2] = 30;
        a[3] = 40;
        a[4] = 50;

        // Array b: Dynamic initialization
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter 4 elements for array b:");

        for (int i = 0; i < 4; i++) {
            b[i] = sc.nextInt();
        }

        // Printing array a
        System.out.println("Array a elements are:");

        for (int i = 0; i < 5; i++) {
            System.out.print(a[i] + " ");
        }

        // Printing array b
        System.out.println("\nArray b elements are:");

        for (int i = 0; i < 4; i++) {
            System.out.print(b[i] + " ");
        }

        sc.close();
    }
}
