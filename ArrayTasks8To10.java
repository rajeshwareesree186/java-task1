
import java.util.*;

public class ArrayTasks8To10 {

    

    // Brute Force
    // Time: O(N^2)
    // Space: O(1)

    static void stockBruteForce(int[] arr) {

        int maxProfit = 0;
        int buyPrice = arr[0];
        int sellPrice = arr[0];

        for (int i = 0; i < arr.length; i++) {

            for (int j = i + 1; j < arr.length; j++) {

                int profit = arr[j] - arr[i];

                if (profit > maxProfit) {

                    maxProfit = profit;
                    buyPrice = arr[i];
                    sellPrice = arr[j];
                }
            }
        }

        System.out.println("Brute Force Stock Profit:");
        System.out.println("Maximum Profit: " + maxProfit);
        System.out.println("Buy Price: " + buyPrice);
        System.out.println("Sell Price: " + sellPrice);
    }

    // Optimized
    // Time: O(N)
    // Space: O(1)

    static void stockOptimized(int[] arr) {

        int minPrice = arr[0];

        int maxProfit = 0;

        int buyPrice = arr[0];
        int sellPrice = arr[0];

        for (int i = 1; i < arr.length; i++) {

            int profit = arr[i] - minPrice;

            if (profit > maxProfit) {

                maxProfit = profit;
                buyPrice = minPrice;
                sellPrice = arr[i];
            }

            if (arr[i] < minPrice) {

                minPrice = arr[i];
            }
        }

        System.out.println("Optimized Stock Profit:");
        System.out.println("Maximum Profit: " + maxProfit);
        System.out.println("Buy Price: " + buyPrice);
        System.out.println("Sell Price: " + sellPrice);
    }


    
    // TASK 9: LONGEST CONSECUTIVE SEQUENCE
    

    // Brute Force
    // Time: O(N^2)
    // Space: O(1)

    static boolean contains(int[] arr, int target) {

        for (int num : arr) {

            if (num == target) {
                return true;
            }
        }

        return false;
    }

    static void consecutiveBruteForce(int[] arr) {

        int maxLength = 0;
        int bestStart = 0;

        for (int num : arr) {

            int current = num;
            int count = 1;

            while (current != Integer.MAX_VALUE &&
                   contains(arr, current + 1)) {

                current++;
                count++;
            }

            if (count > maxLength) {

                maxLength = count;
                bestStart = num;
            }
        }

        System.out.println("Brute Force Consecutive Sequence:");

        for (int i = 0; i < maxLength; i++) {

            System.out.print((bestStart + i) + " ");
        }

        System.out.println();
        System.out.println("Length: " + maxLength);
    }

    // Optimized using HashSet
    // Time: O(N) average
    // Space: O(N)

    static void consecutiveOptimized(int[] arr) {

        HashSet<Integer> set = new HashSet<>();

        for (int num : arr) {

            set.add(num);
        }

        int maxLength = 0;
        int bestStart = 0;

        for (int num : set) {

            // Start only if previous number is absent

            if (num == Integer.MIN_VALUE || !set.contains(num - 1)) {

                int current = num;
                int count = 1;

                while (current != Integer.MAX_VALUE &&
                       set.contains(current + 1)) {

                    current++;
                    count++;
                }

                if (count > maxLength) {

                    maxLength = count;
                    bestStart = num;
                }
            }
        }

        System.out.println("Optimized Consecutive Sequence:");

        for (int i = 0; i < maxLength; i++) {

            System.out.print((bestStart + i) + " ");
        }

        System.out.println();
        System.out.println("Length: " + maxLength);
    }


    
    // TASK 10: CIRCULAR ARRAY ROTATION

    // Brute Force
    // Time: O(N * K)
    // Space: O(1)

    static void rotateBruteForce(int[] arr, int k) {

        int n = arr.length;

        if (n == 0) {
            return;
        }

        k = k % n;

        for (int r = 0; r < k; r++) {

            int last = arr[n - 1];

            for (int i = n - 1; i > 0; i--) {

                arr[i] = arr[i - 1];
            }

            arr[0] = last;
        }

        System.out.println("Brute Force Rotation:");
        System.out.println(Arrays.toString(arr));
    }

    // Optimized using Reversal Algorithm
    // Time: O(N)
    // Space: O(1)

    static void reverse(int[] arr, int start, int end) {

        while (start < end) {

            int temp = arr[start];

            arr[start] = arr[end];

            arr[end] = temp;

            start++;
            end--;
        }
    }

    static void rotateOptimized(int[] arr, int k) {

        int n = arr.length;

        if (n == 0) {
            return;
        }

        k = k % n;

        // Reverse complete array
        reverse(arr, 0, n - 1);

        // Reverse first K elements
        reverse(arr, 0, k - 1);

        // Reverse remaining elements
        reverse(arr, k, n - 1);

        System.out.println("Optimized Rotation:");
        System.out.println(Arrays.toString(arr));
    }



    public static void main(String[] args) {

        // TASK 8
        int[] prices = {7, 2, 5, 1, 8, 3, 9};

        stockBruteForce(prices);
        stockOptimized(prices);


        // TASK 9
        int[] attendance = {100, 4, 200, 1, 3, 2, 5};

        consecutiveBruteForce(attendance);
        consecutiveOptimized(attendance);


        // TASK 10
        int[] arr1 = {10, 20, 30, 40, 50};
        int[] arr2 = {10, 20, 30, 40, 50};

        int k = 2;

        rotateBruteForce(arr1, k);
        rotateOptimized(arr2, k);
    }
}
