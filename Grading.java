import java.util.Scanner;
class Grading{


    public static void main(String[] args){

        Scanner input=new Scanner(System.in);
        System.out.print("Enter your marks: ");
        int marks= input.nextInt();
        if(marks>=70){
            System.out.print("Grade: A");
        }
        else if(marks>=60){
            System.out.print("Grade: B");
        }
        else if(marks>=50){
            System.out.print("Grade: C");

        }
        else{
            System.out.print("Grade: Fail");
        }
    }
}