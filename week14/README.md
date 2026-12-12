# Basic Programming Practicum Report
## Functions 1

**Department of Information Technology — Politeknik Negeri Malang — 2026/2027**

| | |
|---|---|
| **Name** | Fauz Dino |
| **NIM** | 264107020241 |
| **Study Program** | D-IV Informatics Engineering |
| **Class** | 1I |

## Objectives

1. Students are able to understand how to use static functions in Java with parameters and return values.

2. Students are able to write programs using static functions and execute those functions.

3. Students are able to use varargs parameters and compare programs written with and without functions.

---

## Experiment 1: Creating a Function Without Parameters

![exp1-code](images/exp1-code.png)

Output:

![exp1-output](images/exp1-output.png)

### Questions

**1. Does a function without parameters always have to be of type void? Explain, then**

give one example of a parameterless function that returns a value in the context of

the cafe program (for example, menuCount() which returns the value 6).

Answer:

No. Parameters define the input values passed into a function, whereas the return type determines whether the function produces an output value. A parameterless function can still return a value (int, String, double, boolean, etc.) using the return statement.Parameters define the input values passed into a function, whereas the return type determines whether the function produces an output value. A parameterless function can still return a value (int, String, double, boolean, etc.) using the return statement.

**2. Call the Menu() function three times inside the main function, then run the program.**

Compare it with displaying the menu list three times by writing the statements directly

in main without a function: how many lines of code must be written in each approach?

What are the benefits of using functions?

Answer:

Using the Menu() function: 13 lines in total (10 lines for the Menu() function definition + 3 lines calling Menu(); inside main).

Without a function (written directly in main): 30 lines in total ( repeated System.out.println(...) statements).

Benefits of using functions:

- Code Reusability: Write the logic once and call it multiple times without duplicating code.

- Maintainability: Any updates (such as changing menu names or prices) only need to be modified in one place inside Menu().

- Readability: Keeps the main function clean, concise, and easy to follow.

**3. Remove the static keyword from the Menu() function, then compile the program.**

What error message appears? Explain why this error occurs.

Answer:

Error message: non-static method Menu() cannot be referenced from a static context

Explanation: The main method is declared static (belonging to the class itself rather than an object instance). Removing static from Menu() turns it into an instance method. A static method cannot directly call a non-static method without first creating an object instance of the class (for example, new Cafe13().Menu()).

**4. Move the declaration of the Menu() function below the main function, then run the**

program. Does the result change? Describe the execution flow of the program, from

the moment it starts until the menu list appears on the screen, then explain why the

order in which functions are written inside a class does not affect their execution

order.

Answer:

Does the result change? No, the output remains identical.

Execution flow:

- The JVM starts execution at main(String[] args).

- Inside main, the program encounters Menu(); and jumps to the Menu() method block.

- All System.out.println(...) statements inside Menu() execute sequentially from top to bottom, printing the menu list on the screen.

- Once Menu() finishes, control returns to main right after the Menu(); call, and the program ends.

Why declaration order does not affect execution order: The Java compiler parses and registers all method declarations inside a class before running the program. Execution order is strictly determined by the sequence of method calls inside main, regardless of where the methods are placed in the source file.

---

## Experiment 2: Creating a Function With Parameters

Source code:

![exp2-code](images/exp2-code.png)

Output:

![exp2-output](images/exp2-output.png)

### Questions

**1. What is the purpose of parameters in a function? Explain by referring to the parameters customerName and isMember of the Menu() function: how do the values passed from main affect the output? Compare the results of Menu("Andi",true) and Menu("Budi", false) in step 4.**

Answer:

Purpose of parameters: Parameters act as input variables that allow a function to receive dynamic data from its caller so its behavior and output can adapt accordingly.

Effect of customerName and isMember: customerName determines the name printed in the welcome message, while isMember controls the if (isMember) condition that decides whether to display the 10% member discount message.

Comparison:

- Menu("Andi", true) displays "Welcome, Andi!" followed by "You are a member, enjoy 10% off every purchase!", then the menu list.

- Menu("Budi", false) displays "Welcome, Budi!" without the 10% discount message, going straight to the menu list.

**2. Explain the difference between a parameter and an argument by pointing directly at the declaration Menu(String customerName, boolean isMember) and the call Menu("Andi", true).**

Answer:

Parameter (Formal Parameter): The variables defined in the function declaration to receive input values, namely String customerName and boolean isMember in Menu(String customerName, boolean isMember).

