import java.util.*;
class ParkBill{
    public static void main(String[] args){
    int billperhour=0;
    
   
Scanner input= new Scanner(System.in);
 System.out.print("Enter the number of hours parked: ");
    int hours=input.nextInt();
System.out.print("Choose a day: 1. Weekday or 2. Weekend: ");
int day=input.nextInt();
    
    if(day==1){
        System.out.print("Choose time: 1. 8am-5pm or 2. Other"); 
        int timeofday=input.nextInt();
        if(timeofday==1){
        billperhour=20;
        }
        else if(timeofday==2){
        billperhour=10;
    }
    else{
        System.out.print("Enter a valid timeline");
    }
    }
    else if(day==2){
        billperhour=15;
    }
    else{
        System.out.print("Enter a valid day");
    }
    
     int TotalBill=billperhour*hours;
     System.out.print("Total Bill=" + TotalBill);
    }
}
