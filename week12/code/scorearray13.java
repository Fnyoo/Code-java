import java.util.Scanner;

public class scorearray13 {
    public static void main(String[] args) {
        int[] finalscores = new int[10];
        Scanner sc = new Scanner(System.in);

        for (int i = 0; i < finalscores.length; i++) {
            System.out.print("Enter the score for student #" + (i + 1) + ":");
            finalscores[i] = sc.nextInt();
        }
        for (int i = 0; i < finalscores.length; i++) {
            String status = (finalscores[i] > 70) ? "PASS" : "FAIL";
            System.out.println("Student #" + (i + 1) + ": " + finalscores[i] + " (" + status + ") ");
        }
        sc.close();
    }
}
