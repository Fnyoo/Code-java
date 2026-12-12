# Basic Programming Practicum Report
## Arrays 2

**Department of Information Technology — Politeknik Negeri Malang — 2026/2027**

| | |
|---|---|
| **Name** | Fauz Dino |
| **NIM** | 264107020241 |
| **Study Program** | D-IV Informatics Engineering |
| **Class** | 1I |

## Objectives

After completing this jobsheet, students are able to:

• Declare, instantiate, and initialize 2-dimensional arrays in Java.

• Access and fill elements of a 2-dimensional array using row and column indices.

• Process 2-dimensional arrays with nested loops, using both for and foreach.

• Create 2-dimensional arrays whose rows have different lengths (*jagged arrays*).

• Compute row averages and column averages in a real case study.

---

## Experiment 1: Declaration, Initialization, and Displaying a 2-Dimensional Array

![exp1-code](images/exp1-code.png)

Output:

![exp1-output](images/exp1-output.png)

### Questions

**1.Must the elements of an array be filled in order, starting from index 0? Explain!**

Answer: No, they do not have to be filled in order. Array elements can be assigned in any arbitrary sequence as long as the target row and column indices stay within the valid bounds of the array (0 to length - 1)

**2. Temporarily comment out the line audience[3][1] = "Hana";, then compile and run again.**

What is printed for row 4 now? Explain using the default values of arrays.

Answe: Row 4 will print Gisel null. This happens because the array has a String data type (a reference/object type), and the default value for an uninitialized String array element in Java is null.

**3. Restore the line you commented out in Question 2. Why is it important to fill every element**

before the array is displayed?

Answer: It prevents null values from appearing in the output and avoids a NullPointerException if the program later invokes methods (such as .length(), .equals(), or String.join()) on those array elements.

**4. Add the following code after Step 4. Explain the purpose of audience.length and audience[0].length!**

![exp1-q4](images/exp1-q4.png)

Answer:

audience.length: Returns the total number of rows in the 2 dimensional array (4).

audience[0].length: Returns the number of columns in the first row, which is at index 0 (2).

**5. Do audience[0].length, audience[1].length, audience[2].length, and audience[3].length**

have the same value? Why?

Answer: Yes, all of them evaluate to 2 because the array was instantiated as a regular rectangular 2-dimensional array using new String[4][2], meaning every row automatically has the exact same number of columns.

**6. Modify the code in Question 4 to display the length of every row using a for loop. Compile,**

run, and observe the result.

![exp1-q6](images/exp1-q6.png)

Answer:

```java
public class Cinema13 {
    public static void main(String[] args) {
        String[][] audience = new String[4][2];
        audience[0][0] = "Amin";
        audience[0][1] = "Bena";
        audience[1][0] = "Candra";
        audience[1][1] = "Dela";
        audience[2][0] = "Eka";
        audience[2][1] = "Farhan";
        audience[3][0] = "Gisel";
        audience[3][1] = "Hana";
        System.out.printf("%s \t %s\n", audience[0][0], audience[0][1]);
        System.out.printf("%s \t %s\n", audience[1][0], audience[1][1]);
        System.out.printf("%s \t %s\n", audience[2][0], audience[2][1]);
        System.out.printf("%s \t %s\n", audience[3][0], audience[3][1]);
        System.out.println(audience.length);
        for (int i = 0; i < audience.length; i++) {
            System.out.println("Length of row " + (i + 1) + ": " + audience[i].length);
        }
    }
}
```

**7. Modify the code in Question 5 to display the length of every row using a foreach loop. Compile, run, and observe the result.**

![exp1-q7](images/exp1-q7.png)

Answer:

