import java.util.Scanner;

public class Assignment2_13 {
    static double discount(double price, int stage) {
        if (stage == 0) {
            return price;
        }
        double result = discount(price, stage - 1) * 0.9;
        System.out.printf("Price after discount stage %d: Rp%.2f%n", stage, result);
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the initial price: ");
        double price = sc.nextDouble();
        System.out.print("Enter the number of discount stages: ");
        int stage = sc.nextInt();

        System.out.println();
        double finalPrice = discount(price, stage);
        System.out.printf("%nFinal price: Rp%.2f%n", finalPrice);

        sc.close();
    }
}
