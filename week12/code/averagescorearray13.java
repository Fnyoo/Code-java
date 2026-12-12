import java.util.Scanner;
public class averagescorearray13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] studentscores = new int[10];
        int total = 0;
        int passed = 0;
        double average;
        for (int i = 0; i < studentscores.length; i++) {
            System.out.print("Enter the score for student #" + (i + 1) + ":");
            studentscores[i] = sc.nextInt();
            total += studentscores[i];
            if (studentscores[i] > 70) {
                passed++;
            }
        }
        average = (double) total / studentscores.length;
        System.out.println("Total score: " + total);
        System.out.println("Average: " + average);
        int highest = studentscores[0];
        int lowest = studentscores[0];
        for (int i = 1; i < studentscores.length; i++) {
            if (studentscores[i] > highest) highest = studentscores[i];
            if (studentscores[i] < lowest) lowest = studentscores[i];
        }
        System.out.println("Highest score: " + highest);
        System.out.println("Lowest score: " + lowest);
        System.out.println("Number of students passed: " + passed);
        String category;
        if (average >= 85) {
            category = "EXCELENT";
        } else if (average >= 70) {
            category = "GOOD";
        } else {
            category = "NEEDS IMPROVMENT";
        }
        System.out.println("Class Category: " + category);
        sc.close();
    }
}