```java
public class Cinema13 {
    public static void main(String[] args) {
        String[][] audience = new String[4][2];
        audience[0][0] = "Amin";
        audience[0][1] = "Bena";
        audience[1][0] = "Candra";
        audience[1][1] = "Dela";
        audience[2][0] = "Eka";
        audience[2][1] = "Farhan";
        audience[3][0] = "Gisel";
        audience[3][1] = "Hana";
        System.out.printf("%s \t %s\n", audience[0][0], audience[0][1]);
        System.out.printf("%s \t %s\n", audience[1][0], audience[1][1]);
        System.out.printf("%s \t %s\n", audience[2][0], audience[2][1]);
        System.out.printf("%s \t %s\n", audience[3][0], audience[3][1]);
        System.out.println(audience.length);
        for (String[] rowAudience : audience) {
            System.out.println("Row length: " + rowAudience.length);
        }
    }
}
```

**8. Add code to display the names in row 3 (index 2) using a for loop. Compile, run, and observe the result.**

![exp1-q8](images/exp1-q8.png)

Answer:

```java
public class Cinema13 {
    public static void main(String[] args) {
        String[][] audience = new String[4][2];
        audience[0][0] = "Amin";
        audience[0][1] = "Bena";
        audience[1][0] = "Candra";
        audience[1][1] = "Dela";
        audience[2][0] = "Eka";
        audience[2][1] = "Farhan";
        audience[3][0] = "Gisel";
        audience[3][1] = "Hana";
        System.out.printf("%s \t %s\n", audience[0][0], audience[0][1]);
        System.out.printf("%s \t %s\n", audience[1][0], audience[1][1]);
        System.out.printf("%s \t %s\n", audience[2][0], audience[2][1]);
        System.out.printf("%s \t %s\n", audience[3][0], audience[3][1]);
        System.out.println(audience.length);
        for (String[] rowAudience : audience) {
            System.out.println("Row length: " + rowAudience.length);
        }
        System.out.println("Audience in row 3: ");
        for (int i = 0; i < audience[2].length; i++) {
            System.out.println(audience[2][i]);
        }
    }
}
```

**9. Modify the code in Question 8 to use a foreach loop. Compile, run, and observe the result.**

![exp1-q9](images/exp1-q9.png)

Answer:

```java
public class Cinema13 {
    public static void main(String[] args) {
        String[][] audience = new String[4][2];
        audience[0][0] = "Amin";
        audience[0][1] = "Bena";
        audience[1][0] = "Candra";
        audience[1][1] = "Dela";
        audience[2][0] = "Eka";
        audience[2][1] = "Farhan";
        audience[3][0] = "Gisel";
        audience[3][1] = "Hana";
        System.out.printf("%s \t %s\n", audience[0][0], audience[0][1]);
        System.out.printf("%s \t %s\n", audience[1][0], audience[1][1]);
        System.out.printf("%s \t %s\n", audience[2][0], audience[2][1]);
        System.out.printf("%s \t %s\n", audience[3][0], audience[3][1]);
        System.out.println(audience.length);
        for (String[] rowAudience : audience) {
            System.out.println("Row length: " + rowAudience.length);
        }
        System.out.println("Audience in row 3: ");
        for (String name : audience[2]) {
            System.out.println(name);
        }
    }
}
```

**10. Modify the code in Question 9 to display the audience of every row. Use String.join(), compile, run, and observe the result.**

![exp1-q10](images/exp1-q10.png)

Answer:

```java
public class Cinema13 {
    public static void main(String[] args) {
        String[][] audience = new String[4][2];
        audience[0][0] = "Amin";
        audience[0][1] = "Bena";
        audience[1][0] = "Candra";
        audience[1][1] = "Dela";
        audience[2][0] = "Eka";
        audience[2][1] = "Farhan";
        audience[3][0] = "Gisel";
        audience[3][1] = "Hana";
        System.out.printf("%s \t %s\n", audience[0][0], audience[0][1]);
        System.out.printf("%s \t %s\n", audience[1][0], audience[1][1]);
        System.out.printf("%s \t %s\n", audience[2][0], audience[2][1]);
        System.out.printf("%s \t %s\n", audience[3][0], audience[3][1]);
        System.out.println(audience.length);
        for (String[] rowAudience : audience) {
            System.out.println("Row length: " + rowAudience.length);
        }
        for (int i = 0; i < audience.length; i++) {
            System.out.println("Audience in row " + (i + 1) + ": " + String.join(", ", audience[i]));
        }
    }
}
```

