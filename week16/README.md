# BASIC PROGRAMMING PRACTICUM REPORT

## SESSION 14 — Recursive Functions

| | |
|---|---|
| **Nama** | Fauz Dino |
| **NIM** | 264107020241 |
| **Prodi** | D-IV Informatics Engineering |
| **Kelas** | 1I |

## Objectives

- Students are able to understand the concept of recursive functions.
- Students are able to implement recursive functions in program code.

---

## Experiment 1: Factorial Function Using Recursion and Iteration

Source code: [`code/Experiment1_13.java`](code/Experiment1_13.java)

```java
public class Experiment1_13 {
    static int factorialRecursive(int n) {
        if (n == 0) {
            return (1);
        } else {
            return (n * factorialRecursive(n - 1));
        }
    }

    static int factorialIterative(int n) {
        int factor = 1;
        for (int i = n; i >= 1; i--) {
            factor = factor * i;
        }
        return factor;
    }

    public static void main(String[] args) {
        System.out.println(factorialRecursive(5));
        System.out.println(factorialIterative(5));
    }
}
```

**Output:**

![Output Experiment 1](images/experiment1_13.png)

### Questions

**1. What is a recursive function? Point out the Base Case and the Recursion Call in the `factorialRecursive()` function, and explain the purpose of each.**

**Answer:**

- **Recursive Function:** A function that calls itself directly or indirectly to solve a smaller sub-instance of the same problem until it reaches a stopping condition.
- **Base Case:** `if (n == 0) { return (1); }` — Stops the recursive calls when `n` reaches 0 and returns 1, preventing an infinite loop.
- **Recursion Call:** `return (n * factorialRecursive(n - 1));` — Breaks the problem down into a smaller subproblem (`n - 1`) and multiplies `n` by the result of that recursive call.

**2. Run the program with n = 0, 1, and 5. Compare the results of `factorialRecursive()` and `factorialIterative()`. Explain the difference in the execution flow of the two functions.**

**Answer:**

**Comparison of Results:** Both functions produce identical outputs for every input:

| n | Result |
|---|--------|
| 0 | 1 |
| 1 | 1 |
| 5 | 120 |

**Execution Flow Difference:**

- `factorialRecursive()` pushes a new stack frame onto the call stack for each call down to `n == 0` (expansion phase), then resolves and multiplies the return values backward from the base case up to the initial call (substitution phase).
- `factorialIterative()` executes within a single stack frame using a `for` loop that updates the `factor` variable directly in memory on each iteration without creating additional function calls.

**3. Without running the program, write out the trace of the expansion phase and the substitution phase for the call `factorialRecursive(4)`. Then run the program to check your result.**

**Answer:**

**Expansion Phase:**

- `factorialRecursive(4)` = 4 * `factorialRecursive(3)`
- `factorialRecursive(3)` = 3 * `factorialRecursive(2)`
- `factorialRecursive(2)` = 2 * `factorialRecursive(1)`
- `factorialRecursive(1)` = 1 * `factorialRecursive(0)`
- `factorialRecursive(0)` = 1 *(Base Case)*

**Substitution Phase:**

- `factorialRecursive(0)` returns 1
- `factorialRecursive(1)` returns 1 * 1 = 1
- `factorialRecursive(2)` returns 2 * 1 = 2
- `factorialRecursive(3)` returns 3 * 2 = 6
- `factorialRecursive(4)` returns 4 * 6 = **24**

**4. Change the Recursion Call from `factorialRecursive(n-1)` to `factorialRecursive(n+1)`, then run the program with n = 5. Explain why a `StackOverflowError` occurs, and fix the program code.**

**Answer:**

Starting at `n = 5`, incrementing with `n + 1` makes the parameter grow infinitely (5 → 6 → 7 → ...), moving further away from the base case `n == 0`. Because the base case is never reached, recursive frames continuously fill the JVM call stack until memory is exhausted, throwing a `StackOverflowError`.

**Fix:** change the recursion call back to `n - 1` so the parameter moves toward the base case.

```java
return (n * factorialRecursive(n - 1));
```

---

## Experiment 2: Power Function Using Recursion

Source code: [`code/Experiment2_13.java`](code/Experiment2_13.java)

```java
import java.util.Scanner;

public class Experiment2_13 {
    static int calculatePower(int x, int y) {
        if (y == 0) {
            return (1);
        } else {
            return (x * calculatePower(x, y - 1));
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number;
        int exponent;

        System.out.print("Number to calculate: ");
        number = sc.nextInt();
        System.out.print("Exponent: ");
        exponent = sc.nextInt();

        System.out.println(calculatePower(number, exponent));

        sc.close();
    }
}
```

**Output:**

