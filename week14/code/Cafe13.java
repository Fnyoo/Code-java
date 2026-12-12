import java.util.Scanner;
public class Cafe13 {
    public static void Menu(String customerName, boolean isMember) {
        System.out.println("Welcome, " + customerName + "!");
        if (isMember) {
            System.out.println("You are a member, enjoy 10% off every purchase!");
        }
        System.out.println("===== CAFE RESTAURANT MENU =====");
        System.out.println("1. Black Coffee Rp 15,000");
        System.out.println("2. Cappuccino Rp 20,000");
        System.out.println("3. Latte Rp 22,000");
        System.out.println("4. Teh Tarik Rp 12,000");
        System.out.println("5. Toast Rp 10,000");
        System.out.println("6. Fried Noodles Rp 18,000");
        System.out.println("================================");
        System.out.println("Please choose the menu you would like.");
    }
    public static int calculateTotalPrice13(int menuChoice, int itemCount) {
        int[] itemPrices = {15000, 20000, 22000, 12000, 10000, 18000};
        int totalPrice = itemPrices[menuChoice - 1] * itemCount;
        return totalPrice;
    }
    public static int calculateDiscount(int total, String promoCode, boolean isMember) {
        int discount = 0;
        if (promoCode.equals("DISCOUNT50")) {
            discount += total * 50 / 100;
        } else if (promoCode.equals("DISCOUNT30")) {
            discount += total * 30 / 100;
        } else {
            System.out.println("Invalid promo code");
        }
        if (isMember) {
            discount += total * 10 / 100;
        }
        return discount;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean isMember = true;
        Menu("Andi", isMember);
        int grandTotal = 0;
        String orderMore;
        do {
            System.out.print("\nEnter the menu number you want to order (1-6): ");
            int menuChoice = sc.nextInt();
            if (menuChoice < 1 || menuChoice > 6) {
                System.out.println("Menu not available");
            } else {
                System.out.print("Enter the number of items you want to order: ");
                int itemCount = sc.nextInt();
                grandTotal += calculateTotalPrice13(menuChoice, itemCount);
            }
            System.out.print("Do you want to order another menu (y/n)? ");
            orderMore = sc.next();
        } while (orderMore.equalsIgnoreCase("y"));
        System.out.print("Enter promo code (or type NONE): ");
        String promoCode = sc.next();
        int discountAmount = calculateDiscount(grandTotal, promoCode, isMember);
        int finalPayment = grandTotal - discountAmount;
        System.out.println("\n===== PAYMENT SUMMARY =====");
        System.out.println("Total Price   : Rp" + grandTotal);
        System.out.println("Total Discount: Rp" + discountAmount);
        System.out.println("Total to Pay  : Rp" + finalPayment);
        sc.close();
    }
}
