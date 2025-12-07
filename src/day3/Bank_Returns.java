package day3;

import java.util.Scanner;
import java.time.LocalDate;
interface maintainanceCharge {
    double computeMaintainanceCharge(int years);
}
class Account{
    String name;
    long Number;
    double balance;
    LocalDate startdate;
    Account(String name,long Number,double balance,LocalDate startdate){
        this.name=name;
        this.Number=Number;
        this.balance=balance;
        this.startdate=startdate;
    }
}

class currAccount extends Account implements maintainanceCharge{
    currAccount(String name,long Number,double balance,LocalDate startdate){
        super(name, Number, balance, startdate);
    }
    @Override
    public double computeMaintainanceCharge(int years){
        int m = 100;
        return (m*years+200);
    }
}

class SavingsAccount extends Account implements maintainanceCharge{
    SavingsAccount(String name,long Number,double balance,LocalDate startdate){
        super(name, Number, balance, startdate);
    }
    @Override
    public double computeMaintainanceCharge(int years){
        int m = 100;
        return (2*m*years)+50;
    }
}

public class Bank_Returns {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("1.Current Account\n2.Savings Account");
        int choice = sc.nextInt();
        sc.nextLine();

        System.out.println("Name");
        String name=sc.nextLine();
        System.out.println("Account Number");
        long Number = sc.nextLong();

        System.out.println("Account Balance");
        double balance = sc.nextDouble();
        sc.nextLine();
        System.out.println("Enter the start date(yyy)");
        LocalDate startdate = LocalDate.parse(sc.nextLine());
        
        System.out.println("Enter teh no. of years");
        int years = sc.nextInt();

        if(choice==1){
            currAccount ca = new currAccount(name, Number, balance, startdate);
            double charge = ca.computeMaintainanceCharge(years);
            System.out.println("MaintainanceCharge: "+charge);
        }
        else if(choice==2){
            SavingsAccount sa = new SavingsAccount(name, Number, balance, startdate);
            double charge = sa.computeMaintainanceCharge(years);
            System.out.println("MaintainanceCharge: "+charge);
        }else{
            System.out.println("Invalid choice");
        }
    }
}