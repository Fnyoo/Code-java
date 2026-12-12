import java.util.Scanner;
public class laundrysummary2_13 {
    static void inputLaundryData(int[][] data, String[] services, int numDays, Scanner sc) {
        for (int i = 0; i < services.length; i++) {
            System.out.println("\nEnter laundry weight (kg) for " + services[i] + ":");
            for (int j = 0; j < numDays; j++) {
                System.out.print("  Day " + (j + 1) + ": ");
                data[i][j] = sc.nextInt();
            }
        }
    }
    static void displayTable(int[][] data, String[] services, int[] prices, int numDays) {
        System.out.println("\n==================== LAUNDRY WEIGHT SUMMARY (KG) ====================");
        System.out.printf("%-15s %-12s", "Service", "Price/kg");
        for (int j = 0; j < numDays; j++) {
            System.out.printf("%-8s", "Day " + (j + 1));
        }
        System.out.println();
        System.out.println("---------------------------------------------------------------------");
        for (int i = 0; i < services.length; i++) {
            System.out.printf("%-15s Rp%,-10d", services[i], prices[i]);
            for (int j = 0; j < numDays; j++) {
                System.out.printf("%-8d", data[i][j]);
            }
            System.out.println();
        }
    }
    static int totalPerService(int[][] data, int serviceIndex) {
        int total = 0;
        for (int j = 0; j < data[serviceIndex].length; j++) {
            total += data[serviceIndex][j];
        }
        return total;
    }
    static void displayHighestService(int[][] data, String[] services) {
        int maxIndex = 0;
        int maxTotal = totalPerService(data, 0);
        for (int i = 1; i < services.length; i++) {
            int currentTotal = totalPerService(data, i);
            if (currentTotal > maxTotal) {
                maxTotal = currentTotal;
                maxIndex = i;
            }
        }
        System.out.println("\nService with Highest Total Weight: " + services[maxIndex] + " (" + maxTotal + " kg)");
    }
    static int busiestDay(int[][] data) {
        int busiestIndex = 0;
        int maxDayWeight = 0;
        for (int j = 0; j < data[0].length; j++) {
            int dayTotal = 0;
            for (int i = 0; i < data.length; i++) {
                dayTotal += data[i][j];
            }
            if (j == 0 || dayTotal > maxDayWeight) {
                maxDayWeight = dayTotal;
                busiestIndex = j;
            }
        }
        return busiestIndex;
    }
    static void displayIncome(int[][] data, String[] services, int[] prices, int numDays) {
        int grandTotalIncome = 0;
        System.out.println("\n===== INCOME SUMMARY =====");
        for (int i = 0; i < services.length; i++) {
            int serviceWeight = totalPerService(data, i);
            int serviceIncome = serviceWeight * prices[i];
            grandTotalIncome += serviceIncome;
            System.out.printf("%-15s: %d kg x Rp%,d = Rp%,d%n",
            services[i], serviceWeight, prices[i], serviceIncome);
        }
        System.out.printf("Total Income over %d Days: Rp%,d%n", numDays, grandTotalIncome);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of services: ");
        int numServices = sc.nextInt();
        System.out.print("Enter the number of days: ");
        int numDays = sc.nextInt();
        sc.nextLine();
        String[] services = new String[numServices];
        int[] prices = new int[numServices];
        int[][] data = new int[numServices][numDays];
        for (int i = 0; i < numServices; i++) {
            System.out.print("\nEnter service " + (i + 1) + " name: ");
            services[i] = sc.nextLine();
            System.out.print("Enter price/kg for " + services[i] + ": ");
            prices[i] = sc.nextInt();
            sc.nextLine();
        }
        inputLaundryData(data, services, numDays, sc);
        displayTable(data, services, prices, numDays);
        displayHighestService(data, services);
        int busiestIdx = busiestDay(data);
        System.out.println("Busiest Day: Day " + (busiestIdx + 1) + " (index " + busiestIdx + ")");
        displayIncome(data, services, prices, numDays);
        sc.close();
    }
}
