
public class TwoD {

    public static void main(String[] args) {

        // 26. MATRIX ADDITION

        int[][] a = {
            {1, 2, 3},
            {4, 5, 6}
        };

        int[][] b = {
            {7, 8, 9},
            {1, 2, 3}
        };

        // Brute Force Approach
        // Time Complexity: O(rows * columns)
        // Space Complexity: O(rows * columns)
        int[][] sum1 = new int[a.length][a[0].length];

        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[i].length; j++) {
                sum1[i][j] = a[i][j] + b[i][j];
            }
        }

        System.out.println("Matrix Addition (Brute Force):");

        for (int i = 0; i < sum1.length; i++) {
            for (int j = 0; j < sum1[i].length; j++) {
                System.out.print(sum1[i][j] + " ");
            }
            System.out.println();
        }


        // Optimized Approach
        // Matrix addition already requires visiting every element.
        // Time Complexity: O(rows * columns)
        // Space Complexity: O(rows * columns) for result matrix
        int[][] sum2 = new int[a.length][a[0].length];

        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[i].length; j++) {
                sum2[i][j] = a[i][j] + b[i][j];
            }
        }

        System.out.println("Matrix Addition (Optimized):");

        for (int i = 0; i < sum2.length; i++) {
            for (int j = 0; j < sum2[i].length; j++) {
                System.out.print(sum2[i][j] + " ");
            }
            System.out.println();
        }


        // 27. MATRIX TRANSPOSE

        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6}
        };

        // Brute Force Approach
        // Time Complexity: O(rows * columns)
        // Space Complexity: O(rows * columns)
        int[][] transpose1 = new int[matrix[0].length][matrix.length];

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                transpose1[j][i] = matrix[i][j];
            }
        }

        System.out.println("Transpose (Brute Force):");

        for (int i = 0; i < transpose1.length; i++) {
            for (int j = 0; j < transpose1[i].length; j++) {
                System.out.print(transpose1[i][j] + " ");
            }
            System.out.println();
        }


        // Optimized Approach - In-place transpose for square matrix
        // Time Complexity: O(n^2)
        // Space Complexity: O(1)
        int[][] transpose2 = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        for (int i = 0; i < transpose2.length; i++) {
            for (int j = i + 1; j < transpose2.length; j++) {

                int temp = transpose2[i][j];
                transpose2[i][j] = transpose2[j][i];
                transpose2[j][i] = temp;
            }
        }

        System.out.println("Transpose (Optimized):");

        for (int i = 0; i < transpose2.length; i++) {
            for (int j = 0; j < transpose2[i].length; j++) {
                System.out.print(transpose2[i][j] + " ");
            }
            System.out.println();
        }


        // 28. SUM OF PRIMARY DIAGONAL ELEMENTS

        int[][] diagonal = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        // Brute Force Approach
        // Time Complexity: O(n^2)
        // Space Complexity: O(1)
        int diagonalSum1 = 0;

        for (int i = 0; i < diagonal.length; i++) {
            for (int j = 0; j < diagonal[i].length; j++) {

                if (i == j) {
                    diagonalSum1 += diagonal[i][j];
                }
            }
        }

        System.out.println("Diagonal Sum (Brute Force): " + diagonalSum1);


        // Optimized Approach
        // Time Complexity: O(n)
        // Space Complexity: O(1)
        int diagonalSum2 = 0;

        for (int i = 0; i < diagonal.length; i++) {
            diagonalSum2 += diagonal[i][i];
        }

        System.out.println("Diagonal Sum (Optimized): " + diagonalSum2);


        // 29. FIND ROW WITH MAXIMUM SUM

        int[][] rows = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        // Brute Force Approach
        // Time Complexity: O(rows * columns)
        // Space Complexity: O(1)
        int maxSum1 = Integer.MIN_VALUE;
        int maxRow1 = -1;

        for (int i = 0; i < rows.length; i++) {

            int rowSum = 0;

            for (int j = 0; j < rows[i].length; j++) {
                rowSum += rows[i][j];
            }

            if (rowSum > maxSum1) {
                maxSum1 = rowSum;
                maxRow1 = i;
            }
        }

        System.out.println("Maximum Sum Row (Brute Force): "
                + (maxRow1 + 1));
        System.out.println("Maximum Sum: " + maxSum1);


        // Optimized Approach
        // Time Complexity: O(rows * columns)
        // Space Complexity: O(1)
        // A single traversal is sufficient; no faster asymptotic
        // approach is possible because every element must be checked.
        int maxSum2 = Integer.MIN_VALUE;
        int maxRow2 = -1;

        for (int i = 0; i < rows.length; i++) {

            int rowSum = 0;

            for (int j = 0; j < rows[i].length; j++) {
                rowSum += rows[i][j];
            }

            if (rowSum > maxSum2) {
                maxSum2 = rowSum;
                maxRow2 = i;
            }
        }

        System.out.println("Maximum Sum Row (Optimized): "
                + (maxRow2 + 1));
        System.out.println("Maximum Sum: " + maxSum2);


        // 30. MATRIX BOUNDARY ELEMENTS

        int[][] boundary = {
            {1, 2, 3, 4},
            {5, 6, 7, 8},
            {9, 1, 2, 3}
        };

        // Brute Force Approach
        // Time Complexity: O(rows * columns)
        // Space Complexity: O(1)
        System.out.println("Boundary Elements (Brute Force):");

        for (int i = 0; i < boundary.length; i++) {
            for (int j = 0; j < boundary[i].length; j++) {

                if (i == 0 || j == 0 ||
                    i == boundary.length - 1 ||
                    j == boundary[i].length - 1) {

                    System.out.print(boundary[i][j] + " ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }


        // Optimized Approach
        // Time Complexity: O(rows * columns)
        // Space Complexity: O(1)
        // Directly print first row, middle row boundaries, and last row.
        System.out.println("Boundary Elements (Optimized):");

        int r = boundary.length;
        int c = boundary[0].length;

        // First row
        for (int j = 0; j < c; j++) {
            System.out.print(boundary[0][j] + " ");
        }
        System.out.println();

        // Middle rows
        for (int i = 1; i < r - 1; i++) {

            System.out.print(boundary[i][0] + " ");

            for (int j = 1; j < c - 1; j++) {
                System.out.print("  ");
            }

            System.out.println(boundary[i][c - 1]);
        }

        // Last row
        if (r > 1) {
            for (int j = 0; j < c; j++) {
                System.out.print(boundary[r - 1][j] + " ");
            }
            System.out.println();
        }
    }
}
