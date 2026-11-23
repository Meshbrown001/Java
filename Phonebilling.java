
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

final class Tariff {
    public static final double DAY_RATE = 4.00;          
    public static final double NIGHT_RATE = 3.00;        
    public static final double OTHER_NETWORK_RATE = 5.00; 
    public static final double VAT_RATE = 0.16;          
    public static final int VAT_THRESHOLD_SECONDS = 120; 

    public static final LocalTime DAY_START = LocalTime.of(6, 0);
    public static final LocalTime DAY_END = LocalTime.of(18, 0);

    private Tariff() { } 

    public static boolean isDayTime(LocalTime time) {
        return !time.isBefore(DAY_START) && time.isBefore(DAY_END);
    }
}


abstract class Call {
    private final String numberCalled;
    private final LocalTime startTime;
    private final int durationSeconds;

    protected Call(String numberCalled, LocalTime startTime, int durationSeconds) {
        if (durationSeconds < 0) {
            throw new IllegalArgumentException("Duration cannot be negative");
        }
        this.numberCalled = numberCalled;
        this.startTime = startTime;
        this.durationSeconds = durationSeconds;
    }

    
    public abstract double getRatePerMinute();

    
    public abstract String getCallType();

   
    public double getBaseCharge() {
        return (getRatePerMinute() / 60.0) * durationSeconds;
    }

   
    public boolean attractsVat() {
        return durationSeconds > Tariff.VAT_THRESHOLD_SECONDS;
    }

    public double getVat() {
        return attractsVat() ? getBaseCharge() * Tariff.VAT_RATE : 0.0;
    }

    public double getTotalCharge() {
        return getBaseCharge() + getVat();
    }

    public String getNumberCalled() { return numberCalled; }
    public LocalTime getStartTime() { return startTime; }
    public int getDurationSeconds() { return durationSeconds; }
}


class OnNetCall extends Call {
    public OnNetCall(String numberCalled, LocalTime startTime, int durationSeconds) {
        super(numberCalled, startTime, durationSeconds);
    }

    @Override
    public double getRatePerMinute() {
        return Tariff.isDayTime(getStartTime()) ? Tariff.DAY_RATE : Tariff.NIGHT_RATE;
    }

    @Override
    public String getCallType() {
        return Tariff.isDayTime(getStartTime()) ? "Same net (day)" : "Same net (night)";
    }
}


class OffNetCall extends Call {
    public OffNetCall(String numberCalled, LocalTime startTime, int durationSeconds) {
        super(numberCalled, startTime, durationSeconds);
    }

    @Override
    public double getRatePerMinute() {
        return Tariff.OTHER_NETWORK_RATE;
    }

    @Override
    public String getCallType() {
        return "Other network";
    }
}


class Customer {
    private final String name;
    private final String phoneNumber;
    private final List<Call> calls = new ArrayList<>();

    public Customer(String name, String phoneNumber) {
        this.name = name;
        this.phoneNumber = phoneNumber;
    }

    public void addCall(Call call) {
        calls.add(call);
    }

    public List<Call> getCalls() { return calls; }
    public String getName() { return name; }
    public String getPhoneNumber() { return phoneNumber; }
}


class Bill {
    private static final DateTimeFormatter TIME_FMT = DateTimeFormatter.ofPattern("HH:mm");
    private final Customer customer;

    public Bill(Customer customer) {
        this.customer = customer;
    }

    public double getTotalBaseCharges() {
        double sum = 0;
        for (Call c : customer.getCalls()) sum += c.getBaseCharge();
        return sum;
    }

    public double getTotalVat() {
        double sum = 0;
        for (Call c : customer.getCalls()) sum += c.getVat();
        return sum;
    }

    public double getAmountDue() {
        return getTotalBaseCharges() + getTotalVat();
    }

    public void print() {
        String line = "-".repeat(92);
        System.out.println();
        System.out.println(line);
        System.out.println("                         POST-PAID BILL STATEMENT");
        System.out.println(line);
        System.out.println("Customer : " + customer.getName());
        System.out.println("Number   : " + customer.getPhoneNumber());
        System.out.println(line);
        System.out.printf("%-3s %-13s %-17s %-6s %8s %9s %10s %8s %10s%n",
                "#", "Number", "Type", "Start", "Secs", "Rate/min", "Charge", "VAT", "Total");
        System.out.println(line);

        int i = 1;
        for (Call c : customer.getCalls()) {
            System.out.printf("%-3d %-13s %-17s %-6s %8d %9.2f %10.2f %8.2f %10.2f%n",
                    i++, c.getNumberCalled(), c.getCallType(),
                    c.getStartTime().format(TIME_FMT), c.getDurationSeconds(),
                    c.getRatePerMinute(), c.getBaseCharge(), c.getVat(), c.getTotalCharge());
        }
        if (customer.getCalls().isEmpty()) {
            System.out.println("No calls made in this period.");
        }

        System.out.println(line);
        System.out.printf("%-60s Kshs %10.2f%n", "Total call charges", getTotalBaseCharges());
        System.out.printf("%-60s Kshs %10.2f%n", "VAT @ 16% (calls over 2 minutes)", getTotalVat());
        System.out.printf("%-60s Kshs %10.2f%n", "AMOUNT DUE", getAmountDue());
        System.out.println(line);
    }
}


public class Phonebilling {
    private static final Scanner in = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== MOBILE PHONE BILLING SYSTEM ===");
        String name = readLine("Enter customer name: ");
        String phone = readLine("Enter customer phone number: ");
        Customer customer = new Customer(name, phone);

        int numberOfCalls = readInt("How many calls to bill? ", 0);
        for (int i = 1; i <= numberOfCalls; i++) {
            System.out.println("\n-- Call " + i + " --");
            String numberCalled = readLine("Number called: ");
            LocalTime start = readTime("Start time (HH:mm, 24-hour clock): ");
            int seconds = readInt("Duration in seconds: ", 0);
            boolean otherNetwork = readYesNo("Is it to another network? (y/n): ");

            Call call = otherNetwork
                    ? new OffNetCall(numberCalled, start, seconds)
                    : new OnNetCall(numberCalled, start, seconds);
            customer.addCall(call);
        }

        new Bill(customer).print();
    }

   

    private static String readLine(String prompt) {
        System.out.print(prompt);
        return in.nextLine().trim();
    }

    private static int readInt(String prompt, int min) {
        while (true) {
            try {
                int value = Integer.parseInt(readLine(prompt));
                if (value >= min) return value;
                System.out.println("Please enter a number of at least " + min + ".");
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

    private static LocalTime readTime(String prompt) {
        while (true) {
            try {
                return LocalTime.parse(readLine(prompt), DateTimeFormatter.ofPattern("H:mm"));
            } catch (DateTimeParseException e) {
                System.out.println("Invalid time. Use HH:mm, e.g. 07:30 or 19:45.");
            }
        }
    }

    private static boolean readYesNo(String prompt) {
        while (true) {
            String answer = readLine(prompt).toLowerCase();
            if (answer.startsWith("y")) return true;
            if (answer.startsWith("n")) return false;
            System.out.println("Please answer y or n.");
        }
    }
}