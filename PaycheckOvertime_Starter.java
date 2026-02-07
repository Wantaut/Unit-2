import java.util.Scanner;

public class PaycheckOvertime_Starter {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Named constants
        final double OVERTIME_THRESHOLD = 40.0;
        final double OVERTIME_MULTIPLIER = 1.5;

        // User inputs
        String name;
        double hoursWorked;
        double hourlyRate;
        int retirementPercent;
        char printStub;

        // Input prompts
        System.out.print("Enter employee name: ");
        name = input.nextLine();

        System.out.print("Enter hours worked: ");
        hoursWorked = input.nextDouble();

        System.out.print("Enter hourly rate: ");
        hourlyRate = input.nextDouble();

        System.out.print("Enter retirement contribution percentage: ");
        retirementPercent = input.nextInt();

        System.out.print("Print detailed pay stub? (Y/N): ");
        printStub = input.next().charAt(0);

        // Validation
        if (hoursWorked < 0 || hourlyRate < 0 || retirementPercent < 0 || retirementPercent > 100) {
            System.out.println("Invalid input values. Please check your entries.");
            return;
        }

        // Calculations
        double regularHours = Math.min(hoursWorked, OVERTIME_THRESHOLD);
        double overtimeHours = Math.max(hoursWorked - OVERTIME_THRESHOLD, 0);

        double grossPay = (regularHours * hourlyRate) +
                           (overtimeHours * hourlyRate * OVERTIME_MULTIPLIER);

        double retirementDeduction = grossPay * (retirementPercent / 100.0);
        double netPay = grossPay - retirementDeduction;

        // Output
        if (printStub == 'Y' || printStub == 'y') {
            System.out.println("\n----- PAY STUB -----");
            System.out.printf("Employee: %s%n", name);
            System.out.printf("Regular Hours: %.2f%n", regularHours);
            System.out.printf("Overtime Hours: %.2f%n", overtimeHours);
            System.out.printf("Gross Pay: $%.2f%n", grossPay);
            System.out.printf("Retirement Deduction: $%.2f%n", retirementDeduction);
            System.out.printf("Net Pay: $%.2f%n", netPay);
        }

        input.close();
    }
}
