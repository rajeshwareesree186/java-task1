
import java.util.*;

public class AdvancedArrayTasks {

    
    // TASK 11: SLIDING WINDOW MAXIMUM
   

    // Brute Force
    // Time: O(N * K)
    // Auxiliary Space: O(1), excluding output

    static int[] slidingBruteForce(int[] arr, int k) {

        int n = arr.length;

        if (k <= 0 || k > n) {
            return new int[0];
        }

        int[] result = new int[n - k + 1];

        for (int i = 0; i <= n - k; i++) {

            int max = arr[i];

            for (int j = i; j < i + k; j++) {

                if (arr[j] > max) {
                    max = arr[j];
                }
            }

            result[i] = max;
        }

        return result;
    }

    // Optimized using Deque
    // Time: O(N)
    // Auxiliary Space: O(K), excluding output

    static int[] slidingOptimized(int[] arr, int k) {

        int n = arr.length;

        if (k <= 0 || k > n) {
            return new int[0];
        }

        int[] result = new int[n - k + 1];

        Deque<Integer> deque = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {

            // Remove expired indices
            while (!deque.isEmpty() &&
                   deque.peekFirst() <= i - k) {

                deque.pollFirst();
            }

            // Remove smaller elements from the back
            while (!deque.isEmpty() &&
                   arr[deque.peekLast()] <= arr[i]) {

                deque.pollLast();
            }

            deque.offerLast(i);

            // Store maximum of current window
            if (i >= k - 1) {

                result[i - k + 1] = arr[deque.peekFirst()];
            }
        }

        return result;
    }


    
    // TASK 12: PRODUCT OF ARRAY EXCEPT SELF
   

    // Brute Force
    // Time: O(N^2)
    // Auxiliary Space: O(1), excluding output

    static long[] productBruteForce(int[] arr) {

        int n = arr.length;

        long[] result = new long[n];

        for (int i = 0; i < n; i++) {

            long product = 1;

            for (int j = 0; j < n; j++) {

                if (i != j) {

                    product = product * arr[j];
                }
            }

            result[i] = product;
        }

        return result;
    }

    // Optimized using Prefix and Suffix
    // Time: O(N)
    // Auxiliary Space: O(1), excluding output

    static long[] productOptimized(int[] arr) {

        int n = arr.length;

        long[] result = new long[n];

        long prefix = 1;

        // Calculate prefix products
        for (int i = 0; i < n; i++) {

            result[i] = prefix;

            prefix = prefix * arr[i];
        }

        long suffix = 1;

        // Multiply suffix products
        for (int i = n - 1; i >= 0; i--) {

            result[i] = result[i] * suffix;

            suffix = suffix * arr[i];
        }

        return result;
    }


    
    // TASK 13: MINIMUM RAILWAY PLATFORMS
  

    // Brute Force
    // Time: O(N^2)
    // Auxiliary Space: O(1)

    static int platformsBruteForce(
            int[] arrival, int[] departure) {

        int n = arrival.length;

        int maxPlatforms = 0;

        for (int i = 0; i < n; i++) {

            int currentPlatforms = 0;

            int time = arrival[i];

            for (int j = 0; j < n; j++) {

                // Train is present at this arrival time
                if (arrival[j] <= time &&
                    departure[j] > time) {

                    currentPlatforms++;
                }
            }

            if (currentPlatforms > maxPlatforms) {

                maxPlatforms = currentPlatforms;
            }
        }

        return maxPlatforms;
    }

    // Optimized using Sorting and Two Pointers
    // Time: O(N log N)
    // Auxiliary Space: O(log N) for sorting stack
    // (excluding input arrays)

    static int platformsOptimized(
            int[] arrival, int[] departure) {

        int n = arrival.length;

        if (n == 0) {
            return 0;
        }

        Arrays.sort(arrival);
        Arrays.sort(departure);

        int i = 0;
        int j = 0;

        int platforms = 0;
        int maxPlatforms = 0;

        while (i < n && j < n) {

            // Arrival happens before departure
            if (arrival[i] < departure[j]) {

                platforms++;

                i++;

                maxPlatforms = Math.max(
                    maxPlatforms, platforms
                );
            }

            else {

                // Departure happens first when times are equal
                platforms--;

                j++;
            }
        }

        return maxPlatforms;
    }


   
    // TASK 14: MERGE TWO SORTED ARRAYS
   

    // Brute Force
    // Time: O((N+M) log(N+M))
    // Auxiliary Space: O(N+M), for combined output

