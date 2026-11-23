import java.util.Scanner;

//java.util.*;


class StandardDev{
    public static void main(String[] args){
        Scanner in= new Scanner(System.in);
        System.out.print("Enter n: ");
        int n= in.nextInt();
        double [] x= new double [n];
        double sum=0;
        for(int i=0;i<n;i++){
            System.out.print("Enter value " + (i+1) + ": ");
            x[i] = in.nextDouble();
            sum+= x[i];
        }

        double mean = sum/n;
        double sumSq=0;
        for(double v:x) sumSq+=(v-mean)*(v-mean);
        double s= Math.sqrt(sumSq/(n-1));
        System.out.print("Standard Deviation: " + s);
    }
}