Argument (Actual Parameter): The actual values passed into the function when it is called, namely "Andi" and true in Menu("Andi", true).

**3. Try the following two calls one at a time: Menu() and Menu(true, "Andi"). Write down the error message that appears for each call. Based on these two errors, what rules must arguments follow when calling a function?**

Answer:

Error for Menu(): method Menu in class Cafe13 cannot be applied to given types; required: String,boolean; found: no arguments; reason: actual and formal argument lists differ in length

Error for Menu(true, "Andi"): incompatible types: boolean cannot be converted to String (and String cannot be converted to boolean).

Rules for arguments: The number of arguments, the data type of each argument, and their exact positional order must match the parameters defined in the function declaration.

**4. Modify the program as follows:**

a. Add a parameter visitHour (int) to the Menu() function. If visitHour is between 14 and 16, display the message "Happy Hour! 20% discount on all drinks". b. Change the main function so that the customer name, member status (y/n), and visit hour are read from the keyboard using Scanner, then passed as arguments to Menu().

c. Test the program for a customer named "Budi" who is a member and arrives at 15:00.

Answer:

```java
import java.util.Scanner;
public class Cafe13 {
    public static void Menu(String customerName, boolean isMember, int visitHour) {
        System.out.println("Welcome, " + customerName + "!");
        if (isMember) {
            System.out.println("You are a member, enjoy 10% off every purchase!");
        }
        if (visitHour >= 14 && visitHour <= 16) {
            System.out.println("Happy Hour! 20% discount on all drinks");
        }
        System.out.println("===== CAFE RESTAURANT MENU =====");
        System.out.println("1. Black Coffee Rp 15,000");
        System.out.println("2. Cappuccino Rp 20,000");
        System.out.println("3. Latte Rp 22,000");
        System.out.println("4. Teh Tarik Rp 12,000");
        System.out.println("5. Toast Rp 10,000");
        System.out.println("6. Fried Noodles Rp 18,000");
        System.out.println("================================");
        System.out.println("Please choose the menu you would like.");
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter customer name: ");
        String customerName = sc.nextLine();
        System.out.print("Are you a member (y/n)? ");
        String memberInput = sc.nextLine();
        boolean isMember = memberInput.equalsIgnoreCase("y");
        System.out.print("Enter visit hour (0-23): ");
        int visitHour = sc.nextInt();
        System.out.println();
        Menu(customerName, isMember, visitHour);
        sc.close();
    }
}
```

Output:

![exp2-q4-output](images/exp2-q4-output.png)

**5. Look at the following code snippet. Write down the output it produces, then explain**

why changing the value of name inside the changeName() function does not affect the

variable name in the main function. Based on this result, is a parameter the same as a

variable in main? Explain.

![exp2-q5-code](images/exp2-q5-code.png)

Answer:

Java uses pass-by-value. When changeName(name) is called, a copy of the reference pointing to "Andi" is passed to the local parameter name inside changeName(). Reassigning name = "Guest" only updates the local parameter inside changeName() and does not affect the name variable inside main.

Is a parameter the same as a variable in main? No. A parameter is a separate local variable whose scope is strictly limited to the function in which it is declared.

---

## Experiment 3: Creating a Function with a Return Value

Source code:

![exp3-code](images/exp3-code.png)

Output:

![exp3-output](images/exp3-output.png)

### Questions

**1. State the return type and the parameters of the function calculateTotalPriceAttendanceNo, and explain what each parameter means in the context of the cafe program. Compare it with the Menu() function, which is of type void. When does a function need a return value, and when does it not?**

Answer:

Return type: int (returns the calculated total price of the order).

Parameters:

- int menuChoice: The selected menu item number (1–6), used to access the item price via itemPrices[menuChoice - 1].

- int itemCount: The quantity/number of portions ordered.

Comparison with Menu() (void): Menu() is void because it only displays text on the screen without producing a result needed for further computation. In contrast, calculateTotalPrice13 computes a numeric total that must be returned to main so it can be displayed and processed further.

When a function needs a return value: Use a return value when the caller needs the computed result to store in a variable, perform further calculations, or make decisions. Use void when the function only performs an action (such as printing output).

**2. Do the following two experiments, then compare the results:**

a. Call calculateTotalPriceAttendanceNo without storing its return value in the

variable totalPayment.

b. Delete the line return totalPrice; and then compile.

Which one causes an error and which one does not? What can you conclude about

the rules for using return?

Answer:

