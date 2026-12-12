import java.util.Scanner;
public class WasteBank13 {
    static double[] inputDeposits(int n) {
        Scanner sc = new Scanner(System.in);
        double[] deposits = new double[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter deposit weight (kg) for Customer " + (i + 1) + ": ");
            deposits[i] = sc.nextDouble();
        }
        return deposits;
    }
    static void displayDeposits(double[] deposits) {
        System.out.println("\n===== CUSTOMER WASTE DEPOSITS =====");
        for (int i = 0; i < deposits.length; i++) {
            System.out.printf("Customer %d: %.2f kg%n", (i + 1), deposits[i]);
        }
    }
    static double totalDeposits(double[] deposits) {
        double total = 0;
        for (double weight : deposits) {
            total += weight;
        }
        return total;
    }
    static double calculateBalance(double weight, double pricePerKg) {
        return weight * pricePerKg;
    }
    static int topDepositor(double[] deposits) {
        int maxIndex = 0;
        for (int i = 1; i < deposits.length; i++) {
            if (deposits[i] > deposits[maxIndex]) {
                maxIndex = i;
            }
        }
        return maxIndex;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double pricePerKg = 3000;
        System.out.print("Enter the number of customers (N): ");
        int n = sc.nextInt();
        double[] deposits = inputDeposits(n);
        displayDeposits(deposits);
        double totalWeight = totalDeposits(deposits);
        System.out.printf("%nTotal Waste Deposits: %.2f kg%n", totalWeight);
        System.out.println("\n===== CUSTOMER BALANCES (Rp3,000/kg) =====");
        for (int i = 0; i < deposits.length; i++) {
            double balance = calculateBalance(deposits[i], pricePerKg);
            System.out.printf("Customer %d: Rp%,.2f%n", (i + 1), balance);
        }
        int topIndex = topDepositor(deposits);
        System.out.printf("%nTop Depositor: Customer %d (index %d) with %.2f kg%n",
        (topIndex + 1), topIndex, deposits[topIndex]);
        sc.close();
    }
}
