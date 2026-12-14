
import java.util.Scanner;

public class Employee_AttendanceNo {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of employees: ");
        int numberOfEmployees = sc.nextInt();
        sc.nextLine();

        
        String[] names = new String[numberOfEmployees];
        int[][] workingHours = new int[numberOfEmployees][5];

        int[] dailyTotal = new int[5];

        // Input employee data
        for (int i = 0; i < numberOfEmployees; i++) {
            System.out.println("\nEmployee #" + (i + 1));

            System.out.print("Enter employee name: ");
            names[i] = sc.nextLine();

            for (int j = 0; j < 5; j++) {
                while (true) {
                    System.out.print("Day " + (j + 1) + " hours: ");
                    int hours = sc.nextInt();

                    if (hours >= 0 && hours <= 12) {
                        workingHours[i][j] = hours;
                        dailyTotal[j] += hours;
                        break;
                    } else {
                        System.out.println("Invalid hours, please try again!");
                    }
                }
            }
            sc.nextLine();
        }

        // Display employee summary
        System.out.println("\n===== EMPLOYEE SUMMARY =====");

        for (int i = 0; i < numberOfEmployees; i++) {
            int total = 0;

            for (int j = 0; j < 5; j++) {
                total += workingHours[i][j];
            }

            int maxHours = findMaxHours(workingHours[i]);
            String status = determineOvertimeStatus(total);

            System.out.println("\nEmployee: " + names[i]);
            System.out.println("Total hours: " + total);
            System.out.println("Maximum hours in one day: " + maxHours);
            System.out.println("Status: " + status);
        }

        // Display total hours for each day
        System.out.println("\n===== DAILY WORKING HOURS =====");

        int highestDay = 0;

        for (int j = 0; j < 5; j++) {
            System.out.println("Day " + (j + 1) + ": " + dailyTotal[j]);

            if (dailyTotal[j] > dailyTotal[highestDay]) {
                highestDay = j;
            }
        }

        System.out.println("Highest working hours: Day "
                + (highestDay + 1) + " (" + dailyTotal[highestDay] + " hours)");

        sc.close();
    }

    // Function to find maximum working hours
    public static int findMaxHours(int[] hours) {
        int max = hours[0];

        for (int i = 1; i < hours.length; i++) {
            if (hours[i] > max) {
                max = hours[i];
            }
        }

        return max;
    }

    // Function to determine overtime status
    public static String determineOvertimeStatus(int totalHours) {
        if (totalHours > 40) {
            return "OVERTIME";
        } else {
            return "NO OVERTIME";
        }
    }
}