Experiment (a) (calling the function without storing its return value): Does not cause an error; the program runs normally even if the returned value is ignored.

Experiment (b) (deleting return totalPrice;): Causes a compile-time error (missing return statement).

Conclusion on return rules: Every non-void function must execute a return statement that returns a value matching its declared return type, whereas the caller is free to either store or ignore the returned value.

**3. Run the program and enter menu number 7, then 0. What error appears and what**

causes it? Next, modify the program so that:

a. the user can order more than one type of menu item (for example, menu items 1

and 3 at once) and the program displays the grand total of the order;

b. menu numbers outside the range 1 to 6 are rejected with the message "Menu not

available".

Answer:

```java
import java.util.Scanner;
public class LaundrySummary13 {
    static void inputLaundryData(int[][] data, String[] services, String[] days, Scanner sc) {
        for (int i = 0; i < services.length; i++) {
            System.out.println("\nEnter laundry weight (kg) for " + services[i] + ":");
            for (int j = 0; j < days.length; j++) {
                System.out.print("  " + days[j] + ": ");
                data[i][j] = sc.nextInt();
            }
        }
    }
    static void displayTable(int[][] data, String[] services, int[] prices, String[] days) {
        System.out.println("\n==================== LAUNDRY WEIGHT SUMMARY (KG) ====================");
        System.out.printf("%-15s %-12s", "Service", "Price/kg");
        for (String day : days) {
            System.out.printf("%-8s", day);
        }
        System.out.println();
        System.out.println("---------------------------------------------------------------------");
        for (int i = 0; i < services.length; i++) {
            System.out.printf("%-15s Rp%,-10d", services[i], prices[i]);
            for (int j = 0; j < days.length; j++) {
                System.out.printf("%-8d", data[i][j]);
            }
            System.out.println();
        }
    }
    static int totalPerService(int[][] data, int serviceIndex) {
        int total = 0;
        for (int j = 0; j < data[serviceIndex].length; j++) {
            total += data[serviceIndex][j];
        }
        return total;
    }
    static void displayHighestService(int[][] data, String[] services) {
        int maxIndex = 0;
        int maxTotal = totalPerService(data, 0);
        for (int i = 1; i < services.length; i++) {
            int currentTotal = totalPerService(data, i);
            if (currentTotal > maxTotal) {
                maxTotal = currentTotal;
                maxIndex = i;
            }
        }
        System.out.println("\nService with Highest Total Weight: " + services[maxIndex] + " (" + maxTotal + " kg)");
    }
    static int busiestDay(int[][] data) {
        int busiestIndex = 0;
        int maxDayWeight = 0;
        for (int j = 0; j < data[0].length; j++) {
            int dayTotal = 0;
            for (int i = 0; i < data.length; i++) {
                dayTotal += data[i][j];
            }
            if (j == 0 || dayTotal > maxDayWeight) {
                maxDayWeight = dayTotal;
                busiestIndex = j;
            }
        }
        return busiestIndex;
    }
    static void displayIncome(int[][] data, String[] services, int[] prices) {
        int grandTotalIncome = 0;
        System.out.println("\n===== INCOME SUMMARY =====");
        for (int i = 0; i < services.length; i++) {
            int serviceWeight = totalPerService(data, i);
            int serviceIncome = serviceWeight * prices[i];
            grandTotalIncome += serviceIncome;
            System.out.printf("%-15s: %d kg x Rp%,d = Rp%,d%n",
            services[i], serviceWeight, prices[i], serviceIncome);
        }
        System.out.printf("Total Income over 6 Days: Rp%,d%n", grandTotalIncome);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] services = {"Wash & Dry", "Wash & Iron", "Iron Only", "Express"};
        int[] prices = {6000, 8000, 5000, 12000};
        String[] days = {"Mon", "Tue", "Wed", "Thu", "Fri", "Sat"};
        int[][] data = new int[services.length][days.length];
        inputLaundryData(data, services, days, sc);
        displayTable(data, services, prices, days);
        displayHighestService(data, services);
        int busiestIdx = busiestDay(data);
        System.out.println("Busiest Day: " + days[busiestIdx] + " (index " + busiestIdx + ")");
        displayIncome(data, services, prices);
        sc.close();
    }
}
```

**4. Create a new function calculateDiscount(int total, String promoCode,**

boolean isMember) that returns the discount amount.

a. If promoCode is "DISCOUNT50", the discount is 50%. If it is "DISCOUNT30", the discount is 30%. Otherwise, display "Invalid promo code" and apply no promo code discount.

