import java.util.Scanner;

public class studentgrade13 { // Ganti AttendanceNo dengan nomor absen Anda

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int studentCount = 0;
        int passCount = 0;
        int failCount = 0;
        String answer;

        do {
            System.out.print("\nInput student name: ");
            String name = sc.nextLine();

            double quiz = 0, midterm = 0, finalExam = 0;

            for (int k = 1; k <= 3; k++) {
                String label = (k == 1) ? "Quiz" : (k == 2) ? "Midterm" : "Final Exam";
                double score;
                while (true) {
                    System.out.print("Input " + label + " score (0-100): ");
                    score = sc.nextDouble();
                    if (score >= 0 && score <= 100) {
                        break;
                    } else {
                        System.out.println("Invalid score, please try again!");
                    }
                }

                if (k == 1) quiz = score;
                else if (k == 2) midterm = score;
                else finalExam = score;
            }

            double assignmentTotal = 0;
            for (int j = 1; j <= 5; j++) {
                double score;
                while (true) {
                    System.out.print("Input Assignment " + j + " score (0-100): ");
                    score = sc.nextDouble();
                    if (score >= 0 && score <= 100) {
                        break;
                    } else {
                        System.out.println("Invalid score, please try again!");
                    }
                }
                assignmentTotal += score;
            }

            double averageAssignment = assignmentTotal / 5.0;
            double finalGrade = calculateFinalGrade(quiz, midterm, finalExam, averageAssignment);
            String status = determineStatus(finalGrade);

            System.out.printf("Student: %s | Final Grade: %.2f | Status: %s\n", name, finalGrade, status);

            studentCount++;
            if (status.equals("PASS")) {
                passCount++;
            } else {
                failCount++;
            }

            sc.nextLine();
            System.out.print("Add another student? (y/n): ");
            answer = sc.nextLine();

        } while (answer.equalsIgnoreCase("y"));

        System.out.println("\n--- Class Summary ---");
        System.out.println("Total students: " + studentCount);
        System.out.println("Passed: " + passCount);
        System.out.println("Failed: " + failCount);
    }

    public static double calculateFinalGrade(double quiz, double midterm, double finalExam, double averageAssignment) {
        return (0.35 * quiz) + (0.15 * midterm) + (0.30 * finalExam) + (0.20 * averageAssignment);
    }

    public static String determineStatus(double finalGrade) {
        if (finalGrade > 50) {
            return "PASS";
        } else {
            return "FAIL";
        }
    }
}