![Output Experiment 2](images/experiment2_13.png)

### Questions

**1. In Experiment 2, explain when the recursive calls of the `calculatePower()` function stop. Point out the Base Case and the Recursion Call in this function.**

**Answer:**

- **When it stops:** The recursive calls stop when the exponent `y` reaches 0.
- **Base Case:** `if (y == 0) { return (1); }`
- **Recursion Call:** `return (x * calculatePower(x, y - 1));`

**2. Predict the results of the calls `calculatePower(5,0)` and `calculatePower(0,5)`, then run the program to check your answers. Explain the results.**

**Answer:**

- `calculatePower(5, 0)` → **1**: Since `y` is already 0, the base case triggers immediately and returns 1 (mathematically, 5⁰ = 1).
- `calculatePower(0, 5)` → **0**: The function expands into 0 * 0 * 0 * 0 * 0 * 1, which evaluates to 0 (mathematically, 0⁵ = 0).

**3. Add program code to print the power calculation series. Example: `calculatePower(2,5)` prints `2x2x2x2x2x1 = 32`.**

**Answer:**

Source code: [`code/Experiment2Extended_13.java`](code/Experiment2Extended_13.java) (also includes the iterative function from Question 4)

```java
static int calculatePower(int x, int y) {
    if (y == 0) {
        System.out.print("1");
        return (1);
    } else {
        System.out.print(x + "x");
        return (x * calculatePower(x, y - 1));
    }
}
```

**Output:**

![Output Experiment 2 Question 3](images/experiment2_q3_13.png)

**4. Create a function `calculatePowerIterative()` for comparison. Test both functions using the same input and compare the results.**

**Answer:**

```java
static int calculatePowerIterative(int x, int y) {
    int result = 1;
    for (int i = 1; i <= y; i++) {
        result *= x;
    }
    return result;
}
```

In `main()`, both functions are called with the same input:

```java
System.out.print("Recursive series: ");
int recursiveResult = calculatePower(number, exponent);
System.out.println(" = " + recursiveResult);

int iterativeResult = calculatePowerIterative(number, exponent);
System.out.println("Iterative result: " + iterativeResult);
```

**Comparison Result:** Both `calculatePower(2, 5)` and `calculatePowerIterative(2, 5)` produce the exact same result (**32**), while the recursive version also prints the step-by-step series `2x2x2x2x2x1 = 32`.

---

## Experiment 3: Investment Balance Calculation Using Recursion

Source code: [`code/Experiment3_13.java`](code/Experiment3_13.java)

```java
import java.util.Scanner;

public class Experiment3_13 {
    static double calculateProfit(double balance, int years) {
        if (years == 0) {
            return (balance);
        } else {
            return (1.11 * calculateProfit(balance, years - 1));
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double initialBalance;
        int years;

        System.out.print("Initial balance amount: ");
        initialBalance = sc.nextDouble();
        System.out.print("Investment duration (years): ");
        years = sc.nextInt();

        System.out.print("Balance after " + years + " years:");
        System.out.print(calculateProfit(initialBalance, years));

        sc.close();
    }
}
```

**Output:**

![Output Experiment 3](images/experiment3_13.png)

### Questions

**1. In Experiment 3, point out the Base Case and the Recursion Call in the `calculateProfit()` function, and explain the purpose of each.**

**Answer:**

- **Base Case:** `if (years == 0) { return (balance); }` — Stops recursion when no investment years remain and returns the initial principal balance.
- **Recursion Call:** `return (1.11 * calculateProfit(balance, years - 1));` — Decrements `years` by 1 and compounds the previous year's balance by multiplying it by 1.11 (representing 100% + 11% annual profit).

**2. Write out the trace of the expansion phase and the substitution phase for the call `calculateProfit(100000,3)`, then run the program to check the result.**

**Answer:**

**Expansion Phase:**

- `calculateProfit(100000, 3)` = 1.11 * `calculateProfit(100000, 2)`
- `calculateProfit(100000, 2)` = 1.11 * `calculateProfit(100000, 1)`
- `calculateProfit(100000, 1)` = 1.11 * `calculateProfit(100000, 0)`
- `calculateProfit(100000, 0)` = 100000 *(Base Case)*

**Substitution Phase:**

- `calculateProfit(100000, 0)` returns 100000.0
- `calculateProfit(100000, 1)` returns 1.11 * 100000.0 = 111000.0
- `calculateProfit(100000, 2)` returns 1.11 * 111000.0 = 123210.0
- `calculateProfit(100000, 3)` returns 1.11 * 123210.0 = **136763.1**

**3. Predict the results of the calls `calculateProfit(100000,0)` and `calculateProfit(100000,1)`, then verify them by running the program.**

