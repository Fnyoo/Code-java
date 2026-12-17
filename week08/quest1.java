
import java.util.Scanner;

public class quest1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String time, temperature;
        int basePrice = 0;
        double discount = 0;
        double discountAmount, totalPayment;

        System.out.print("Enter time (morning/afternoon/evening): ");
        time = sc.nextLine().toLowerCase();

        System.out.print("Enter drink temperature (hot/cold): ");
        temperature = sc.nextLine().toLowerCase();

        if (time.equals("morning") && temperature.equals("hot")) {
            basePrice = 15000;
            discount = 0.10;
        } else if (time.equals("morning") && temperature.equals("cold")) {
            basePrice = 18000;
        } else if (time.equals("afternoon") && temperature.equals("hot")) {
            basePrice = 20000;
            discount = 0.05;
        } else if (time.equals("afternoon") && temperature.equals("cold")) {
            basePrice = 22000;
            discount = 0.05;
        } else if (time.equals("evening") && temperature.equals("hot")) {
            basePrice = 17000;
        } else if (time.equals("evening") && temperature.equals("cold")) {
            basePrice = 19000;
            discount = 0.15;
        } else {
            System.out.println("Invalid input. Please make sure time = (morning/afternoon/evening) and temperature = (hot/cold).");
            sc.close();
            return;
        }

        discountAmount = basePrice * discount;
        totalPayment = basePrice - discountAmount;

        System.out.println("Base price: " + basePrice);
        System.out.println("Discount: " + (int)(discount * 100)
                           + "% (" + (int)discountAmount + ")");
        System.out.println("Total payment: " + (int)totalPayment);

        sc.close();
    }
}
