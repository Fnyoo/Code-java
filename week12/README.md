# Basic Programming Practicum Report
## Arrays 1

**Department of Information Technology — Politeknik Negeri Malang — 2026/2027**

| | |
|---|---|
| **Name** | Fauz Dino |
| **NIM** | 264107020241 |
| **Study Program** | D-IV Informatics Engineering |
| **Class** | 1I |

## Objectives

- Students are able to understand the concept of one-dimensional arrays and how to declare, initialize,and access their elements in the Java programming language.

- Students are able to write programs that use one-dimensional arrays to store and process data,including the use of for and foreach loops.

- Students are able to apply arithmetic operations to array elements, such as calculating the total,average, highest value, and lowest value.

- Students are able to apply simple searching and sorting algorithms to one-dimensional arrays.

- Students are able to apply one-dimensional arrays to solve case studies that are relevant to campus life and everyday situations.

---

## Experiment 1: Declaring, Initializing, Filling, and Displaying Array Elements

Source Code:

![exp1-code](images/exp1-code.png)

Output:

![exp1-output](images/exp1-output.png)

### Questions

**1. If the elements of the numbers array are changed to 5.0, 12867, 7.5, 2000000, what happens? Why does this happen?**

Answer: The program will show a compilation error because the array uses int, which cannot store decimal numbers like 5.0 and 7.5.

To fix it, we can change int[] to double[] because double can store both decimal and whole numbers.

**2. Modify the program above by initializing the array elements at the same time the array is declared (without new int[4] and without filling the elements one by one).**

Answer: We can directly write the values when declaring the array, without using new int[4] or assigning values one by one.

`int[] numbers = {5, 10, 15, 20};`

This makes the code shorter and easier to write. Java will automatically determine the array size.

**3. Change the display statement in step 4 to the following: System.out.println("numbers[" + i + "] = " + numbers[i] + ", doubled = " + (numbers[i] * 2)); What is the output of the program? Explain the meaning of the statement.**

answer:

`numbers[0] = 5, doubled = 10`

`numbers[1] = 10, doubled = 20`

`numbers[2] = 15, doubled = 30`

`numbers[3] = 20, doubled = 40`

The statement displays the array index, the original value, and the value after being multiplied by 2. The numbers[i] * 2 part is used to double the value without changing the original array.

**4. If the condition in the for loop above is changed to i <= 4, what is the output of the program? Why?**

Answer: The program checks each student's score using a loop. If the score is greater than 70, it displays the student's number and score. If the score is 70 or below, the program skips it.

**5. What is the difference between displaying an array using a for loop, a foreach loop, and Arrays.toString() in step 5? When should each one be used?**

Answer: A for loop is used when you need index positions or want to modify elements, a foreach loop is used for simply reading elements without indexes, and Arrays.toString() is used to quickly print the entire array on one line.

---

## Experiment 2: SIAKAD Case Study — Entering Student Scores and Pass/Fail Status

Source code:

![exp2-code](images/exp2-code.png)

Output:

![exp2-output](images/exp2-output.png)

### Questions

**1. What does the condition i < finalScores.length in the loop above mean?**

Answer: The condition i < finalScores.length keeps the loop running from index 0 up to 9 so it stays within the valid bounds of the 10-element array.

**2. Modify the program so that it displays only the scores of students who passed (score > 70),without displaying those who failed. Explain the flow of the program!**

Answer: The loop checks every score with if (finalScores[i] > 70) and prints only students who passed while skipping anyone who scored 70

**3. Change the loops in steps 4 and 5 from for loops to foreach loops. Can all parts of the program be converted to foreach? Explain which parts can and cannot be converted, along with the reasons.**

Answer: Step 5 can use a foreach loop because it only reads scores (though it loses the student index), whereas Step 4 cannot because foreach cannot save user input into the array.

**4. Modify the program so that it also calculates and displays the number of students who passed and the number of students who failed at the end of the program.**

Answer: Use two counter variables (passed and failed) inside the loop to tally each result and display both totals at the end

---

## Experiment 3: Arithmetic Operations on Arrays — Total, Average, Highest and Lowest Scores

Source code:

![exp3-code](images/exp3-code.png)

Output:

![exp3-output](images/exp3-output.png)

### Questions

**1. Modify the code above so that it displays the number of students who passed, that is, students whose score is greater than 70 (> 70).**

Answer:

```java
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
```

**2. Modify the program above so that it accepts the number of array elements from user input (not always 10), while still calculating the total, average, highest value, and lowest value correctly.**

Answer:

```java
import java.util.Scanner;
public class averagescorearray13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of students: ");
        int n = sc.nextInt();
        int[] studentscores = new int[n];
        int total = 0;
        double average;
        for (int i = 0; i < studentscores.length; i++) {
            System.out.print("Enter the score for student #" + (i + 1) + ":");
            studentscores[i] = sc.nextInt();
            total += studentscores[i];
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
```

**3. Why is (double) total / studentScores.length used in the average calculation instead of simply total / studentScores.length? Explain!**