**Answer:**

- `calculateProfit(100000, 0)` → **100000.0** (0 years elapsed, so no profit is added).
- `calculateProfit(100000, 1)` → **111000.0** (100,000 × 1.11).

**4. Modify the `calculateProfit()` function so that the profit percentage becomes an additional parameter. Test the program with an initial balance of Rp100,000, profit percentages of 5% and 10%, and an investment duration of 3 years. Compare the results.**

**Answer:**

Source code: [`code/Experiment3Extended_13.java`](code/Experiment3Extended_13.java)

```java
static double calculateProfit(double balance, int years, double profitPercent) {
    if (years == 0) {
        return (balance);
    } else {
        double multiplier = 1 + (profitPercent / 100.0);
        return (multiplier * calculateProfit(balance, years - 1, profitPercent));
    }
}
```

**Comparison for Rp100,000 over 3 years:**

| Profit | Calculation | Final Balance | Total Gain |
|--------|-------------|---------------|------------|
| 5% | 100,000 × 1.05³ | ≈ 115762.5 | Rp15,762.50 |
| 10% | 100,000 × 1.10³ | ≈ 133100.0 | Rp33,100.00 |

Doubling the interest rate from 5% to 10% yields more than double the profit (Rp33,100 vs. Rp15,762.50) due to annual compounding. (Because `double` is a floating-point type, the printed value may show a tiny rounding difference at the end, e.g. `133100.00000000003`.)

---

## Assignment

### Assignment 1

**Create a program that implements a recursive function and an iterative function to calculate and print the total of N numbers according to the following rules:**

- **Odd attendance number:** the sum of the first N odd numbers (1 + 3 + 5 + 7 + …).
- **Even attendance number:** the sum of the first N even numbers (2 + 4 + 6 + 8 + …).

Compare the calculation results of the two functions.

Source code: [`code/Assignment1_13.java`](code/Assignment1_13.java)

```java
import java.util.Scanner;

public class Assignment1_13 {
    static int sumRecursive(int n, boolean odd) {
        if (n == 0) {
            return 0;
        }
        int total = sumRecursive(n - 1, odd);
        int number;
        if (odd) {
            number = 2 * n - 1;
        } else {
            number = 2 * n;
        }
        if (n == 1) {
            System.out.print(number);
        } else {
            System.out.print(" + " + number);
        }
        return total + number;
    }

    static int sumIterative(int n, boolean odd) {
        int total = 0;
        for (int i = 1; i <= n; i++) {
            int number;
            if (odd) {
                number = 2 * i - 1;
            } else {
                number = 2 * i;
            }
            if (i == 1) {
                System.out.print(number);
            } else {
                System.out.print(" + " + number);
            }
            total += number;
        }
        return total;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter attendance number: ");
        int attendance = sc.nextInt();
        System.out.print("Enter N: ");
        int n = sc.nextInt();

        boolean odd = attendance % 2 != 0;
        if (odd) {
            System.out.println("\nOdd Attendance Number:");
        } else {
            System.out.println("\nEven Attendance Number:");
        }

        System.out.print("\nRecursive:\n");
        int recursiveResult = sumRecursive(n, odd);
        System.out.println(" = " + recursiveResult);

        System.out.print("\nIterative:\n");
        int iterativeResult = sumIterative(n, odd);
        System.out.println(" = " + iterativeResult);

        System.out.println("\nComparison:");
        if (recursiveResult == iterativeResult) {
            System.out.println("Both results are equal.");
        } else {
            System.out.println("Both results are different.");
        }

        sc.close();
    }
}
```

**Output:**

![Output Assignment 1](images/assignment1_13.png)

### Assignment 2

**A store gives a tiered discount of 10% at each stage, applied to the item price after the previous discount. Create a program that uses a recursive function to calculate the final price of the item, with the initial price and the number of discount stages as input. Display the item price at each discount stage along with the final price.**

Source code: [`code/Assignment2_13.java`](code/Assignment2_13.java)

```java
import java.util.Scanner;

public class Assignment2_13 {
    static double discount(double price, int stage) {
        if (stage == 0) {
            return price;
        }
        double result = discount(price, stage - 1) * 0.9;
        System.out.printf("Price after discount stage %d: Rp%.2f%n", stage, result);
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the initial price: ");
        double price = sc.nextDouble();
        System.out.print("Enter the number of discount stages: ");
        int stage = sc.nextInt();

        System.out.println();
        double finalPrice = discount(price, stage);
        System.out.printf("%nFinal price: Rp%.2f%n", finalPrice);

        sc.close();
    }
}
```

**Output:**

![Output Assignment 2](images/assignment2_13.png)
