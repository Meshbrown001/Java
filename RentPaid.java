
import java.util.Scanner;

public class RentPaid {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        double rent = 0;

        System.out.println("Choose number 1 or 2 for the1 house type");
        System.out.println("1. Single room");
        System.out.println("2. Bedsitter");

        int houseType = input.nextInt();

        System.out.println("Choose the floor (0: Ground or 1: First floor)");

        int floor = input.nextInt();

        if (houseType == 1) {

            if (floor == 0) {
                rent = 3000;
            }
            else if (floor == 1) {
                rent = 4000;
            }
            else {
                System.out.println("Invalid floor");
            }

        }
        else if (houseType == 2) {

            if (floor == 0) {
                rent = 5000;
            }
            else if (floor == 1) {
                rent = 6000;
            }
            else {
                System.out.println("Invalid floor");
            }

        }
        else {
            System.out.println("Invalid house type");
        }

        if (rent > 0) {
            System.out.println("Rent to be paid: Ksh " + rent);
        }

        input.close();
    }
}