Casting total to (double) prevents integer division so Java keeps the decimal remainder instead of truncating the average to a whole number.

---

## Experiment 4: Simple Searching and Sorting

![exp4-code](images/exp4-code.png)

Output:

![exp4-output](images/exp4-output.png)

### Questions

**1. Explain the meaning of the break; statement in the Part A code above!**

Answer: The break; statement immediately stops the loop once the key is found so the program does not waste time checking the remaining elements.

**2. Modify the Part A code so that the program accepts, as user input, the number of elements in the scores array, the array contents, and a value (key) to search for, and then prints the index position of that value (key) in the array.**

Answer: import java.util.Scanner;

```java
public class scoresearch13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of elements: ");
        int n = sc.nextInt();
        int[] scores = new int[n];
        for (int i = 0; i < scores.length; i++) {
            System.out.print("Enter score #" + (i + 1) + ": ");
            scores[i] = sc.nextInt();
        }
        System.out.print("Enter the score to search for (key): ");
        int key = sc.nextInt();
        boolean found = false;
        for (int i = 0; i < scores.length; i++) {
            if (scores[i] == key) {
                System.out.println("Score " + key + " was found at index " + i);
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Score " + key + " was not found.");
        }
        sc.close();
    }
}
```

**3. Modify the Part A program so that it displays the message "The value you are looking for was not found" in a more informative format when the value being searched for (key) does not exist in the array.**

Answer:

```java
import java.util.Scanner;
public class scoresearch13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of elements: ");
        int n = sc.nextInt();
        int[] scores = new int[n];
        for (int i = 0; i < scores.length; i++) {
            System.out.print("Enter score #" + (i + 1) + ": ");
            scores[i] = sc.nextInt();
        }
        System.out.print("Enter the score to search for (key): ");
        int key = sc.nextInt();
        boolean found = false;
        for (int i = 0; i < scores.length; i++) {
            if (scores[i] == key) {
                System.out.println("Score " + key + " was found at index " + i);
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("The value you are looking for (" + key + ") was not found in the array.");
        }
        sc.close();
    }
}
```

**4. Explain step by step how the bubble sort algorithm in Part B works, using the test data provided!**

Answer:

Bubble sort repeatedly compares adjacent elements in {78, 65, 90, 55, 88, 72} and swaps them whenever the left value is greater, bubbling 90 to the end on pass 1 ([65, 78, 55, 88, 72, 90]), 88 on pass 2 ([65, 55, 78, 72, 88, 90]), and 78 on pass 3 ([55, 65, 72, 78, 88, 90]) until no swaps remain.

**5. Modify the Part B program so that it sorts the array from the largest to the smallest value**

(descending), instead of from the smallest to the largest.

Answer:

```java
import java.util.Arrays;
public class scoresort13 {
    public static void main(String[] args) {
        int[] scores = {78, 65, 90, 55, 88, 72};
        for (int i = 0; i < scores.length - 1; i++) {
            for (int j = 0; j < scores.length - 1 - i; j++) {
                if (scores[j] < scores[j + 1]) {
                    int temp = scores[j];
                    scores[j] = scores[j + 1];
                    scores[j + 1] = temp;
                }
            }
        }
        System.out.println(Arrays.toString(scores));
    }
}
```

---

## Assignment

### Assignment 1: Nested Number Pattern

Write a program that can store and manage student scores (integers). The program must provide features

to:

• Enter the number of student scores to be input.

• Enter each student score one by one.

• Calculate the average of all of the scores entered.

• Display the highest and lowest scores.

• Display all of the scores entered, along with their pass/fail status (PASS / FAIL)

Source code:

![assignment1-code](images/assignment1-code.png)

Output:

![assignment1-output](images/assignment1-output.png)

### Assignment 2: Multiplication Table

Write a program that can manage food and beverage orders at a campus café. The program provides a predefined menu list, allows users to select menu items through a search feature, records orders, and calculates the total cost.

Café menu list (initialize an array of String at declaration):

![assignment2-menu](images/assignment2-menu.png)

The program you write must meet the following requirements:

• Menu search feature: the user enters the name of the food or beverage they want to order, and the

program searches for that name in the menu array using the linear search algorithm. If it is found,

display its price; if it is not found, inform the user that the menu item is not available.

• Ordering feature: the user enters the number of items to order, then for each item selects a menu

name (which must be validated to ensure it exists in the menu list). Store the names of the ordered

items in a one-dimensional array that is separate from the main menu array.

• Calculate and display the total cost of all of the orders entered by the user.

• Display the list of orders that have been made, along with the total cost, in a neat and easy-to-read

format.

Source Code:

![assignment2-code](images/assignment2-code.png)

Output:

![assignment2-output](images/assignment2-output.png)

---

## Source Code Files

- `code/numberarray13.java`
- `code/scorearray13.java`
- `code/averagescorearray13.java`
- `code/scoresearch13.java`
- `code/scoresort13.java`
- `code/assignment1.java`
- `code/Assigemtn2_13.java`
