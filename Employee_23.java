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