**11. In your opinion, what are the advantages and disadvantages of a foreach loop compared to**

a for loop?

Answer:

Advantages: The syntax is cleaner, easier to read, and eliminates off-by-one boundary mistakes (ArrayIndexOutOfBoundsException).

Disadvantages: It does not provide an index variable (i), so you cannot determine an element's position, directly modify array elements through the loop variable, iterate backward, or skip elements.

**12. What is the maximum row index of the array audience? Where does this value come from?**

Answer: The maximum row index is 3. This comes from subtracting 1 from the total row count (audience.length - 1 = 4 - 1 = 3) because array indices always start at 0.

**13. What is the maximum column index of the array audience? Is it the same for every row?**

Answer:

The maximum column index is 1 (audience[i].length - 1 = 2 - 1 = 1). Yes, it is the same for every row because all rows have the exact same column length (2).

**14. What does String.join() do? Explain the parameters it receives.**

Answer:

String.join() concatenates multiple String elements from an array or collection into a single String separated by a specified delimiter. Its first parameter is the delimiter (the separator string placed between elements, such as ", "), and its second parameter is the array or iterable of String elements to join (audience[i]).

---

## Experiment 2: Scanner and Loops for Input and Output of a 2-Dimensional Array

Source code:

![exp2-code](images/exp2-code.png)

Output:

![exp2-output](images/exp2-output.png)

### Questions

**1. Must the elements of an array be filled from Scanner in order, starting from index 0? Explain!**

Answer: No, they do not have to be filled sequentially. The user can input any valid row and column numbers in any order as long as those coordinates fall within the array's dimensions.

**2. Modify the program so that it shows the following menu:**

![exp2-menu](images/exp2-menu.png)

Answer:

```java
import java.util.Scanner;
public class CinemaWithScanner13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int row, col, menu;
        String name, choice;
        String[][] audience = new String[4][2];
        while (true) {
            System.out.println("\n=== CINEMA MENU ===");
            System.out.println("1. Enter audience data");
            System.out.println("2. Show the audience list");
            System.out.println("3. Exit");
            System.out.print("Choose menu (1-3): ");
            menu = sc.nextInt();
            sc.nextLine();
            switch (menu) {
                case 1:
                while (true) {
                    System.out.print("Enter name: ");
                    name = sc.nextLine();
                    System.out.print("Enter row: ");
                    row = sc.nextInt();
                    System.out.print("Enter column: ");
                    col = sc.nextInt();
                    sc.nextLine();
                    audience[row - 1][col - 1] = name;
                    System.out.print("Add another audience member? (y/n): ");
                    choice = sc.nextLine();
                    if (choice.equalsIgnoreCase("n")) {
                        break;
                    }
                }
                break;
                case 2:
                System.out.println("\nAudience List:");
                for (int i = 0; i < audience.length; i++) {
                    System.out.println("Row " + (i + 1) + ": " + String.join(", ", audience[i]));
                }
                break;
                case 3:
                System.out.println("Exiting program...");
                return;
                default:
                System.out.println("Invalid menu option!");
            }
        }
    }
}
```

**3. Modify the program to handle a row or column number that does not exist (for example**

row 7 or column 0).

Answer:

