import java.util.*;
class ParkingBill{
    public static void main(String[] args){
        Scanner Input=new Scanner(System.in);
        System.out.println("Choose a day");
        System.out.print("1.Weekday or 2.Weekend:");
        int day= Input.nextInt();
       

        int billperhour=0;
        if(day==1){
             System.out.println("Choose a timeline");
        System.out.println("1. 8am-5pm or 2. Other time");
        int time= Input.nextInt();

        if(time==1){
            billperhour=20;
        }
        else if(time==2){
            billperhour=10;

        }
        else{
            System.out.print("Input a valid time");
        }
}
else if(day==2){
    billperhour=15;
        }
        else{
            System.out.print("Input a valid day");
        }
    
System.out.print("Enter the number of hours: ");
int hours=Input.nextInt();

int bill=billperhour*hours;

System.out.print("Parking bill: " + bill);
    }

}