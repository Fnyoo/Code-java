import java.util.Scanner;

public class lol {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double[] testResults = new double[5];
        int failedCount = 0;

        // Input five test results
        for (int i = 0; i < 5; i++) {
            System.out.print("Test #" + (i + 1) + " (Mbps): ");
            testResults[i] = sc.nextDouble();

            if (testResults[i] == 0) {
                failedCount++;
            }
        }

        // Calculate average speed
        double average = calculateAverage(testResults, failedCount);

        // Determine connection status
        String status = determineStatus(average);

        // Display results
        System.out.println("\nFailed tests: " + failedCount);
        System.out.println("Average speed: " + average + " Mbps");
        System.out.println("Status: " + status);

        sc.close();
    }

    // Function to calculate average of successful tests
    public static double calculateAverage(double[] testResults, int failedCount) {
        double total = 0;
        int successCount = testResults.length - failedCount;

        for (double value : testResults) {
            total += value;
        }

        if (successCount == 0) {
            return 0;
        }

        return total / successCount;
    }

    // Function to determine connection status
    public static String determineStatus(double average) {
        if (average < 20) {
            return "ACCEPTABLE";
        } else {
            return "NOT ACCEPTABLE";
        }
    }
}
