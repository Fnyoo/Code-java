**BASIC PROGRAMMING PRACTICUM REPORT**

# SESSION 15 – 1D Arrays, 2D Arrays, and Functions

| Data | Keterangan |
|---|---|
| Nama | Fauz Dino |
| NIM | 264107020241 |
| Prodi | D-IV Informatics Engineering |
| Kelas | 1I |

## 1. Objectives

- Students are able to review the concepts of one-dimensional arrays, two-dimensional arrays, and functions in Java.

- Students are able to choose the right array structure (1D or 2D) based on the needs of a case study.

- Students are able to separate program logic into functions that are called from main

## Assignment 1 : Internet Speed Evaluation for One Customer

![Gambar 1](images/image1.png)

```java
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
```

### Output

![Gambar 2](images/image2.png)

## Assignment 2 : Work Hours Summary for Several Employees

![Gambar 3](images/image3.png)

### Source code

```java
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
```

### Output

![Gambar 4](images/image4.png)

## Assignment 3 : Student Grade Summary Using Function

![Gambar 5](images/image5.png)

### Source code

```java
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
```

### Output

![Gambar 6](images/image6.png)
