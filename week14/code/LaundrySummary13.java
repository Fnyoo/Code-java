import java.util.Scanner;
public class LaundrySummary13 {
    static void inputLaundryData(int[][] data, String[] services, String[] days, Scanner sc) {
        for (int i = 0; i < services.length; i++) {
            System.out.println("\nEnter laundry weight (kg) for " + services[i] + ":");
            for (int j = 0; j < days.length; j++) {
                System.out.print("  " + days[j] + ": ");
                data[i][j] = sc.nextInt();
            }
        }
    }
    static void displayTable(int[][] data, String[] services, int[] prices, String[] days) {
        System.out.println("\n==================== LAUNDRY WEIGHT SUMMARY (KG) ====================");
        System.out.printf("%-15s %-12s", "Service", "Price/kg");
        for (String day : days) {
            System.out.printf("%-8s", day);
        }
        System.out.println();
        System.out.println("---------------------------------------------------------------------");
        for (int i = 0; i < services.length; i++) {
            System.out.printf("%-15s Rp%,-10d", services[i], prices[i]);
            for (int j = 0; j < days.length; j++) {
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
    static void displayIncome(int[][] data, String[] services, int[] prices) {
        int grandTotalIncome = 0;
        System.out.println("\n===== INCOME SUMMARY =====");
        for (int i = 0; i < services.length; i++) {
            int serviceWeight = totalPerService(data, i);
            int serviceIncome = serviceWeight * prices[i];
            grandTotalIncome += serviceIncome;
            System.out.printf("%-15s: %d kg x Rp%,d = Rp%,d%n",
            services[i], serviceWeight, prices[i], serviceIncome);
        }
        System.out.printf("Total Income over 6 Days: Rp%,d%n", grandTotalIncome);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] services = {"Wash & Dry", "Wash & Iron", "Iron Only", "Express"};
        int[] prices = {6000, 8000, 5000, 12000};
        String[] days = {"Mon", "Tue", "Wed", "Thu", "Fri", "Sat"};
        int[][] data = new int[services.length][days.length];
        inputLaundryData(data, services, days, sc);
        displayTable(data, services, prices, days);
        displayHighestService(data, services);
        int busiestIdx = busiestDay(data);
        System.out.println("Busiest Day: " + days[busiestIdx] + " (index " + busiestIdx + ")");
        displayIncome(data, services, prices);
        sc.close();
    }
}
