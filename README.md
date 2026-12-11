# JOBSHEET 15: 1D ARRAYS, 2D ARRAYS, AND FUNCTIONS

**Student Identity:**
* **Name:** _(Muhammad Putra Rahmadan)_
* **Student ID (NIM):** _(264107020001)_
* **Class / Attendance No.:** _(TI-1I)_ / 23
* **GitHub Repository:** _(https://github.com/M-PUTRA-RAHMADAN/Jobsheet15-ArraysFunctions)_

## Project Structure

```
Jobsheet15-ArraysFunctions/
├── README.md
├── Internet23.java        (Assignment 1 - 1D array, failed-test count, average, status)
├── Employee_23.java       (Assignment 2 - 2D array, hour validation, overtime, daily totals)
├── StudentGrade23.java    (Assignment 3 - input loop, weighted final grade, pass/fail count)
└── images/                (terminal screenshots used in this report)
```

---

## 1. Objectives

This jobsheet reviews 1D arrays, 2D arrays, and functions. Each assignment asks you to pick the structure
that fits the data and to move the logic out of `main` into functions. Assignment 1 stores five speed tests
for one customer in a 1D array. Assignment 2 stores working hours for several employees over five days in a
2D array. Assignment 3 handles a number of students that nobody knows in advance, so it keeps counters
instead of an array. All three programs call their functions from `main`.

---

## 2. Assignment 1: Internet Speed Evaluation for One Customer

`Internet23.java` reads five test results in Mbps into a `double[5]`. A value of 0 marks a failed test.
`main` counts the failures while it reads. `calculateAverage()` then averages the successful tests, and
`determineStatus()` turns that average into `ACCEPTABLE` (average of 20 or more) or `NOT ACCEPTABLE`.

### Code: `Internet23.java`

```java
import java.util.Scanner;

public class Internet23 {
    private static final int TEST_COUNT = 5;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] testResults = new double[TEST_COUNT];
        int failedCount = 0;

        for (int i = 0; i < testResults.length; i++) {
            System.out.print("Test #" + (i + 1) + " (Mbps): ");
            testResults[i] = readNonNegativeDouble(sc);
            if (testResults[i] == 0.0) {
                failedCount++;
            }
        }

        double average = calculateAverage(testResults, failedCount);
        String status = determineStatus(average);
        System.out.println("Failed tests: " + failedCount);
        System.out.printf(java.util.Locale.US, "Average successful speed: %.2f Mbps%n", average);
        System.out.println("Status: " + status);
    }

    private static double readNonNegativeDouble(Scanner sc) {
        while (true) {
            if (sc.hasNextDouble()) {
                double value = sc.nextDouble();
                if (Double.isFinite(value) && value >= 0) {
                    return value;
                }
            } else if (!sc.hasNext()) {
                throw new IllegalArgumentException("Input ended before all five results were entered.");
            } else {
                sc.next();
            }
            System.out.print("Please enter a valid non-negative speed: ");
        }
    }

    public static double calculateAverage(double[] testResults, int failedCount) {
        double total = 0.0;
        int successCount = testResults.length - failedCount;
        if (successCount <= 0) {
            return 0.0;
        }
        for (double value : testResults) {
            if (value != 0.0) {
                total += value;
            }
        }
        return total / successCount;
    }

    public static String determineStatus(double average) {
        return average >= 20.0 ? "ACCEPTABLE" : "NOT ACCEPTABLE";
    }
}
```

### Output Screenshot

Input used: the jobsheet example `25, 0, 30, 20, 0`. Two tests fail, the average of the other three is
(25 + 30 + 20) / 3 = 25.00, and the status is `ACCEPTABLE`.

![Assignment 1 output](images/assignment1-internet.png)

### Test Table

| No | Input (Mbps) | Failed Tests | Average | Status | Result |
| :---: | :--- | :---: | :---: | :--- | :---: |
| 1 | 25, 0, 30, 20, 0 | 2 | 25.00 | ACCEPTABLE | Pass |
| 2 | 0, 0, 0, 0, 0 | 5 | 0.00 | NOT ACCEPTABLE | Pass |
| 3 | 20, 20, 20, 20, 20 | 0 | 20.00 | ACCEPTABLE | Pass |
| 4 | 10, 0, 15, 0, 19 | 2 | 14.67 | NOT ACCEPTABLE | Pass |
| 5 | -5, abc (both rejected), then 10 five times | 0 | 10.00 | NOT ACCEPTABLE | Pass |



## 3. Assignment 2: Work Hours Summary for Several Employees

`Employee_23.java` asks for the number of employees first, then reads each name and five daily hour values.
The hours go into `int[employeeCount][5]`, where a row is one employee and a column is one day. The names go
into a parallel `String[]`, because an `int` array cannot hold text. Every hour value must fall between 0
and 12, and the program asks again for the same day until the value is valid.

### Code: `Employee_23.java`

```java
import java.util.Scanner;

public class Employee_23 {
    private static final int DAYS = 5;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int employeeCount = readPositiveInt(sc, "Number of employees: ");
        sc.nextLine(); // Consume the line break after nextInt().
        String[] names = new String[employeeCount];
        int[][] hours = new int[employeeCount][DAYS];
        int[] dailyTotals = new int[DAYS];

        for (int employee = 0; employee < employeeCount; employee++) {
            System.out.print("Employee " + (employee + 1) + " name: ");
            names[employee] = readName(sc);
            int employeeTotal = 0;
            for (int day = 0; day < DAYS; day++) {
                hours[employee][day] = readHours(sc, employee + 1, day + 1);
                employeeTotal += hours[employee][day];
                dailyTotals[day] += hours[employee][day];
            }
            sc.nextLine(); // Prepare nextLine() to read the next employee name.
            System.out.println(names[employee] + ": total " + employeeTotal
                    + ", max " + findMaxHours(hours[employee]) + ", "
                    + determineOvertimeStatus(employeeTotal));
        }

        System.out.println("Total working hours by day:");
        for (int day = 0; day < DAYS; day++) {
            System.out.println("Day " + (day + 1) + ": " + dailyTotals[day]);
        }
        int maxDayIndex = 0;
        for (int day = 1; day < DAYS; day++) {
            if (dailyTotals[day] > dailyTotals[maxDayIndex]) {
                maxDayIndex = day;
            }
        }
        System.out.println("Day with highest total working hours: Day "
                + (maxDayIndex + 1) + " (" + dailyTotals[maxDayIndex] + " hours)");
    }

    private static int readPositiveInt(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (sc.hasNextInt()) {
                int value = sc.nextInt();
                if (value > 0) {
                    return value;
                }
            } else if (!sc.hasNext()) {
                throw new IllegalArgumentException("Input ended before employee count was entered.");
            } else {
                sc.next();
            }
            System.out.println("Please enter a positive whole number.");
        }
    }

    private static String readName(Scanner sc) {
        while (true) {
            String name = sc.nextLine().trim();
            if (!name.isEmpty()) {
                return name;
            }
            System.out.print("Name cannot be empty. Enter the name: ");
        }
    }

    private static int readHours(Scanner sc, int employee, int day) {
        while (true) {
            System.out.print("Hours for employee " + employee + ", day " + day + " (0-12): ");
            if (sc.hasNextInt()) {
                int value = sc.nextInt();
                if (value >= 0 && value <= 12) {
                    return value;
                }
            } else if (!sc.hasNext()) {
                throw new IllegalArgumentException("Input ended before all working hours were entered.");
            } else {
                sc.next();
            }
            System.out.println("Invalid hours, please try again!");
        }
    }

    public static int findMaxHours(int[] employeeHours) {
        int maximum = employeeHours[0];
        for (int hours : employeeHours) {
            if (hours > maximum) {
                maximum = hours;
            }
        }
        return maximum;
    }

    public static String determineOvertimeStatus(int totalHours) {
        return totalHours > 40 ? "OVERTIME" : "NO OVERTIME";
    }
}
```

### Output Screenshot

Input used: the jobsheet example (Sari and Joko). The screenshot also shows the validation: `15` is rejected
for Sari's day 2, and the program asks for day 2 again before it moves on.

![Assignment 2 output](images/assignment2-employee.png)

### Test Table

| No | Input | Expected Result | Result |
| :---: | :--- | :--- | :---: |
| 1 | Sari 8,9,10,8,9 and Joko 7,8,8,6,8 | Sari total 44, max 10, OVERTIME. Joko total 37, max 8, NO OVERTIME. Day totals 15, 17, 18, 14, 17. Highest: Day 3 | Pass |
| 2 | Ani 8 x 5 and Budi 12 x 5 | Ani total 40, NO OVERTIME. Budi total 60, OVERTIME. Every day totals 20, so Day 1 is the highest | Pass |
| 3 | Citra: -1 and x rejected, then 0 x 5 | "Invalid hours, please try again!" twice. Total 0, NO OVERTIME | Pass |
| 4 | Dewi 5,6,5,6,5 and Eko 5,6,5,6,5 | Both total 27, NO OVERTIME. Day totals 10, 12, 10, 12, 10. Highest: Day 2 | Pass |



## 4. Assignment 3: Student Grade Summary Using Functions

`StudentGrade23.java` reads one student after another and asks `Add another student? (y/n):` after each.
The class size is unknown, so the program keeps three counters (`studentCount`, `passedCount`,
`failedCount`) and stores no array of students. Each student has a name, Quiz, Midterm, Final Exam, and five
Assignment scores, all between 0 and 100.

The formula is `FG = 0.35 x Quiz + 0.15 x Midterm + 0.30 x Final Exam + 0.20 x average Assignment`. The
status is `PASS` when FG is above 50 and `FAIL` otherwise.

### Code: `StudentGrade23.java`

```java
import java.util.Scanner;

public class StudentGrade23 {
    private static final int ASSIGNMENT_COUNT = 5;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int studentCount = 0;
        int passedCount = 0;
        int failedCount = 0;
        String addAnother;

        do {
            studentCount++;
            System.out.print("Student " + studentCount + " name: ");
            String name = readName(sc);
            double quiz = readScore(sc, "Quiz score (0-100): ");
            double midterm = readScore(sc, "Midterm score (0-100): ");
            double finalExam = readScore(sc, "Final Exam score (0-100): ");

            double assignmentTotal = 0.0;
            for (int i = 0; i < ASSIGNMENT_COUNT; i++) {
                assignmentTotal += readScore(sc, "Assignment " + (i + 1) + " score (0-100): ");
            }
            double assignmentAverage = assignmentTotal / ASSIGNMENT_COUNT;
            double finalGrade = calculateFinalGrade(quiz, midterm, finalExam, assignmentAverage);
            String status = determineStatus(finalGrade);
            if (status.equals("PASS")) {
                passedCount++;
            } else {
                failedCount++;
            }
            System.out.printf(java.util.Locale.US, "%s: Final Grade = %.2f, %s%n", name, finalGrade, status);

            System.out.print("Add another student? (y/n): ");
            addAnother = readYesNo(sc);
        } while (addAnother.equals("y"));

        System.out.println("Number of students: " + studentCount);
        System.out.println("Number who passed: " + passedCount);
        System.out.println("Number who failed: " + failedCount);
    }

    private static String readName(Scanner sc) {
        while (true) {
            String name = sc.nextLine().trim();
            if (!name.isEmpty()) {
                return name;
            }
            System.out.print("Name cannot be empty. Enter the name: ");
        }
    }

    private static double readScore(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (sc.hasNextDouble()) {
                double value = sc.nextDouble();
                if (Double.isFinite(value) && value >= 0 && value <= 100) {
                    return value;
                }
            } else if (!sc.hasNext()) {
                throw new IllegalArgumentException("Input ended before all scores were entered.");
            } else {
                sc.next();
            }
            System.out.println("Invalid score, please enter a value from 0 to 100.");
        }
    }

    private static String readYesNo(Scanner sc) {
        while (true) {
            String answer = sc.next().trim().toLowerCase();
            sc.nextLine(); // Discard the rest of the line so the next name keeps its own line.
            if (answer.equals("y") || answer.equals("n")) {
                return answer;
            }
            System.out.print("Please enter y or n: ");
        }
    }

    public static double calculateFinalGrade(double quiz, double midterm,
                                             double finalExam, double assignmentAverage) {
        return 0.35 * quiz + 0.15 * midterm + 0.30 * finalExam + 0.20 * assignmentAverage;
    }

    public static String determineStatus(double finalGrade) {
        return finalGrade > 50.0 ? "PASS" : "FAIL";
    }
}
```

### Output Screenshot

Input used: Rina and Dimas. The screenshot shows `105` rejected for Rina's Final Exam, then the final
counts after the second student: 2 students, 1 passed, 1 failed.

![Assignment 3 output](images/assignment3-studentgrade.png)

### Test Table

| No | Input | Final Grade | Status | Result |
| :---: | :--- | :---: | :---: | :---: |
| 1 | Rina: 80, 70, 60, assignments 90,80,70,60,50 (105 rejected once) | 70.50 | PASS | Pass |
| 2 | Dimas: 40, 30, 20, assignments 10,20,30,40,50 | 30.50 | FAIL | Pass |
| 3 | Fajar: every score 50 | 50.00 | FAIL | Pass |
| 4 | Gita: every score 100 | 100.00 | PASS | Pass |
| 5 | Hana: every score 0, then `maybe` rejected at the y/n prompt | 0.00 | FAIL | Pass |

Summary line for rows 1 and 2 together: 2 students, 1 passed, 1 failed.