b. Member customers get an additional 10% discount.

c. The main function displays the total price, the discount amount, and the total to be paid. (Hint: pay attention to the order of multiplication and division operations on the int type so that the discount result is not truncated.)

Answer:

```java
import java.util.Scanner;
public class Cafe13 {
    public static void Menu(String customerName, boolean isMember) {
        System.out.println("Welcome, " + customerName + "!");
        if (isMember) {
            System.out.println("You are a member, enjoy 10% off every purchase!");
        }
        System.out.println("===== CAFE RESTAURANT MENU =====");
        System.out.println("1. Black Coffee Rp 15,000");
        System.out.println("2. Cappuccino Rp 20,000");
        System.out.println("3. Latte Rp 22,000");
        System.out.println("4. Teh Tarik Rp 12,000");
        System.out.println("5. Toast Rp 10,000");
        System.out.println("6. Fried Noodles Rp 18,000");
        System.out.println("================================");
        System.out.println("Please choose the menu you would like.");
    }
    public static int calculateTotalPrice13(int menuChoice, int itemCount) {
        int[] itemPrices = {15000, 20000, 22000, 12000, 10000, 18000};
        int totalPrice = itemPrices[menuChoice - 1] * itemCount;
        return totalPrice;
    }
    public static int calculateDiscount(int total, String promoCode, boolean isMember) {
        int discount = 0;
        if (promoCode.equals("DISCOUNT50")) {
            discount += total * 50 / 100;
        } else if (promoCode.equals("DISCOUNT30")) {
            discount += total * 30 / 100;
        } else {
            System.out.println("Invalid promo code");
        }
        if (isMember) {
            discount += total * 10 / 100;
        }
        return discount;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean isMember = true;
        Menu("Andi", isMember);
        int grandTotal = 0;
        String orderMore;
        do {
            System.out.print("\nEnter the menu number you want to order (1-6): ");
            int menuChoice = sc.nextInt();
            if (menuChoice < 1 || menuChoice > 6) {
                System.out.println("Menu not available");
            } else {
                System.out.print("Enter the number of items you want to order: ");
                int itemCount = sc.nextInt();
                grandTotal += calculateTotalPrice13(menuChoice, itemCount);
            }
            System.out.print("Do you want to order another menu (y/n)? ");
            orderMore = sc.next();
        } while (orderMore.equalsIgnoreCase("y"));
        System.out.print("Enter promo code (or type NONE): ");
        String promoCode = sc.next();
        int discountAmount = calculateDiscount(grandTotal, promoCode, isMember);
        int finalPayment = grandTotal - discountAmount;
        System.out.println("\n===== PAYMENT SUMMARY =====");
        System.out.println("Total Price   : Rp" + grandTotal);
        System.out.println("Total Discount: Rp" + discountAmount);
        System.out.println("Total to Pay  : Rp" + finalPayment);
        sc.close();
    }
}
```

---

## Experiment 4: Varargs Functions

Source code:

![exp4-code](images/exp4-code.png)

Output:

![exp4-output](images/exp4-output.png)

### Questions

**1. Explain what the notation of the parameter String... visitorNames in**

Experiment 4 means. How many arguments can be passed to this function? Prove it

by calling listVisitors() without any arguments: does the program produce a compiletime error, a run-time error, or does it still run? What is the output?

Answer:

Meaning: String... is a varargs (variable-length arguments) parameter, allowing the function to accept zero or more String arguments and automatically pack them into an array.

Number of arguments: From 0 arguments up to any number of arguments (limited only by available memory).

Result of calling listVisitors() with no arguments: Produces neither a compile-time error nor a runtime error; the program runs normally.

**2. Inside the function, visitorNames is treated as an array. Prove this in the following**

two ways:

- Modify the listVisitors function using a for-each loop.

- Run the calls in the following code snippet:

![exp4-q2-code](images/exp4-q2-code.png)

What can you conclude about the relationship between a varargs parameter and an

array?

Answer:

Internally, the Java compiler treats a varargs parameter (String... visitorNames) identically to an array (String[] visitorNames). Therefore, inside the function you can access .length and use a for-each loop, and when calling the function you can pass either comma-separated values or an existing array directly (listVisitors(guests)).

**3. Change the function to listVisitors(int tableNumber, String... visitorNames) so that it displays the table number along with the visitor list. Then try changing its declaration to the following two forms, and compile:**

a. (String... visitorNames, int tableNumber)

