
 import java.util.Scanner;
public class StudentInformationSystem {
   public static void main(String args[]){
    Scanner scanner =new Scanner(System.in);
    System.out.print("Enter student name: ");
    String StudName =scanner.nextLine();
System.out.print("Enter student age: ");
int Age= scanner.nextInt();
System.out.print("Enter roll number: ");
int rollNumber= scanner.nextInt();

scanner.nextLine();

System.out.print("Enter percentage: ");
double Percentage= scanner.nextDouble();

System.out.print("Enter CGPA: ");
float cgpa= scanner.nextFloat();

System.out.print("Enter Grade: ");
char grade= scanner.next().charAt(0);

System.out.print("Passed (true/false):");
boolean isPassed= scanner.nextBoolean();

System.out.println();
System.out.println("=======Student Information=====");
System.out.println();


System.out.println("Student Name: "+ StudName);
System.out.println("Age   : "+ Age);
System.out.println("Roll Number: "+ rollNumber);
System.out.println("Percentage: "+ Percentage);
System.out.println("CGPA: "+ cgpa);
System.out.println("Grade: "+ grade);
System.out.println("Passed: "+ isPassed);
System.out.println();

System.out.println("===================================");
scanner.close();
}
    
}
