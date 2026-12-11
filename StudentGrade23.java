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