b. (String... visitorNames, int... tableNumber)

Based on the results, state two rules for writing varargs parameters in Java.

Answer:

Both (String... visitorNames, int tableNumber) and (String... visitorNames, int... tableNumber) produce a compile-time error (varargs parameter must be the last parameter).

Two rules for writing varargs parameters in Java:

- The varargs parameter must be placed last in the parameter list.

- A function can have only one varargs parameter.

**4. Create a function calculateTotalPurchase(int... prices) that returns the sum of all the prices passed to it. Test the function with 1, 3, and 5 arguments, then display the results in the main function.**

Answer:

```java
public class CafeVisitors13 {
    static void listVisitors(int tableNumber, String... visitorNames) {
        System.out.println("Table " + tableNumber + " - Visitor Name List:");
        for (String name : visitorNames) {
            System.out.println("- " + name);
        }
        System.out.println();
    }
    static int calculateTotalPurchase(int... prices) {
        int total = 0;
        for (int price : prices) {
            total += price;
        }
        return total;
    }
    public static void main(String[] args) {
        listVisitors(1, "Ali", "Budi", "Citra");
        listVisitors(2, "Andi");
        listVisitors(3, "Doni", "Eti", "Fahmi", "Galih");
        String[] guests = {"Ali", "Budi", "Citra"};
        listVisitors(4, guests);
        System.out.println("Total purchase (1 item) : Rp" + calculateTotalPurchase(15000));
        System.out.println("Total purchase (3 items): Rp" + calculateTotalPurchase(15000, 20000, 12000));
        System.out.println("Total purchase (5 items): Rp" + calculateTotalPurchase(15000, 20000, 22000, 10000, 18000));
    }
}
```

---

## Experiment 5: Writing Programs with Functions versus Without Functions

Source code:

![exp5-code](images/exp5-code.png)

Output:

![exp5-output](images/exp5-output.png)

### Questions

**1. Run the program CuboidCalculatorAttendanceNo in both the version without functions and the version with functions, using the input length = 4, width = 3, and height = 5. Is the output the same? Describe the execution order in the version with functions, from the moment the program starts until the area of the rectangle and the volume of the cuboid are displayed, including when the calculateArea function is called from inside calculateVolume.**

Answer: Is the output the same? Yes, identical

Execution order in the version with functions:

- Execution starts in main and reads length = 4, width = 3, and height = 5.

- main calls calculateArea(4, 3), which calculates 4 * 3 = 12 and returns 12 to main.

- main prints "The area of the rectangle is 12".

- main calls calculateVolume(5, 4, 3).

- Inside calculateVolume, it first calls calculateArea(4, 3), which computes and returns 12.

- calculateVolume multiplies 12 * 5 = 60 and returns 60 to main.

- main prints "The volume of the cuboid is 60", closes Scanner, and ends.

**2. Look at the following program. Without running it, write down the output of the program, then run it to check your answer. Explain the order of function calls that occurs on lines 18 to 21.**

![exp5-q2-code](images/exp5-q2-code.png)

Answer:

Line 18 (int a = multiplyByTwo(3);): Calls multiplyByTwo(3)  returns 6 (a = 6).

Line 19 (int b = add(a, multiplyByTwo(1));): Evaluates the inner call multiplyByTwo(1) first  returns 2, then calls add(6, 2)  returns 8 (b = 8).

Line 20 (display(b);): Calls display(8) and prints 8 6 4 2 .

Line 21 (display(add(b, -a) + 1);): Evaluates add(8, -6) first  returns 2, adds 1 to get 3, then calls display(3) and prints 3 1 .

**3. The calculateVolume function is declared with the parameter order (int height, int a, int b) and called with calculateVolume(height, length, width). If the call is changed to calculateVolume(length, width, height), is the result different? Why? Give one other example of a function whose result becomes wrong if the order of its arguments is swapped. Can the compiler detect such a mistake? Compare it with the call Menu(true, "Andi") in Experiment 2.**

Answer:

Is the result different? The final numeric value is the same () because multiplication is commutative, but it is logically incorrect because length is passed into height, width into a, and height into b.

Another example where swapping argument order causes a wrong result: cylinderVolume(double radius, double height) () or divide(double numerator, double denominator). Swapping the arguments changes the mathematical formula and produces an incorrect result.

