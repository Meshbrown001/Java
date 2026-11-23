
import java.util.Scanner;

public class MonthlyNetPay {
    public static void main(String[] args) {

        final double min_hours = 120;
        final double basic_salary = 10000;
        final double rateperextrahour = 500;
        final double NSSF = 400;
        final double SHA = 500;

        Scanner input = new Scanner(System.in);

        System.out.print("Enter the number of hours worked: ");
        int hours_worked = input.nextInt();

        double extra_hours = 0;

        if (hours_worked > min_hours) {
            extra_hours = hours_worked - min_hours;
        }

        double extra_pay = extra_hours * rateperextrahour;

        double gross_salary = basic_salary + extra_pay;
        double PAYE = 0.15 * gross_salary;

        double netpay = gross_salary - NSSF - SHA - PAYE;

        System.out.println("Gross Salary: " + gross_salary);
        System.out.println("PAYE: " + PAYE);
        System.out.println("Net Pay: " + netpay);

        input.close();
    }
}
