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