Compiler detection vs. Menu(true, "Andi") in Experiment 2: The compiler cannot detect the swapped arguments in calculateVolume because all three parameters share the exact same data type (int), resulting in a logical error. In contrast, Menu(true, "Andi") in Experiment 2 caused a compile-time error because the parameter types (String, boolean) did not match the swapped argument types (boolean, String).

**4. Add the function calculateCuboidSurfaceArea(int length, int width, int height) that makes use of the calculateArea function. Then use the program to calculate the surface area and volume of 3 cuboids of different sizes. Compare it with doing the same thing in the version without functions: which version has more concise code and is easier to fix if a formula is wrong? Explain why.**

Answer:

The version with functions is more concise and much easier to fix if a formula contains an error. The formulas are written once inside dedicated functions and reused for all 3 cuboids, whereas the version without functions repeats the formulas 3 times, requiring fixes in 3 separate locations if a bug occurs.

```java
import java.util.Scanner;
public class CuboidCalculator13 {
    static int calculateArea(int length, int width) {
        int area = length * width;
        return area;
    }
    static int calculateVolume(int height, int a, int b) {
        int volume = calculateArea(a, b) * height;
        return volume;
    }
    static int calculateCuboidSurfaceArea(int length, int width, int height) {
        int surfaceArea = 2 * (calculateArea(length, width) + calculateArea(length, height) + calculateArea(width, height));
        return surfaceArea;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        for (int i = 1; i <= 3; i++) {
            System.out.println("=== Cuboid " + i + " ===");
            System.out.print("Enter the length: ");
            int length = input.nextInt();
            System.out.print("Enter the width: ");
            int width = input.nextInt();
            System.out.print("Enter the height: ");
            int height = input.nextInt();
            int surfaceArea = calculateCuboidSurfaceArea(length, width, height);
            int volume = calculateVolume(height, length, width);
            System.out.println("The surface area of cuboid " + i + " is " + surfaceArea);
            System.out.println("The volume of cuboid " + i + " is " + volume);
            System.out.println();
        }
        input.close();
    }
}
```

---

## Assignment

### Assignment 1

**1. Create a solid geometry program according to your attendance number. In each variant, at least one function must call another function.**

a. Odd attendance numbers: create a class CylinderConeAttendanceNo with the

following functions:

- circleArea(double r) which returns the area of a circle

- cylinderVolume(double r, double h) which calls the circleArea function

- cylinderSurfaceArea(double r, double h)

- coneVolume(double r, double h) which calls the cylinderVolume function and then divides the result by 3

b. Even attendance numbers: create a class CubePyramidAttendanceNo with the

following functions:

- squareArea(int s) which returns the area of a square

- cubeVolume(int s)

- cubeSurfaceArea(int s) which calls the squareArea function

- squarePyramidVolume(int s, int h) which calls the squareArea

function and returns a value of type double (volume = base area × height ÷

3). Make sure the division result is not truncated.

c. The main function repeatedly displays a menu of calculation options, reads the

required input, calls the appropriate function, and stops when the user chooses

0.

Answer:

```java
import java.util.Scanner;
public class CylinderCone13 {
    static double circleArea(double r) {
        return Math.PI * r * r;
    }
    static double cylinderVolume(double r, double h) {
        return circleArea(r) * h;
    }
    static double cylinderSurfaceArea(double r, double h) {
        return (2 * circleArea(r)) + (2 * Math.PI * r * h);
    }
    static double coneVolume(double r, double h) {
        return cylinderVolume(r, h) / 3.0;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("\n===== CYLINDER & CONE CALCULATOR =====");
            System.out.println("1. Circle Area");
            System.out.println("2. Cylinder Volume");
            System.out.println("3. Cylinder Surface Area");
            System.out.println("4. Cone Volume");
            System.out.println("0. Exit");
            System.out.print("Choose an option (0-4): ");
            choice = sc.nextInt();
            if (choice == 1) {
                System.out.print("Enter radius (r): ");
                double r = sc.nextDouble();
                System.out.printf("Circle Area = %.2f%n", circleArea(r));
            } else if (choice == 2) {
                System.out.print("Enter radius (r): ");
                double r = sc.nextDouble();
                System.out.print("Enter height (h): ");
                double h = sc.nextDouble();
                System.out.printf("Cylinder Volume = %.2f%n", cylinderVolume(r, h));
            } else if (choice == 3) {
                System.out.print("Enter radius (r): ");
                double r = sc.nextDouble();
                System.out.print("Enter height (h): ");
                double h = sc.nextDouble();
                System.out.printf("Cylinder Surface Area = %.2f%n", cylinderSurfaceArea(r, h));
            } else if (choice == 4) {
                System.out.print("Enter radius (r): ");
                double r = sc.nextDouble();
                System.out.print("Enter height (h): ");
                double h = sc.nextDouble();
                System.out.printf("Cone Volume = %.2f%n", coneVolume(r, h));
            } else if (choice == 0) {
                System.out.println("Program terminated.");
            } else {
                System.out.println("Invalid choice. Please enter 0-4.");
            }
        } while (choice != 0);
        sc.close();
    }
}
```

