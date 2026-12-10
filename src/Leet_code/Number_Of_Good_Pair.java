
package Leet_code;

import java.util.Scanner;

public class Number_Of_Good_Pair {

    public int numIdenticalPairs(int[] nums) {

        int count = 0;

        for (int i = 0; i < nums.length; i++) {

            for (int j = i + 1; j < nums.length; j++) {

                if (nums[i] == nums[j]) {
                    count++;
                }
            }
        }

        return count;
    }

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] nums = new int[n];

        System.out.println("Enter array elements:");

        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }

        Number_Of_Good_Pair obj = new Number_Of_Good_Pair();

        int result = obj.numIdenticalPairs(nums);

        System.out.println("Number of Good Pairs: " + result);

        sc.close();
    }
}
