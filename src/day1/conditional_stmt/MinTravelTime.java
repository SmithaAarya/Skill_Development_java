package day1.conditional_stmt;
import java.util.Scanner;
public class MinTravelTime {
     //lenngth of stairs = sqrt(2)*n
       // H=aqrt(n^2+n^2)=sqrt(2n^2)=n*(sqrt(2))
       //velocity = v1 m/s
       //time_stairs=sqrt(2)*n/v1
       //time_elevator=2*n/v2
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the num of floors");
        int n=sc.nextInt();//num of floors
        System.out.println("v1:"+"Enter the velocity of stairs");
        int v1=sc.nextInt();//velocity 1
        System.out.println("v2:"+"Enter the velocity of elevator");
        int v2=sc.nextInt();//velocity 2
        
       double time_stairs=(Math.sqrt(2)*n)/v1;
       double time_elevator=(2.0*n)/v2;
       if(time_elevator<=time_stairs)
       {
        System.out.println("Elevator");

        }
    else{
        System.out.println("Stairs");
    }
}
}

