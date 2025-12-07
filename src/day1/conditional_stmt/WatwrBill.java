package day1.conditional_stmt;
import java.util.Scanner;
public class WatwrBill {
    public static void main(String[] args) {
       Scanner sc=new Scanner(System.in);
         System.out.println("Enter the water consumption in cubic meters:");    
         double litre = sc.nextDouble();
        double bill=0;
        if(litre<=100)
        {
            bill = litre * 2;
        }
        else if(litre<=500 && litre>100)
        {
            bill = (100 * 2) + ((litre - 100) * 1.5);
        }
        else
        {
            bill = (100 * 2) + (400 * 1.5) + ((litre - 500) * 1.0);
        }
        System.out.println("Total water bill: " + bill);
        sc.close();

         
    }
}
