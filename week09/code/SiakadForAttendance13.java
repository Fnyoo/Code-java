import java.util.Scanner;
<<<<<<< HEAD
=======

>>>>>>> origin/main
public class SiakadForAttendance13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double score, highest = 0, lowest = 100;
        int pass = 0, fail = 0;

<<<<<<< HEAD
        for (int i = 1; i <= 10; i++){
            System.out.print("Enter Score for student " + i + ":");
            score = sc.nextDouble();
=======
        for (int i = 1; i <= 10; i++) {
            System.out.print("Enter Score for student" + i + ":");
            score = sc.nextDouble();

>>>>>>> origin/main
            if (score > highest) {
                highest = score;
            }
            if (score < lowest) {
                lowest = score;
            }
<<<<<<< HEAD
            if (score >= 60){
                pass++; 
            }else{
                fail++;
            }
        }
        System.out.println("Highest score: " + highest);
        System.out.println("Lowest score: " + lowest);
        System.out.println("Number of students passed: " + pass);
        System.out.println("Number of students failed: " + fail);
    sc.close();
=======

            // Passing threshold: minimum score of 60
            if (score >= 60) {
                pass++;
            } else {
                fail++;
            }
        }

        System.out.println("Highest score: " + highest);
        System.out.println("Lowest score: " + lowest);
        System.out.println("Students passed: " + pass);
        System.out.println("Students failed: " + fail);

        sc.close();
>>>>>>> origin/main
    }
}