```java
import java.util.Scanner;
public class CinemaWithScanner13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int row, col, menu;
        String name, choice;
        String[][] audience = new String[4][2];
        while (true) {
            System.out.println("\n=== CINEMA MENU ===");
            System.out.println("1. Enter audience data");
            System.out.println("2. Show the audience list");
            System.out.println("3. Exit");
            System.out.print("Choose menu (1-3): ");
            menu = sc.nextInt();
            sc.nextLine();
            switch (menu) {
                case 1:
                while (true) {
                    System.out.print("Enter name: ");
                    name = sc.nextLine();
                    System.out.print("Enter row: ");
                    row = sc.nextInt();
                    System.out.print("Enter column: ");
                    col = sc.nextInt();
                    sc.nextLine();
                    if (row < 1 || row > audience.length || col < 1 || col > audience[row - 1].length) {
                        System.out.println("Row or column number is not available!");
                    } else {
                        audience[row - 1][col - 1] = name;
                    }
                    System.out.print("Add another audience member? (y/n): ");
                    choice = sc.nextLine();
                    if (choice.equalsIgnoreCase("n")) {
                        break;
                    }
                }
                break;
                case 2:
                System.out.println("\nAudience List:");
                for (int i = 0; i < audience.length; i++) {
                    System.out.println("Row " + (i + 1) + ": " + String.join(", ", audience[i]));
                }
                break;
                case 3:
                System.out.println("Exiting program...");
                return;
                default:
                System.out.println("Invalid menu option!");
            }
        }
    }
}
```

**4. In menu 1, display a warning if the chosen seat is already taken by another audience**

member, then ask for the row and column again.

![exp2-hint](images/exp2-hint.png)

Answer:

```java
import java.util.Scanner;
public class CinemaWithScanner13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int row, col, menu;
        String name, choice;
        String[][] audience = new String[4][2];
        while (true) {
            System.out.println("\n=== CINEMA MENU ===");
            System.out.println("1. Enter audience data");
            System.out.println("2. Show the audience list");
            System.out.println("3. Exit");
            System.out.print("Choose menu (1-3): ");
            menu = sc.nextInt();
            sc.nextLine();
            switch (menu) {
                case 1:
                while (true) {
                    System.out.print("Enter name: ");
                    name = sc.nextLine();
                    while (true) {
                        System.out.print("Enter row: ");
                        row = sc.nextInt();
                        System.out.print("Enter column: ");
                        col = sc.nextInt();
                        sc.nextLine();
                        if (row < 1 || row > audience.length || col < 1 || col > audience[row - 1].length) {
                            System.out.println("Row or column number is not available! Please enter again.");
                        } else if (audience[row - 1][col - 1] != null) {
                            System.out.println("Warning: Seat is already taken by another audience member! Please enter row and column again.");
                        } else {
                            break;
                        }
                    }
                    audience[row - 1][col - 1] = name;
                    System.out.print("Add another audience member? (y/n): ");
                    choice = sc.nextLine();
                    if (choice.equalsIgnoreCase("n")) {
                        break;
                    }
                }
                break;
                case 2:
                System.out.println("\nAudience List:");
                for (int i = 0; i < audience.length; i++) {
                    System.out.println("Row " + (i + 1) + ": " + String.join(", ", audience[i]));
                }
                break;
                case 3:
                System.out.println("Exiting program...");
                return;
                default:
                System.out.println("Invalid menu option!");
            }
        }
    }
}
```

**5. In menu 2, if a seat is empty (null), display *** instead of null.**

Answer:

```java
import java.util.Scanner;
public class CinemaWithScanner13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int row, col, menu;
        String name, choice;
        String[][] audience = new String[4][2];
        while (true) {
            System.out.println("\n=== CINEMA MENU ===");
            System.out.println("1. Enter audience data");
            System.out.println("2. Show the audience list");
            System.out.println("3. Exit");
            System.out.print("Choose menu (1-3): ");
            menu = sc.nextInt();
            sc.nextLine();
            switch (menu) {
                case 1:
                while (true) {
                    System.out.print("Enter name: ");
                    name = sc.nextLine();
                    while (true) {
                        System.out.print("Enter row: ");
                        row = sc.nextInt();
                        System.out.print("Enter column: ");
                        col = sc.nextInt();
                        sc.nextLine();
                        if (row < 1 || row > audience.length || col < 1 || col > audience[row - 1].length) {
                            System.out.println("Row or column number is not available! Please enter again.");
                        } else if (audience[row - 1][col - 1] != null) {
                            System.out.println("Warning: Seat is already taken by another audience member! Please enter row and column again.");
                        } else {
                            break;
                        }
                    }
                    audience[row - 1][col - 1] = name;
                    System.out.print("Add another audience member? (y/n): ");
                    choice = sc.nextLine();
                    if (choice.equalsIgnoreCase("n")) {
                        break;
                    }
                }
                break;
                case 2:
                System.out.println("\nAudience List:");
                for (int i = 0; i < audience.length; i++) {
                    System.out.print("Row " + (i + 1) + ": ");
                    for (int j = 0; j < audience[i].length; j++) {
                        String seat = (audience[i][j] == null) ? "***" : audience[i][j];
                        System.out.print(seat + (j < audience[i].length - 1 ? "\t" : ""));
                    }
                    System.out.println();
                }
                break;
                case 3:
                System.out.println("Exiting program...");
                return;
                default:
                System.out.println("Invalid menu option!");
            }
        }
    }
}
```