2. A waste bank records the weight of waste deposits (kg) from N customers. Create a class WasteBankAttendanceNo that contains the following functions:

a. Function inputDeposits to:

- Receive the parameter n (the number of customers)

- Read the deposit weight of each customer from user input

- Return an array containing the deposit data (return type double[])

b. Function displayDeposits to:

- Receive a parameter in the form of a deposit array

- Display the deposit weight of each customer

c. Function totalDeposits to:

- Receive a parameter in the form of a deposit array

- Calculate and return the total deposit weight of all customers (return type

double)

d. Function calculateBalance to:

- Receive the parameters deposit weight (kg) and price per kg

- Return the balance in rupiah (return type double). Use a price of Rp3,000 per

kg and display the balance of each customer

e. Function topDepositor to:

- Receive a parameter in the form of a deposit array

- Return the index of the customer with the largest deposit (return type int)

f. Function main to:

- Read the value of N (the number of customers) from user input

- Call all of the functions above and display the results

Answer:

```java
import java.util.Scanner;
public class WasteBank13 {
    static double[] inputDeposits(int n) {
        Scanner sc = new Scanner(System.in);
        double[] deposits = new double[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter deposit weight (kg) for Customer " + (i + 1) + ": ");
            deposits[i] = sc.nextDouble();
        }
        return deposits;
    }
    static void displayDeposits(double[] deposits) {
        System.out.println("\n===== CUSTOMER WASTE DEPOSITS =====");
        for (int i = 0; i < deposits.length; i++) {
            System.out.printf("Customer %d: %.2f kg%n", (i + 1), deposits[i]);
        }
    }
    static double totalDeposits(double[] deposits) {
        double total = 0;
        for (double weight : deposits) {
            total += weight;
        }
        return total;
    }
    static double calculateBalance(double weight, double pricePerKg) {
        return weight * pricePerKg;
    }
    static int topDepositor(double[] deposits) {
        int maxIndex = 0;
        for (int i = 1; i < deposits.length; i++) {
            if (deposits[i] > deposits[maxIndex]) {
                maxIndex = i;
            }
        }
        return maxIndex;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double pricePerKg = 3000;
        System.out.print("Enter the number of customers (N): ");
        int n = sc.nextInt();
        double[] deposits = inputDeposits(n);
        displayDeposits(deposits);
        double totalWeight = totalDeposits(deposits);
        System.out.printf("%nTotal Waste Deposits: %.2f kg%n", totalWeight);
        System.out.println("\n===== CUSTOMER BALANCES (Rp3,000/kg) =====");
        for (int i = 0; i < deposits.length; i++) {
            double balance = calculateBalance(deposits[i], pricePerKg);
            System.out.printf("Customer %d: Rp%,.2f%n", (i + 1), balance);
        }
        int topIndex = topDepositor(deposits);
        System.out.printf("%nTop Depositor: Customer %d (index %d) with %.2f kg%n",
        (topIndex + 1), topIndex, deposits[topIndex]);
        sc.close();
    }
}
```

3. Mr. Rudi runs a laundry business. Below is a summary of the laundry weight (kg) for 4 types of services over 6 days:

![assignment3-table](images/assignment3-table.png)

a. Create a class LaundrySummaryAttendanceNo that is used to store and process

the data above using a 2-dimensional array, as well as 1-dimensional arrays for

the service names and the price per kg. Inside the class, create and use the

following functions:

- A function to input the laundry weight data of every service for every day.

- A function to display all of the data in table form.

- The function totalPerService(int[][] data, int serviceIndex)

that returns the total laundry weight of one service over 6 days.

- A function to display the service with the highest total laundry weight (display

the service name and its total).

- The function busiestDay(int[][] data) that returns the index of the

day with the largest total laundry weight.

- A function to calculate and display the income of each service as well as the

total income over 6 days.

Use the main function to call all of the functions above and display the results.

b. Modify the program in 3 (a) so that the number of services and the number of

