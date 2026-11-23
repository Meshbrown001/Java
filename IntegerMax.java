import java.util.*;
class IntegerMax{
    public static void main(String[] args){

        Scanner input=new Scanner(System.in);
        System.out.println("Enter the value of num1: ");
        int num1=input.nextInt();
        System.out.println("Enter the value of num2: ");
        int num2=input.nextInt();
       System.out.print( "The largest number is: " + Math.max(num1, num2));
    }
}