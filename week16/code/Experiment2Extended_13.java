import java.util.Scanner;

public class Experiment2Extended_13 {
    // Versi rekursif + mencetak deret perkalian (Pertanyaan 3)
    static int calculatePower(int x, int y) {
        if (y == 0) {
            System.out.print("1");
            return (1);
        } else {
            System.out.print(x + "x");
            return (x * calculatePower(x, y - 1));
        }
    }

    // Versi iteratif sebagai pembanding (Pertanyaan 4)
    static int calculatePowerIterative(int x, int y) {
        int result = 1;
        for (int i = 1; i <= y; i++) {
            result *= x;
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number, exponent;

        System.out.print("Number to calculate: ");
        number = sc.nextInt();
        System.out.print("Exponent: ");
        exponent = sc.nextInt();

        System.out.print("Recursive series: ");
        int recursiveResult = calculatePower(number, exponent);
        System.out.println(" = " + recursiveResult);

        int iterativeResult = calculatePowerIterative(number, exponent);
        System.out.println("Iterative result: " + iterativeResult);

        sc.close();
    }
}
