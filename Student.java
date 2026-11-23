import java.util.Scanner;
public class Student {
    public static void main(String [] args){
        Scanner scanner = new Scanner (System.in);
        System.out.print("Enter Student Name ");
        String StudName= scanner.nextLine();
        System.out.print("Enter admission number: ");
        int StudID= scanner.nextInt();
        System.out.println("The name is " + StudName + " Admission No " + StudID);
    }
}
