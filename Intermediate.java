
import java.util.Arrays;
import java.util.HashSet;

public class Intermediate {

    public static void main(String[] args) {

        // 21. LEFT ROTATE ARRAY BY ONE POSITION

        int[] arr1 = {10, 20, 30, 40, 50};

        // Brute Force Approach
        // Time Complexity: O(n)
        // Space Complexity: O(n)
        int[] result1 = new int[arr1.length];

        for (int i = 1; i < arr1.length; i++) {
            result1[i - 1] = arr1[i];
        }

        result1[arr1.length - 1] = arr1[0];

        System.out.println("Left Rotate (Brute Force): "
                + Arrays.toString(result1));


        // Optimized Approach
        // Time Complexity: O(n)
        // Space Complexity: O(1)
        int[] arr2 = {10, 20, 30, 40, 50};

        int first = arr2[0];

        for (int i = 0; i < arr2.length - 1; i++) {
            arr2[i] = arr2[i + 1];
        }

        arr2[arr2.length - 1] = first;

        System.out.println("Left Rotate (Optimized): "
                + Arrays.toString(arr2));


        // 22. RIGHT ROTATE ARRAY BY K POSITIONS

        int[] arr3 = {1, 2, 3, 4, 5};
        int k = 2;

        // Brute Force Approach
        // Time Complexity: O(n * k)
        // Space Complexity: O(1)
        int[] brute = {1, 2, 3, 4, 5};

        k = k % brute.length;

        for (int r = 0; r < k; r++) {
            int last = brute[brute.length - 1];

            for (int i = brute.length - 1; i > 0; i--) {
                brute[i] = brute[i - 1];
            }

            brute[0] = last;
        }

        System.out.println("Right Rotate (Brute Force): "
                + Arrays.toString(brute));


        // Optimized Approach - Reversal Algorithm
        // Time Complexity: O(n)
        // Space Complexity: O(1)
        int[] optimized = {1, 2, 3, 4, 5};
        int k2 = 2;

        k2 = k2 % optimized.length;

        reverse(optimized, 0, optimized.length - 1);
        reverse(optimized, 0, k2 - 1);
        reverse(optimized, k2, optimized.length - 1);

        System.out.println("Right Rotate (Optimized): "
                + Arrays.toString(optimized));


        // 23. SEPARATE EVEN AND ODD ELEMENTS

        int[] arr4 = {1, 2, 3, 4, 5, 6};

        // Brute Force Approach
        // Time Complexity: O(n)
        // Space Complexity: O(n)
        int[] result2 = new int[arr4.length];
        int index = 0;

        for (int i = 0; i < arr4.length; i++) {
            if (arr4[i] % 2 == 0) {
                result2[index++] = arr4[i];
            }
        }

        for (int i = 0; i < arr4.length; i++) {
            if (arr4[i] % 2 != 0) {
                result2[index++] = arr4[i];
            }
        }

        System.out.println("Even Odd (Brute Force): "
                + Arrays.toString(result2));


        // Optimized Approach - Two Pointers
        // Time Complexity: O(n)
        // Space Complexity: O(1)
        // Note: This approach does not preserve original order.
        int[] arr5 = {1, 2, 3, 4, 5, 6};

        int left = 0;
        int right = arr5.length - 1;

        while (left < right) {

            while (left < right && arr5[left] % 2 == 0) {
                left++;
            }

            while (left < right && arr5[right] % 2 != 0) {
                right--;
            }

            if (left < right) {
                int temp = arr5[left];
                arr5[left] = arr5[right];
                arr5[right] = temp;

                left++;
                right--;
            }
        }

        System.out.println("Even Odd (Optimized): "
                + Arrays.toString(arr5));


        // 24. FIND THE PAIR WITH A GIVEN SUM

        int[] arr6 = {2, 7, 11, 15};
        int target = 9;

        // Brute Force Approach
        // Time Complexity: O(n^2)
        // Space Complexity: O(1)
        System.out.print("Pair Sum (Brute Force): ");

        boolean found1 = false;

        for (int i = 0; i < arr6.length; i++) {
            for (int j = i + 1; j < arr6.length; j++) {

                if (arr6[i] + arr6[j] == target) {
                    System.out.println(arr6[i] + ", " + arr6[j]);
                    found1 = true;
                    break;
                }
            }

            if (found1) {
                break;
            }
        }

        if (!found1) {
            System.out.println("No pair found");
        }


        // Optimized Approach - HashSet
        // Time Complexity: O(n) average
        // Space Complexity: O(n)
        HashSet<Integer> set = new HashSet<>();

        System.out.print("Pair Sum (Optimized): ");

        boolean found2 = false;

        for (int i = 0; i < arr6.length; i++) {

            int complement = target - arr6[i];

            if (set.contains(complement)) {
                System.out.println(complement + ", " + arr6[i]);
                found2 = true;
                break;
            }

            set.add(arr6[i]);
        }

        if (!found2) {
            System.out.println("No pair found");
        }


        // 25. MAXIMUM DIFFERENCE
        // Larger element must appear after smaller element.

        int[] arr7 = {7, 1, 5, 3, 6, 4};

        // Brute Force Approach
        // Time Complexity: O(n^2)
        // Space Complexity: O(1)
        int maxDiff1 = Integer.MIN_VALUE;

        for (int i = 0; i < arr7.length; i++) {
            for (int j = i + 1; j < arr7.length; j++) {

                int diff = arr7[j] - arr7[i];

                if (diff > maxDiff1) {
                    maxDiff1 = diff;
                }
            }
        }

        if (maxDiff1 == Integer.MIN_VALUE) {
            System.out.println("Maximum Difference (Brute Force): No valid pair");
        } else {
            System.out.println("Maximum Difference (Brute Force): " + maxDiff1);
        }


        // Optimized Approach
        // Time Complexity: O(n)
        // Space Complexity: O(1)
        int minElement = arr7[0];
        int maxDiff2 = Integer.MIN_VALUE;

        for (int i = 1; i < arr7.length; i++) {

            int diff = arr7[i] - minElement;

            if (diff > maxDiff2) {
                maxDiff2 = diff;
            }

            if (arr7[i] < minElement) {
                minElement = arr7[i];
            }
        }

        if (maxDiff2 == Integer.MIN_VALUE) {
            System.out.println("Maximum Difference (Optimized): No valid pair");
        } else {
            System.out.println("Maximum Difference (Optimized): " + maxDiff2);
        }
    }


    // Helper method for reversing part of an array.
    // Used by the optimized right rotation approach.
    // Time Complexity: O(n) for the selected range
    // Space Complexity: O(1)
    static void reverse(int[] arr, int start, int end) {

        while (start < end) {

            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;

            start++;
            end--;
        }
    }
}
