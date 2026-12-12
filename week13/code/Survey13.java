import java.util.Scanner;
public class Survey13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final int NUM_RESPONDENTS = 10;
        final int NUM_QUESTIONS = 6;
        int[][] survey = new int[NUM_RESPONDENTS][NUM_QUESTIONS];
        for (int i = 0; i < survey.length; i++) {
            System.out.println("=== Respondent " + (i + 1) + " ===");
            for (int j = 0; j < survey[i].length; j++) {
                int score;
                while (true) {
                    System.out.print("Answer for question " + (j + 1) + " (1-5): ");
                    score = sc.nextInt();
                    if (score >= 1 && score <= 5) {
                        break;
                    }
                    System.out.println("Invalid input! Please enter a score between 1 and 5.");
                }
                survey[i][j] = score;
            }
            System.out.println();
        }
        System.out.println("=== Average Score per Respondent ===");
        for (int i = 0; i < survey.length; i++) {
            double totalPerRespondent = 0;
            for (int j = 0; j < survey[i].length; j++) {
                totalPerRespondent += survey[i][j];
            }
            double avgRespondent = totalPerRespondent / survey[i].length;
            System.out.printf("Respondent %d: %.2f\n", (i + 1), avgRespondent);
        }
        System.out.println("\n=== Average Score per Question ===");
        for (int j = 0; j < survey[0].length; j++) {
            double totalPerQuestion = 0;
            for (int i = 0; i < survey.length; i++) {
                totalPerQuestion += survey[i][j];
            }
            double avgQuestion = totalPerQuestion / survey.length;
            System.out.printf("Question %d: %.2f\n", (j + 1), avgQuestion);
        }
        double totalOverall = 0;
        for (int i = 0; i < survey.length; i++) {
            for (int j = 0; j < survey[i].length; j++) {
                totalOverall += survey[i][j];
            }
        }
        double overallAverage = totalOverall / (NUM_RESPONDENTS * NUM_QUESTIONS);
        System.out.printf("\nOverall Average Score: %.2f\n", overallAverage);
    }
}