days are read from user input. For each service, the service name and the price

per kg are also read from user input, while the days are simply displayed as Day

1, Day 2, and so on. Adjust the array sizes and the calculation process so that the

program keeps working correctly.

Answer:

```java
import java.util.Scanner;
public class laundrysummary2_13 {
    static void inputLaundryData(int[][] data, String[] services, int numDays, Scanner sc) {
        for (int i = 0; i < services.length; i++) {
            System.out.println("\nEnter laundry weight (kg) for " + services[i] + ":");
            for (int j = 0; j < numDays; j++) {
                System.out.print("  Day " + (j + 1) + ": ");
                data[i][j] = sc.nextInt();
            }
        }
    }
    static void displayTable(int[][] data, String[] services, int[] prices, int numDays) {
        System.out.println("\n==================== LAUNDRY WEIGHT SUMMARY (KG) ====================");
        System.out.printf("%-15s %-12s", "Service", "Price/kg");
        for (int j = 0; j < numDays; j++) {
            System.out.printf("%-8s", "Day " + (j + 1));
        }
        System.out.println();
        System.out.println("---------------------------------------------------------------------");
        for (int i = 0; i < services.length; i++) {
            System.out.printf("%-15s Rp%,-10d", services[i], prices[i]);
            for (int j = 0; j < numDays; j++) {
                System.out.printf("%-8d", data[i][j]);
            }
            System.out.println();
        }
    }
    static int totalPerService(int[][] data, int serviceIndex) {
        int total = 0;
        for (int j = 0; j < data[serviceIndex].length; j++) {
            total += data[serviceIndex][j];
        }
        return total;
    }
    static void displayHighestService(int[][] data, String[] services) {
        int maxIndex = 0;
        int maxTotal = totalPerService(data, 0);
        for (int i = 1; i < services.length; i++) {
            int currentTotal = totalPerService(data, i);
            if (currentTotal > maxTotal) {
                maxTotal = currentTotal;
                maxIndex = i;
            }
        }
        System.out.println("\nService with Highest Total Weight: " + services[maxIndex] + " (" + maxTotal + " kg)");
    }
    static int busiestDay(int[][] data) {
        int busiestIndex = 0;
        int maxDayWeight = 0;
        for (int j = 0; j < data[0].length; j++) {
            int dayTotal = 0;
            for (int i = 0; i < data.length; i++) {
                dayTotal += data[i][j];
            }
            if (j == 0 || dayTotal > maxDayWeight) {
                maxDayWeight = dayTotal;
                busiestIndex = j;
            }
        }
        return busiestIndex;
    }
    static void displayIncome(int[][] data, String[] services, int[] prices, int numDays) {
        int grandTotalIncome = 0;
        System.out.println("\n===== INCOME SUMMARY =====");
        for (int i = 0; i < services.length; i++) {
            int serviceWeight = totalPerService(data, i);
            int serviceIncome = serviceWeight * prices[i];
            grandTotalIncome += serviceIncome;
            System.out.printf("%-15s: %d kg x Rp%,d = Rp%,d%n",
            services[i], serviceWeight, prices[i], serviceIncome);
        }
        System.out.printf("Total Income over %d Days: Rp%,d%n", numDays, grandTotalIncome);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of services: ");
        int numServices = sc.nextInt();
        System.out.print("Enter the number of days: ");
        int numDays = sc.nextInt();
        sc.nextLine();
        String[] services = new String[numServices];
        int[] prices = new int[numServices];
        int[][] data = new int[numServices][numDays];
        for (int i = 0; i < numServices; i++) {
            System.out.print("\nEnter service " + (i + 1) + " name: ");
            services[i] = sc.nextLine();
            System.out.print("Enter price/kg for " + services[i] + ": ");
            prices[i] = sc.nextInt();
            sc.nextLine();
        }
        inputLaundryData(data, services, numDays, sc);
        displayTable(data, services, prices, numDays);
        displayHighestService(data, services);
        int busiestIdx = busiestDay(data);
        System.out.println("Busiest Day: Day " + (busiestIdx + 1) + " (index " + busiestIdx + ")");
        displayIncome(data, services, prices, numDays);
        sc.close();
    }
}
```

---

## Source Code Files

- `code/Cafe13.java`
- `code/CafeVisitors13.java`
- `code/CuboidCalculator13.java`
- `code/CylinderCone13.java`
- `code/WasteBank13.java`
- `code/LaundrySummary13.java`
- `code/laundrysummary2_13.java`