    static int[] mergeBruteForce(int[] a, int[] b) {

        int n = a.length;
        int m = b.length;

        int[] result = new int[n + m];

        // Copy first array
        for (int i = 0; i < n; i++) {

            result[i] = a[i];
        }

        // Copy second array
        for (int i = 0; i < m; i++) {

            result[n + i] = b[i];
        }

        // Sort combined array
        Arrays.sort(result);

        return result;
    }

    // Optimized using Two Pointers
    // Time: O(N+M)
    // Auxiliary Space: O(1), excluding output
    // Output Space: O(N+M)

    static int[] mergeOptimized(int[] a, int[] b) {

        int n = a.length;
        int m = b.length;

        int[] result = new int[n + m];

        int i = 0;
        int j = 0;
        int k = 0;

        // Compare elements from both arrays
        while (i < n && j < m) {

            if (a[i] <= b[j]) {

                result[k] = a[i];

                i++;
            }

            else {

                result[k] = b[j];

                j++;
            }

            k++;
        }

        // Copy remaining elements of first array
        while (i < n) {

            result[k] = a[i];

            i++;
            k++;
        }

        // Copy remaining elements of second array
        while (j < m) {

            result[k] = b[j];

            j++;
            k++;
        }

        return result;
    }


    
    // TASK 15: TRAPPING RAINWATER
    

    // Brute Force
    // Time: O(N^2)
    // Auxiliary Space: O(1)

    static long rainwaterBruteForce(int[] height) {

        int n = height.length;

        long water = 0;

        for (int i = 0; i < n; i++) {

            int leftMax = height[i];
            int rightMax = height[i];

            // Find maximum height on left
            for (int j = 0; j <= i; j++) {

                leftMax = Math.max(leftMax, height[j]);
            }

            // Find maximum height on right
            for (int j = i; j < n; j++) {

                rightMax = Math.max(rightMax, height[j]);
            }

            // Calculate trapped water
            water += Math.min(leftMax, rightMax)
                     - height[i];
        }

        return water;
    }

    // Optimized using Two Pointers
    // Time: O(N)
    // Auxiliary Space: O(1)

    static long rainwaterOptimized(int[] height) {

        int left = 0;
        int right = height.length - 1;

        int leftMax = 0;
        int rightMax = 0;

        long water = 0;

        while (left <= right) {

            if (height[left] <= height[right]) {

                if (height[left] >= leftMax) {

                    leftMax = height[left];
                }

                else {

                    water += leftMax - height[left];
                }

                left++;
            }

            else {

                if (height[right] >= rightMax) {

                    rightMax = height[right];
                }

                else {

                    water += rightMax - height[right];
                }

                right--;
            }
        }

        return water;
    }


    

    public static void main(String[] args) {

        // TASK 11
        int[] delivery = {10, 20, 15, 30, 25, 40, 35};

        int k = 3;

        System.out.println("TASK 11");

        System.out.println(Arrays.toString(
            slidingBruteForce(delivery, k)
        ));

        System.out.println(Arrays.toString(
            slidingOptimized(delivery, k)
        ));


        // TASK 12
        int[] products = {1, 2, 3, 4};

        System.out.println("\nTASK 12");

        System.out.println(Arrays.toString(
            productBruteForce(products)
        ));

        System.out.println(Arrays.toString(
            productOptimized(products)
        ));


        // TASK 13
        int[] arrival = {900, 940, 950, 1100, 1500, 1800};

        int[] departure = {910, 1200, 1120, 1130, 1900, 2000};

        System.out.println("\nTASK 13");

        System.out.println("Brute Force: " +
            platformsBruteForce(arrival, departure));

        // Use separate arrays because optimized method sorts them
        int[] arrival2 = {900, 940, 950, 1100, 1500, 1800};

        int[] departure2 = {910, 1200, 1120, 1130, 1900, 2000};

        System.out.println("Optimized: " +
            platformsOptimized(arrival2, departure2));


        // TASK 14
        int[] a = {10, 20, 30, 50};

        int[] b = {15, 25, 35, 40};

        System.out.println("\nTASK 14");

        System.out.println(Arrays.toString(
            mergeBruteForce(a, b)
        ));

        System.out.println(Arrays.toString(
            mergeOptimized(a, b)
        ));


        // TASK 15
        int[] height = {4, 2, 0, 3, 2, 5};

        System.out.println("\nTASK 15");

        System.out.println("Brute Force: " +
            rainwaterBruteForce(height));

        System.out.println("Optimized: " +
            rainwaterOptimized(height));
    }
}