---

## Experiment 3: 2-Dimensional Array with Rows of Different Lengths

Source code:

![exp3-code](images/exp3-code.png)

Output:

![exp3-output](images/exp3-output.png)

### Questions

**1. What does Arrays.toString() do?**

Answer: Arrays.toString() converts the contents of a 1-dimensional array into a readable String formatted inside square brackets, such as [0, 0, 0, 0, 0].

**2. In Code 16, Arrays.toString() is called on myNumbers[i]. Change the call to Arrays.toString(myNumbers), then compile and run the program. What is displayed? Explain.**

Answer: It displays the memory reference hashcodes of the inner row arrays, such as [[I@1b6d3586, [I@4554617c, [I@74a14482]. Because myNumbers is a 2-dimensional array (an array of int[] objects), Arrays.toString() only prints the top-level elements—which are the object references to each row—rather than the integer values stored inside them.

3. Also run System.out.println(Arrays.deepToString(myNumbers));. Compare the result with

Code 16. Why is deepToString() needed for a 2-dimensional array?

Answer:

result with Code 16. Why is deepToString() needed for a 2-dimensional array?

It outputs [[0, 0, 0, 0, 0], [0, 0, 0], [0]] on a single line. Arrays.deepToString() is required for multidimensional arrays because it recursively traverses nested arrays to print their actual primitive values instead of their memory reference addresses.

**4. What is the default value of an array element of type int?**

Answer: The default value of an int array element is 0.

**5. Add the following code to display the length of each row. Compile and run it, then observe**

the result.

![exp3-q5](images/exp3-q5.png)

Answer:

```java
import java.util.Arrays;
public class Numbers13 {
    public static void main(String[] args) {
        int[][] myNumbers = new int[3][];
        myNumbers[0] = new int[5];
        myNumbers[1] = new int[3];
        myNumbers[2] = new int[1];
        for (int i = 0; i < myNumbers.length; i++) {
            System.out.println(Arrays.toString(myNumbers[i]));
        }
        System.out.println(Arrays.deepToString(myNumbers));
        for (int i = 0; i < myNumbers.length; i++) {
            System.out.println("Length of row " + (i + 1) + ": " + myNumbers[i].length);
        }
        myNumbers[0] = new int[7];
        System.out.println("myNumbers.length: " + myNumbers.length);
        System.out.println("myNumbers[0].length: " + myNumbers[0].length);
    }
}
```

**6. The array myNumbers has a different length for each row. Can the length of an array be**

changed after it has been instantiated? Explain.

Answer: No. Once an array object is instantiated with the new keyword, its length is permanently fixed.

7. After instantiation, run myNumbers[0] = new int[7];, then print myNumbers.length and

myNumbers[0].length. Which value changes? Why?

Answer:

myNumbers[0].length changes from 5 to 7, while myNumbers.length remains 3. The statement myNumbers[0] = new int[7]; does not resize the original 5-element array; instead, it creates a brand-new 1D array of length 7 and reassigns the reference at row index 0 to point to that new array.

---

## Experiment 4: SIAKAD Case Study

Source code:

![exp4-code](images/exp4-code.png)

Output:

![exp4-output](images/exp4-output.png)

### Questions

**1. What if the number of students and the number of courses change? Modify the SIAKAD program so that both numbers can be decided while the program runs.**

![exp4-hint](images/exp4-hint.png)

Answer:

```java
import java.util.Scanner;
public class SIAKAD13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of students: ");
        int numStudents = sc.nextInt();
        System.out.print("Enter number of courses: ");
        int numCourses = sc.nextInt();
        int[][] scores = new int[numStudents][numCourses];
        for (int i = 0; i < scores.length; i++) {
            System.out.println("\nEnter scores for student no. " + (i + 1));
            double totalPerStudent = 0;
            for (int j = 0; j < scores[i].length; j++) {
                System.out.print("Score for course " + (j + 1) + ": ");
                scores[i][j] = sc.nextInt();
                totalPerStudent += scores[i][j];
            }
            System.out.println("Average score: " + (totalPerStudent / scores[i].length));
        }
        System.out.println("\n====================================");
        System.out.println("Average score of each course:");
        for (int j = 0; j < scores[0].length; j++) {
            double totalPerCourse = 0;
            for (int i = 0; i < scores.length; i++) {
                totalPerCourse += scores[i][j];
            }
            System.out.println("Course " + (j + 1) + ": " + (totalPerCourse / scores.length));
        }
    }
}
```

---

## Assignment

### Assignment 1

Implement the flowchart of the survey exercise from the Programming Fundamentals (theory)

slides in a Java program. The survey data consists of 10 respondents and 6 questions with

answers from 1 to 5. The program must:

• store the survey results in a 2-dimensional array;

• display the average score for each respondent;

• display the average score for each question;

• display the overall average score.

Source code:

```java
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
```

Output:

![assignment1-input1](images/assignment1-input1.png)

![assignment1-input2](images/assignment1-input2.png)

![assignment1-output](images/assignment1-output.png)

![assignment1-notes](images/assignment1-notes.png)

---

## Reflection

**1. Name two real-world situations that can be modeled with a 2-dimensional array, and**

explain what the rows and columns represent.

Answer:

Parking Lot Layout: Rows represent the parking lanes (e.g., Lane A, Lane B, Lane C), and columns represent the individual parking slots within each lane.

Weekly Store Sales Tracker: Rows represent the days of the week (Monday through Sunday), and columns represent different product categories sold each day.

**2. What is the main difference between a square 2-dimensional array and a jagged array?**

Give one example use case for each.

Main Difference: A square (or rectangular) 2-dimensional array has the exact same number of columns in every row, forming a uniform grid. In contrast, a jagged array is an array of arrays where each row can have a different number of columns.

Square 2D Array Use Case: A chessboard (8 x 8 grid) or a standard cinema hall where every row has the exact same number of seats.

Jagged Array Use Case: Storing test scores for multiple classes in a school where each class has a different number of students.

**3. In which part of this jobsheet did you make index mistakes most often? How can you**

prevent them?

Where Mistakes Happen Most Often:

- Converting 1-based user input to 0-based indices (Experiment 2): Forgetting to subtract 1 (audience[row - 1][col - 1]) or writing the wrong comparison operator (>= instead of >) when validating user-entered row and column numbers.

- Swapping row and column indices during column-wise traversal (Experiment 4): When calculating course averages, the outer loop uses j (columns) and the inner loop uses i (rows), which makes it easy to accidentally write scores[j][i] instead of scores[i][j] and trigger an ArrayIndexOutOfBoundsException

How to Prevent Them:

- Always use .length (array.length for rows and array[i].length for columns) in loop conditions instead of hardcoded numbers.

- Use descriptive loop variable names like row and col instead of i and j so the order array[row][col] stays clear.

- Consistently convert user input from 1-based numbering to 0-based indexing immediately upon input before validating or accessing the array.

---

## Source Code Files

- `code/Cinema13.java`
- `code/CinemaWithScanner13.java`
- `code/Numbers13.java`
- `code/SIAKAD13.java`
- `code/Survey13.java`
