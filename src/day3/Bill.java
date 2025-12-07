package day3;
import java.util.Scanner;
abstract class currentBill {
    abstract double amount();
}
class Fan extends currentBill {
    public int watts;
    public int hours;
    Fan(int watts, int hours){
        this.watts = watts;
        this.hours = hours;
    }
    @Override
    public double amount(){
        return (watts * hours * 0.75) / 1000;
    }
}   
class Light extends currentBill {
    public int watts;
    public int hours;
    Light(int watts, int hours){
        this.watts = watts;
        this.hours = hours;
    }
    @Override
    public double amount(){
        return (watts * hours * 1.5) / 1000;
    }
}
class TV extends currentBill {
    public int watts;
    public int hours;
    TV(int watts, int hours){
        this.watts = watts;
        this.hours = hours;
    }
    @Override
    public double amount(){
        return (watts * hours * 3.0) / 1000;
    }
}

public class Bill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Fan watts and hours used:");
        String[] fanInput = sc.nextLine().split(" ");
        int fanWatts = Integer.parseInt(fanInput[0]);
        int fanHours = Integer.parseInt(fanInput[1]);
        
        System.out.println("Enter Light watts and hours used:");
        String[] lightInput = sc.nextLine().split(" ");
        int lightWatts = Integer.parseInt(lightInput[0]);
        int lightHours = Integer.parseInt(lightInput[1]);
        
        System.out.println("Enter TV watts and hours used:");
        String[] tvInput = sc.nextLine().split(" ");
        int tvWatts = Integer.parseInt(tvInput[0]);
        int tvHours = Integer.parseInt(tvInput[1]);
        
        Fan fan = new Fan(fanWatts, fanHours);
        Light light = new Light(lightWatts, lightHours);
        TV tv = new TV(tvWatts, tvHours);
        
        double totalBill = fan.amount() + light.amount() + tv.amount();
        System.out.printf("Total Bill Amount: %.2f\n", totalBill);
    }
}
















/*Write a Program to calculate the current bill 
Create a class currentBill with a virtual method double amount(). 
Create a Fan 
Create a class Fan that extends currentBill with watts and hours as its public attributes and 
overrides the virtual function. 
Create a class Light that extends currentBill with watts and hours as its public attributes and 
overrides the virtual function. 
Create a class TV that extends currentBill with watts and hours as its public attributes and 
overrides the virtual function. 
In the main method, prompt the user to enter the power rate of the appliance and the total 
hours used then create the necessary 
objects and call the methods. 
Input Format 
The first line consists of the power rating of the fan and the total hours used separated by 
space. 
The second line consists of the power rating of Light and the total hours used separated by 
space. 
The third line consists of the power rating of the TV and the total hours used separated by 
space. 
Output Format Sample 
The output prints the bill amount. Refer to the sample input and output for formatting 
specifications. 
Sample Input 
40 123 
55 200 
33 400 
Sample output: 
43.68 
s

Sample Input 
60 300 
54 360 
30 720 
Sample output: 
88.56  
 */