import java.util.Scanner;
class TenIntegers{

    public static void main(String[] args){
        Scanner input=new Scanner(System.in);
for(int i=0;i<10;i++){
        System.out.println("Enter 10 integers: ");
        int num1=input.nextInt();
        System.out.print(num1 + " ");
}

    }
}