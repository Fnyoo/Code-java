public class CafeVisitors13 {
    static void listVisitors(int tableNumber, String... visitorNames) {
        System.out.println("Table " + tableNumber + " - Visitor Name List:");
        for (String name : visitorNames) {
            System.out.println("- " + name);
        }
        System.out.println();
    }
    static int calculateTotalPurchase(int... prices) {
        int total = 0;
        for (int price : prices) {
            total += price;
        }
        return total;
    }
    public static void main(String[] args) {
        listVisitors(1, "Ali", "Budi", "Citra");
        listVisitors(2, "Andi");
        listVisitors(3, "Doni", "Eti", "Fahmi", "Galih");
        String[] guests = {"Ali", "Budi", "Citra"};
        listVisitors(4, guests);
        System.out.println("Total purchase (1 item) : Rp" + calculateTotalPurchase(15000));
        System.out.println("Total purchase (3 items): Rp" + calculateTotalPurchase(15000, 20000, 12000));
        System.out.println("Total purchase (5 items): Rp" + calculateTotalPurchase(15000, 20000, 22000, 10000, 18000));
    }
}
