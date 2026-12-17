
import java.util.Scanner;

public class quest2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String dayType;
        int age;
        int basePrice = 0;
        double discount = 0;
        double surcharge = 0;
        double discountAmount;
        double surchargeAmount;
        double totalPayment;

        System.out.print("Enter day type (weekday/weekend): ");
        dayType = sc.nextLine().toLowerCase();

        System.out.print("Enter viewer age: ");
        age = sc.nextInt();

        if ((!dayType.equals("weekday") &&
             !dayType.equals("weekend")) || age <= 0) {

            System.out.println(
                "Invalid input! Please check your entries."
            );

        } else {

            if (dayType.equals("weekday")) {
                basePrice = 40000;

                if (age <= 12) {
                    discount = 0.50;
                } else if (age >= 60) {
                    discount = 0.30;
                }

            } else if (dayType.equals("weekend")) {
                basePrice = 50000;

                if (age <= 12) {
                    discount = 0.30;
                } else if (age >= 60) {
                    discount = 0.10;
                }

                if (age >= 18 && age <= 25) {
                    surcharge = 0.05;
                }
            }

            discountAmount = basePrice * discount;
            surchargeAmount = basePrice * surcharge;

            totalPayment = basePrice
                         - discountAmount
                         + surchargeAmount;

            System.out.println("Base price: " + basePrice);

            System.out.println("Discount: "
                + (int)(discount * 100) + "% ("
                + (int)discountAmount + ")");

            System.out.println("Surcharge: "
                + (int)(surcharge * 100) + "% ("
                + (int)surchargeAmount + ")");

            System.out.println("Total payment: "
                + (int)totalPayment);
        }

        sc.close();
    }
}
