import java.util.Scanner;

public class PracticeFrom1To12 {

    public static void main(String[] args) {
        System.out.println("--- Practice 1: Create and print ---");
        practice1();

        System.out.println("\n--- Practice 2: Access and modify ---");
        practice2();

        System.out.println("\n--- Practice 3: Sum all elements ---");
        practice3();

        System.out.println("\n--- Practice 4: Count even and odd ---");
        practice4();

        System.out.println("\n--- Practice 5: Minimum and maximum ---");
        practice5();

        System.out.println("\n--- Practice 6: Read input (2x3 matrix) ---");
        // Note: This will require console input when running
        practice6();

        System.out.println("\n--- Practice 7: Column sums ---");
        practice7();

        System.out.println("\n--- Practice 8: Count values above a threshold ---");
        practice8();

        System.out.println("\n--- Practice 9: Search for a value ---");
        practice9();

        System.out.println("\n--- Practice 10: Main diagonal sum ---");
        practice10();

        System.out.println("\n--- Practice 11: Replace negatives ---");
        practice11();

        System.out.println("\n--- Practice 12: Student grades ---");
        practice12();
    }

    //Practice 1: Create and print
    public static void practice1() {
        int[][] matrix = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };
        printMatrix(matrix);
    }

    //Practice 2: Access and modify
    public static void practice2() {
        int[][] matrix = {
                {5, 10, 15},
                {20, 25, 30}
        };

        System.out.println("Value at [1][2]: " + matrix[1][2]);
        matrix[0][1] = 99;
        System.out.println("Matrix after changing [0][1] to 99:");
        printMatrix(matrix);
    }

    //Practice 3: Sum all elements
    public static void practice3() {
        int[][] matrix = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };
        int sum = 0;
        for (int[] row : matrix) {
            for (int val : row) {
                sum += val;
            }
        }
        System.out.println("Sum of all elements: " + sum);
    }

    //Practice 4: Count even and odd
    public static void practice4() {
        int[][] matrix = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };
        int evenCount = 0;
        int oddCount = 0;

        for (int[] row : matrix) {
            for (int val : row) {
                if (val % 2 == 0) evenCount++;
                else oddCount++;
            }
        }
        System.out.println("Even count: " + evenCount);
        System.out.println("Odd count: " + oddCount);
    }

    //Practice 5: Minimum and maximum
    public static void practice5() {
        int[][] matrix = {
                {5, 2, 9, 1},
                {8, 4, 7, 6},
                {3, 0, 5, 2}
        };
        int min = matrix[0][0];
        int max = matrix[0][0];

        for (int[] row : matrix) {
            for (int val : row) {
                if (val < min) min = val;
                if (val > max) max = val;
            }
        }
        System.out.println("Minimum: " + min);
        System.out.println("Maximum: " + max);
    }

    //Practice 6: Read input
    public static void practice6() {
        Scanner scanner = new Scanner(System.in);
        int[][] matrix = new int[2][3];

        System.out.println("Enter 6 integers for a 2x3 matrix:");
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 3; j++) {
                matrix[i][j] = scanner.nextInt();
            }
        }
        System.out.println("Resulting Matrix:");
        printMatrix(matrix);
    }

    //Practice 7: Column sums
    public static void practice7() {
        int[][] matrix = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

        for (int col = 0; col < 3; col++) {
            int colSum = 0;
            for (int row = 0; row < 3; row++) {
                colSum += matrix[row][col];
            }
            System.out.println("Sum of column " + col + ": " + colSum);
        }
    }

    //Practice 8: Count values above a threshold
    public static void practice8() {
        int[][] matrix = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a threshold number: ");
        int threshold = scanner.nextInt();
        int count = 0;

        for (int[] row : matrix) {
            for (int val : row) {
                if (val > threshold) count++;
            }
        }
        System.out.println("Values greater than " + threshold + ": " + count);
    }

    //Practice 9: Search for a value
    public static void practice9() {
        int[][] matrix = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a value to search for: ");
        int target = scanner.nextInt();
        boolean found = false;

        for (int i = 0; i < matrix.length && !found; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                if (matrix[i][j] == target) {
                    System.out.println("Found at row " + i + ", column " + j);
                    found = true;
                    break;
                }
            }
        }

        if (!found) {
            System.out.println("Not found.");
        }
    }

    //Practice 10: Main diagonal sum
    public static void practice10() {
        int[][] matrix = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };
        int sum = 0;

        System.out.print("Main diagonal values: ");
        for (int i = 0; i < 3; i++) {
            System.out.print(matrix[i][i] + " ");
            sum += matrix[i][i];
        }
        System.out.println("\nSum of main diagonal: " + sum);
    }

    //Practice 11: Replace negatives
    public static void practice11() {
        int[][] matrix = {
                {1, -2, 3},
                {-4, 5, -6},
                {7, -8, 9}
        };

        System.out.println("Before:");
        printMatrix(matrix);

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                if (matrix[i][j] < 0) {
                    matrix[i][j] = 0;
                }
            }
        }

        System.out.println("After:");
        printMatrix(matrix);
    }

    //Practice 12: Student grades
    public static void practice12() {
        int[][] grades = {
                {85, 90, 78, 92}, // Student 0
                {88, 76, 95, 89}, // Student 1
                {70, 80, 85, 90}  // Student 2
        };

        int classMax = Integer.MIN_VALUE;
        int totalSum = 0;
        int totalScores = 0;

        for (int i = 0; i < grades.length; i++) {
            int studentSum = 0;
            for (int j = 0; j < grades[i].length; j++) {
                studentSum += grades[i][j];
                if (grades[i][j] > classMax) classMax = grades[i][j];
                totalSum += grades[i][j];
                totalScores++;
            }
            double studentAvg = (double) studentSum / grades[i].length;
            System.out.println("Student " + (i + 1) + " average: " + studentAvg);
        }

        System.out.println("Class maximum: " + classMax);
        System.out.println("Overall average: " + ((double) totalSum / totalScores));
    }
    
    public static void printMatrix(int[][] matrix) {
        for (int[] row : matrix) {
            for (int val : row) {
                System.out.print(val + " ");
            }
            System.out.println();
        }
    }
}