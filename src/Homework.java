import java.util.Scanner;

public class Homework {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Task 11
        int[] a11 = {2, 4, 6, 8, 1, 3, 5, 7};
        int sum11 = 0;
        for (int i = 1; i < a11.length; i += 2) sum11 += a11[i];
        System.out.println("Task 11: Sum = " + sum11);

        // Task 12
        int[] a12 = new int[10];
        System.out.println("Task 12: Enter 10 integers:");
        for (int i = 0; i < 10; i++) a12[i] = sc.nextInt();
        int count12 = 0;
        for (int v : a12) if (v % 3 == 0) count12++;
        System.out.println("Task 12: Count = " + count12);

        // Task 13
        int[] a13 = {5, 2, 8, 2, 7, 1, 9, 3};
        System.out.print("Task 13: Enter value to search: ");
        int target13 = sc.nextInt();
        int index13 = -1;
        for (int i = 0; i < a13.length; i++) {
            if (a13[i] == target13) { index13 = i; break; }
        }
        System.out.println(index13 == -1 ? "Task 13: Not found" : "Task 13: Index = " + index13);

        // Task 14
        int[] a14 = {4, 12, 7, 20, 3, 15, 9};
        System.out.print("Task 14: Enter limit: ");
        int limit14 = sc.nextInt();
        for (int i = 0; i < a14.length; i++) if (a14[i] > limit14) a14[i] = limit14;
        System.out.print("Task 14: ");
        for (int v : a14) System.out.print(v + " ");
        System.out.println();

        // Task 15
        int[] prices = {10, 20, 15, 5, 25};
        int total15 = 0;
        for (int p : prices) total15 += p;
        System.out.println("Task 15: Total = " + total15 + "; average = " + (double) total15 / prices.length);

        // Task 16
        int[] scores = new int[6];
        System.out.println("Task 16: Enter 6 scores (0-100):");
        for (int i = 0; i < 6; i++) scores[i] = sc.nextInt();
        int passed16 = 0;
        for (int s : scores) if (s >= 60) passed16++;
        System.out.println("Task 16: Passed = " + passed16);

        // Task 17
        int[] a17 = {1, 3, 5, 2, 4, 6};
        int[] doubled17 = new int[6];
        for (int i = 0; i < 6; i++) doubled17[i] = a17[i] * 2;
        System.out.print("Task 17: Original: ");
        for (int v : a17) System.out.print(v + " ");
        System.out.print("-> Doubled: ");
        for (int v : doubled17) System.out.print(v + " ");
        System.out.println();

        // Task 18
        int[] arr1 = {1, 2, 3, 4, 5, 6};
        int[] arr2 = {1, 8, 3, 9, 5, 2};
        int matches18 = 0;
        for (int i = 0; i < 6; i++) if (arr1[i] == arr2[i]) matches18++;
        System.out.println("Task 18: Matches = " + matches18);

        // Task 19
        int[][] m19 = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        System.out.print("Task 19: ");
        for (int i = 0; i < 3; i++) {
            int rowSum = 0;
            for (int j = 0; j < 3; j++) rowSum += m19[i][j];
            System.out.print(rowSum + (i < 2 ? ", " : ""));
        }
        System.out.println();

        // Task 20
        int[][] m20 = {{2, 8, 3, 1}, {9, 4, 6, 5}, {7, 0, 11, 2}};
        System.out.print("Task 20: ");
        for (int i = 0; i < 3; i++) {
            int max = m20[i][0];
            for (int j = 1; j < 4; j++) if (m20[i][j] > max) max = m20[i][j];
            System.out.print(max + (i < 2 ? ", " : ""));
        }
        System.out.println();

        sc.close();
    }
}

