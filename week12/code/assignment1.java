import java.util.Scanner;

public class assignment1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of students: ");
        int n = sc.nextInt();

        int[] scores = new int[n];
        int total = 0;

        for (int i = 0; i < scores.length; i++) {
            System.out.print("Enter the score for student #" + (i + 1) + ": ");
            scores[i] = sc.nextInt();
            total += scores[i];
        }

        double average = (double) total / scores.length;
        int highest = scores[0];
        int lowest = scores[0];

        for (int i = 1; i < scores.length; i++) {
            if (scores[i] > highest) highest = scores[i];
            if (scores[i] < lowest) lowest = scores[i];
        }

        System.out.println("\n--- Student Scores Summary ---");
        for (int i = 0; i < scores.length; i++) {
            String status = (scores[i] > 70) ? "PASS" : "FAIL";
            System.out.println("Student #" + (i + 1) + ": " + scores[i] + " (" + status + ")");
        }

        System.out.println("Average score : " + average);
        System.out.println("Highest score : " + highest);
        System.out.println("Lowest score  : " + lowest);

        sc.close();
    }
}
