import java.util.Scanner;

public class Experiment3Extended_13 {
    static double calculateProfit(double balance, int years, double profitPercent) {
        if (years == 0) {
            return (balance);
        } else {
            double multiplier = 1 + (profitPercent / 100.0);
            return (multiplier * calculateProfit(balance, years - 1, profitPercent));
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double initialBalance, profitPercent;
        int years;

        System.out.print("Initial balance amount: ");
        initialBalance = sc.nextDouble();
        System.out.print("Investment duration (years): ");
        years = sc.nextInt();
        System.out.print("Profit percentage (%): ");
        profitPercent = sc.nextDouble();

        System.out.print("Balance after " + years + " years: ");
        System.out.println(calculateProfit(initialBalance, years, profitPercent));

        sc.close();
    }
}
