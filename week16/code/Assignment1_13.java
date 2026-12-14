import java.util.Scanner;

public class Assignment1_13 {
    static int sumRecursive(int n, boolean odd) {
        if (n == 0) {
            return 0;
        }
        int total = sumRecursive(n - 1, odd);
        int number;
        if (odd) {
            number = 2 * n - 1;
        } else {
            number = 2 * n;
        }
        if (n == 1) {
            System.out.print(number);
        } else {
            System.out.print(" + " + number);
        }
        return total + number;
    }

    static int sumIterative(int n, boolean odd) {
        int total = 0;
        for (int i = 1; i <= n; i++) {
            int number;
            if (odd) {
                number = 2 * i - 1;
            } else {
                number = 2 * i;
            }
            if (i == 1) {
                System.out.print(number);
            } else {
                System.out.print(" + " + number);
            }
            total += number;
        }
        return total;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter attendance number: ");
        int attendance = sc.nextInt();
        System.out.print("Enter N: ");
        int n = sc.nextInt();

        boolean odd = attendance % 2 != 0;
        if (odd) {
            System.out.println("\nOdd Attendance Number:");
        } else {
            System.out.println("\nEven Attendance Number:");
        }

        System.out.print("\nRecursive:\n");
        int recursiveResult = sumRecursive(n, odd);
        System.out.println(" = " + recursiveResult);

        System.out.print("\nIterative:\n");
        int iterativeResult = sumIterative(n, odd);
        System.out.println(" = " + iterativeResult);

        System.out.println("\nComparison:");
        if (recursiveResult == iterativeResult) {
            System.out.println("Both results are equal.");
        } else {
            System.out.println("Both results are different.");
        }

        sc.close();
    }
}
