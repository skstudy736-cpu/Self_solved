
package Leet_code;

import java.util.Scanner;

public class Count_Prime {

    public int countPrimes(int n) {

        if (n <= 2) {
            return 0;
        }

        boolean[] isPrime = new boolean[n];

        // Initially mark all numbers as prime
        for (int i = 2; i < n; i++) {
            isPrime[i] = true;
        }

        // Remove multiples of prime numbers
        for (int i = 2; i * i < n; i++) {

            if (isPrime[i]) {

                for (int j = i * i; j < n; j += i) {
                    isPrime[j] = false;
                }
            }
        }

        // Count prime numbers
        int count = 0;

        for (int i = 2; i < n; i++) {

            if (isPrime[i]) {
                count++;
            }
        }

        return count;
    }

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n: ");
        int n = sc.nextInt();

        Count_Prime obj = new Count_Prime();

        int result = obj.countPrimes(n);

        System.out.println("Total Prime Numbers: " + result);

        sc.close();
    }
}
