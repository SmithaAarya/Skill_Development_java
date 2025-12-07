package day3;
import java.util.Scanner;

class Account {
    protected int accountId;
    protected String holderName;
    protected double balance;

    Account(int accountId, String holderName, double balance) {
        if (accountId >= 100 && accountId <= 999) {
            this.accountId = accountId;
        } else {
            this.accountId = -1;
        }
        this.holderName = holderName;
        if (balance >= 0) {
            this.balance = balance;
        } else {
            this.balance = 0;
        }
    }

    public double credit(double amount) {
        this.balance += amount;
        return this.balance;
    }

    public void setAccountBalance(double balance) {
        System.out.println(balance);
    }

    @Override
    public String toString() {
        return accountId + " " + holderName + " " + balance;
    }
}
class VIPAccount extends Account {

    VIPAccount(int accountId, String holderName, double balance) {
        super(accountId, holderName, balance);
    }

    @Override
    public void setAccountBalance(double balance) {
        if (balance >= -10000) {
            System.out.println("The balance can be negative but no less than -10000");
        } else {
            System.out.println("Balance cannot be set below -10000");
        }
    }
}


public class Banking {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);

        // Read input values
        System.out.println("Enter Account ID:");
        int accountId = Integer.parseInt(scanner.nextLine());
        System.out.println("Enter Holder Name:");
        String holderName = scanner.nextLine();
        System.out.println("Enter Initial Balance:");
        double initialBalance = Double.parseDouble(scanner.nextLine());
        System.out.println("Enter Amount to be Credited:");
        double creditAmount = Double.parseDouble(scanner.nextLine());
        System.out.println("Enter Negative Balance for VIP Account:");
        double negativeBalance = Double.parseDouble(scanner.nextLine());

        // Create Account object
        Account account = new Account(accountId, holderName, initialBalance);
        System.out.println(account);

        // Credit amount and print new balance
        double newBalance = account.credit(creditAmount);
        System.out.println(newBalance);

        // Set account balance and print
        account.setAccountBalance(newBalance);

        // Create VIPAccount object
        VIPAccount vipAccount = new VIPAccount(accountId, holderName, initialBalance);
        vipAccount.setAccountBalance(negativeBalance);

        scanner.close();
    }
}








































































/*Develop a program for a banking system for account management. Each account has the 
following attributes: AccountID, HolderName and Balance. Declare one constructor with 
three parameters that initialises the three attributes to some default values. Attributes must be 
validated. 
Account Balance must be greater than or equal to zero. If not, it is set to zero. 
AccountID must be between 100 and 999. If not, set to -1 to indicate that it invalid. 
Use the method setAccountBalance (.....) to print account balance. Write one method: Credit 
to deposit money into the account. The method should return the new balance after the money 
deposit. Then create a class VIPAccount that inherits from class Account. The VIPAccount 
class overrides the method setAccountBalance (...) such that it prints the balance can be 
negative but no less than 10000. The constructor of the VIPAccount class must call the 
constructor of the Account class. 
Input Format 
The first line of the input consists of the account id. 
Next input is the account holder name. 
The third input is the initial balance. 
Fourth input is the amount to be credited. 
The last input is a negative balance (Argument to setAccountBalance in overridden method). 
Output Format 
The first line of the output prints the account details. 
The next line prints the new balance after the amount is credited. 
Next output is the result of setAccountBalance (First base class method then derived class 
method). 
Sample Input 
120 
Alice 
48200 

500 
-15000 

Sample Output 
120 Alice 48200 
48700 
48700 
The balance can be negative but no less than -10000 
 */
