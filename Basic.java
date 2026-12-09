
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class Basic {

    public static void main(String[] args) {

        int[] arr = {10, 20, 5, 20, 15};

        // 1. Second Largest Element

        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] > largest) {
                secondLargest = largest;
                largest = arr[i];
            }
            else if (arr[i] > secondLargest && arr[i] != largest) {
                secondLargest = arr[i];
            }
        }

        if (secondLargest == Integer.MIN_VALUE) {
            System.out.println("Second largest element does not exist");
        }
        else {
            System.out.println("Second largest element: " + secondLargest);
        }


        // 2. Second Smallest Element

        int smallest = Integer.MAX_VALUE;
        int secondSmallest = Integer.MAX_VALUE;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] < smallest) {
                secondSmallest = smallest;
                smallest = arr[i];
            }
            else if (arr[i] < secondSmallest && arr[i] != smallest) {
                secondSmallest = arr[i];
            }
        }

        if (secondSmallest == Integer.MAX_VALUE) {
            System.out.println("Second smallest element does not exist");
        }
        else {
            System.out.println("Second smallest element: " + secondSmallest);
        }


        // 3. Count Occurrences

        int target = 20;
        int count = 0;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] == target) {
                count++;
            }
        }

        System.out.println("Count: " + count);


        // 4. Find Duplicate Elements - Brute Force

        System.out.println("Duplicate elements (Brute Force):");

        for (int i = 0; i < arr.length; i++) {

            for (int j = i + 1; j < arr.length; j++) {

                if (arr[i] == arr[j]) {
                    System.out.println(arr[i]);
                }
            }
        }


        // 5. Find Duplicate Elements - Optimized

        System.out.println("Duplicate elements (HashSet):");

        HashSet<Integer> seen = new HashSet<>();
        HashSet<Integer> printed = new HashSet<>();

        for (int i = 0; i < arr.length; i++) {

            if (!seen.add(arr[i])) {

                if (printed.add(arr[i])) {
                    System.out.println(arr[i]);
                }
            }
        }


        // 6. Remove Duplicate Elements - Brute Force

        System.out.print("Unique elements (Brute Force): ");

        for (int i = 0; i < arr.length; i++) {

            boolean isDuplicate = false;

            for (int j = 0; j < i; j++) {

                if (arr[i] == arr[j]) {
                    isDuplicate = true;
                    break;
                }
            }

            if (!isDuplicate) {
                System.out.print(arr[i] + " ");
            }
        }

        System.out.println();


        // 7. Remove Duplicate Elements - Optimized

        Set<Integer> uniqueSet = new LinkedHashSet<>();

        for (int num : arr) {
            uniqueSet.add(num);
        }

        int[] result = new int[uniqueSet.size()];
        int index = 0;

        for (int num : uniqueSet) {
            result[index++] = num;
        }

        System.out.println("Unique elements (LinkedHashSet): "
                + Arrays.toString(result));


        // 8. Remove Duplicates Using HashSet

        HashSet<Integer> set = new HashSet<>();

        System.out.print("Unique elements (HashSet): ");

        for (int i = 0; i < arr.length; i++) {

            if (set.add(arr[i])) {
                System.out.print(arr[i] + " ");
            }
        }

        System.out.println();


        // 9. Move Zeros to End - Brute Force

        int[] arr1 = {0, 1, 0, 3, 12};

        int[] result1 = new int[arr1.length];
        int Index = 0;

        for (int i = 0; i < arr1.length; i++) {

            if (arr1[i] != 0) {
                result1[Index++] = arr1[i];
            }
        }

        System.out.println("Move zeros (Brute Force): "
                + Arrays.toString(result1));


        // 10. Move Zeros to End - Optimized

        int[] arr2 = {0, 1, 0, 3, 12};

        int index1 = 0;

        for (int i = 0; i < arr2.length; i++) {

            if (arr2[i] != 0) {

                int temp = arr2[i];
                arr2[i] = arr2[index1];
                arr2[index1] = temp;

                index1++;
            }
        }

        System.out.println("Move zeros (Optimized): "
                + Arrays.toString(arr2));

    }
}
