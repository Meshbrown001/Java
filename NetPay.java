import java.util.Scanner;

/*
 * Computes an employee's monthly net pay.
 *
 * Rules (from the question):
 *  - Basic salary of KSh 10,000 for the minimum of 120 hours.
 *  - Every hour above 120 is paid at KSh 500 per hour.
 *  - Deductions: PAYE = 15% of gross, NSSF = 400, SHA = 500.
 *
 * Assumption: an employee who works fewer than 120 hours has not met
 * the minimum, so they don't earn the basic salary.
 */
public class NetPay {

    public static void main(String[] args) {
        // Constants (fixed values given in the question)
        final double BASIC_SALARY = 10000;
        final int MIN_HOURS = 120;
        final double OVERTIME_RATE = 500;   // KSh per hour above 120
        final double PAYE_RATE = 0.15;      // 15% of gross
        final double NSSF = 400;
        final double SHA = 500;

        Scanner input = new Scanner(System.in);

        System.out.print("Enter employee name: ");
        String name = input.nextLine();

        System.out.print("Enter hours worked this month: ");
        int hours = input.nextInt();

        if (hours < MIN_HOURS) {
            System.out.println(name + " worked " + hours + " hours, which is below the minimum of "
                    + MIN_HOURS + " hours. No basic salary is earned.");
        } else {
            // 1. Gross pay = basic + pay for extra hours
            int extraHours = hours - MIN_HOURS;
            double overtimePay = extraHours * OVERTIME_RATE;
            double grossPay = BASIC_SALARY + overtimePay;

            // 2. Deductions
            double paye = grossPay * PAYE_RATE;
            double totalDeductions = paye + NSSF + SHA;

            // 3. Net pay
            double netPay = grossPay - totalDeductions;

            // 4. Output (a simple payslip)
            System.out.println("\n------ PAYSLIP ------");
            System.out.println("Employee        : " + name);
            System.out.println("Hours worked    : " + hours);
            System.out.printf("Basic salary    : KSh %,.2f%n", BASIC_SALARY);
            System.out.printf("Extra hours pay : KSh %,.2f (%d hrs x %.0f)%n", overtimePay, extraHours, OVERTIME_RATE);
            System.out.printf("Gross pay       : KSh %,.2f%n", grossPay);
            System.out.println("Deductions:");
            System.out.printf("  PAYE (15%%)    : KSh %,.2f%n", paye);
            System.out.printf("  NSSF          : KSh %,.2f%n", NSSF);
            System.out.printf("  SHA           : KSh %,.2f%n", SHA);
            System.out.printf("Total deductions: KSh %,.2f%n", totalDeductions);
            System.out.printf("NET PAY         : KSh %,.2f%n", netPay);
        }

        input.close();
    }
}