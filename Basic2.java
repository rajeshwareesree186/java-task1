
import java.util.Arrays;
import java.util.HashSet;

public class Basic2 {

    public static void main(String[] args) {

        // 17. REVERSE AN ARRAY IN-PLACE

        int[] arr1 = {1, 2, 3, 4, 5};

        // Brute Force Approach
        // Time Complexity: O(n)
        // Space Complexity: O(n)
        int[] result = new int[arr1.length];

        for (int i = 0; i < arr1.length; i++) {
            result[i] = arr1[arr1.length - 1 - i];
        }

        System.out.println("Reverse (Brute Force): " + Arrays.toString(result));


        // Optimized Approach
        // Time Complexity: O(n)
        // Space Complexity: O(1)
        int[] arr2 = {1, 2, 3, 4, 5};

        int left = 0;
        int right = arr2.length - 1;

        while (left < right) {
            int temp = arr2[left];
            arr2[left] = arr2[right];
            arr2[right] = temp;

            left++;
            right--;
        }

        System.out.println("Reverse (Optimized): " + Arrays.toString(arr2));


        // 18. CHECK SORTED ARRAY

        int[] arr3 = {1, 2, 3, 4, 5};

        // Brute Force Approach
        // Time Complexity: O(n^2)
        // Space Complexity: O(1)
        boolean sorted1 = true;

        for (int i = 0; i < arr3.length; i++) {
            for (int j = i + 1; j < arr3.length; j++) {
                if (arr3[i] > arr3[j]) {
                    sorted1 = false;
                    break;
                }
            }
            if (!sorted1) {
                break;
            }
        }

        System.out.println("Sorted (Brute Force): " + sorted1);


        // Optimized Approach
        // Time Complexity: O(n)
        // Space Complexity: O(1)
        boolean sorted2 = true;

        for (int i = 0; i < arr3.length - 1; i++) {
            if (arr3[i] > arr3[i + 1]) {
                sorted2 = false;
                break;
            }
        }

        System.out.println("Sorted (Optimized): " + sorted2);


        // 19. FIND MISSING NUMBER

        int[] arr4 = {1, 2, 4, 5, 6};
        int n = 6;

        // Brute Force Approach
        // Time Complexity: O(n^2)
        // Space Complexity: O(1)
        int missing1 = -1;

        for (int i = 1; i <= n; i++) {
            boolean found = false;

            for (int j = 0; j < arr4.length; j++) {
                if (arr4[j] == i) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                missing1 = i;
                break;
            }
        }

        System.out.println("Missing Number (Brute Force): " + missing1);


        // Optimized Approach - Sum Formula
        // Time Complexity: O(n)
        // Space Complexity: O(1)
        int expectedSum = n * (n + 1) / 2;
        int actualSum = 0;

        for (int i = 0; i < arr4.length; i++) {
            actualSum += arr4[i];
        }

        int missing2 = expectedSum - actualSum;

        System.out.println("Missing Number (Optimized): " + missing2);


        // 20. FIND COMMON ELEMENTS

        int[] a = {1, 2, 3, 4, 5};
        int[] b = {3, 4, 5, 6, 7};


        // Brute Force Approach
        // Time Complexity: O(n * m)
        // Space Complexity: O(1) extra space
        System.out.print("Common Elements (Brute Force): ");

        for (int i = 0; i < a.length; i++) {
            boolean alreadyPrinted = false;

            for (int j = 0; j < b.length; j++) {
                if (a[i] == b[j]) {
                    alreadyPrinted = true;
                    break;
                }
            }

            if (alreadyPrinted) {
                boolean duplicate = false;

                for (int k = 0; k < i; k++) {
                    if (a[k] == a[i]) {
                        duplicate = true;
                        break;
                    }
                }

                if (!duplicate) {
                    System.out.print(a[i] + " ");
                }
            }
        }

        System.out.println();


        // Optimized Approach - HashSet
        // Time Complexity: O(n + m) average
        // Space Complexity: O(m)
        HashSet<Integer> set = new HashSet<>();

        for (int i = 0; i < b.length; i++) {
            set.add(b[i]);
        }

        HashSet<Integer> printed = new HashSet<>();

        System.out.print("Common Elements (Optimized): ");

        for (int i = 0; i < a.length; i++) {
            if (set.contains(a[i]) && printed.add(a[i])) {
                System.out.print(a[i] + " ");
            }
        }

        System.out.println();
    }
}
