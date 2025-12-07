package day2;
import java.util.Scanner;   
class BankAccount{
    private String accountHolderName;
    private double balance;

    public BankAccount(String name, double initialBalance) {
        this.accountHolderName = name;
        this.balance = initialBalance;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public void setAccountHolderName(String name) {
        this.accountHolderName = name;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
        }
    }
}
public class Bank {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter account holder's name:");
        String name = sc.nextLine();
        System.out.println("Enter initial balance:");
        double balance = sc.nextDouble();
        BankAccount account = new BankAccount(name, balance);
        System.out.println("Enter operation (deposit/withdraw):");
        String operation = sc.next();
        System.out.println("Enter amount:");
        double amount = sc.nextDouble();
        if (operation.equalsIgnoreCase("deposit")) {
            account.deposit(amount);
        } else if (operation.equalsIgnoreCase("withdraw")) {
            account.withdraw(amount);
        } else {
            System.out.println("Invalid operation.");
        }
        System.out.println("Account Holder: " + account.getAccountHolderName() + ", Updated Balance: " + account.getBalance());
        sc.close();
    }
}







/*Madhav is creating a bank account management system where each BankAccount should 
have an accountHolderName and balance as private data members. Create getter and setter 
methods for the account holder's name but prevent direct modification of the balance. 
Instead, provide methods for deposit and withdrawal operations to modify the balance. 
Input Format: 
The first input is the account holder's name (string). 
• The second input is the initial balance (double). 
The third input is an operation (deposit or withdraw). 
The fourth input is the amount to be deposited or withdrawn (double). 
Output Format: 
Display the account holder's name and the updated balance after the transaction. 
Sample Input 1: 
Madhav 
20000 
deposit 
5000 
Sample Output 1: 
Account Holder: Madhav, Updated Balance: 25000.0 
Sample Input 2: 
Suman */
