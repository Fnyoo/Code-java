import java.util.Scanner;

public class internet13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double[] testResults = new double[5];
        int failedCount = 0;

        for (int i = 0; i < 5; i++) {
            System.out.print("Test #" + (i + 1) + " (Mbps): ");
            testResults[i] = sc.nextDouble();

            if (testResults[i] == 0) {
                failedCount++;
            }
        }

        System.out.println("Failed test: " + failedCount);

        double average = calculateAverage(testResults, failedCount);
        System.out.println("Average speed: " + average + " Mbps");

        String status = determineStatus(average);
        System.out.println("Status: " + status);

        sc.close();
    }

    public static double calculateAverage(double[] testResults, int failedCount) {
        double total = 0;
        int successCount = testResults.length - failedCount;

        for (int i = 0; i < testResults.length; i++) {
            total += testResults[i];
        }

        if (successCount == 0) {
            return 0;
        }

        return total / successCount;
    }

    public static String determineStatus(double average) {
        if (average >= 20) {
            return "ACCEPTABLE";
        } else {
            return "NOT ACCEPTABLE";
        }
    }
}
