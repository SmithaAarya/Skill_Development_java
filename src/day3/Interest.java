package day3;
import java.util.Scanner;

class Bank {
    // Overloaded method for String account type
    public double getInterestRate(String accountType, double amount) {
        double interest = 0;
        switch (accountType) {
            case "S":
                interest = amount * 0.04;
                break;
            case "FD":
                interest = amount * 0.06;
                break;
            case "RD":
                interest = amount * 0.05;
                break;
            default:
                System.out.println("Invalid account type");
        }
        return interest;
    }

    // Overloaded method for int account type code
    public double getInterestRate(int accountTypeCode, double amount) {
        double interest = 0;
        switch (accountTypeCode) {
            case 1: // Savings
                interest = amount * 0.04;
                break;
            case 2: // Fixed Deposit
                interest = amount * 0.06;
                break;
            case 3: // Recurring Deposit
                interest = amount * 0.05;
                break;
            default:
                System.out.println("Invalid account type code");
        }
        return interest;
    }

    // Overloaded method for two double parameters
    public double getInterestRate(double fixedAmount, double depositedAmount) {
        // Assuming fixedAmount is a placeholder for account type
        // Here we can define a logic based on fixedAmount value
        double interest = 0;
        if (fixedAmount == 1) { // Savings
            interest = depositedAmount * 0.04;
        } else if (fixedAmount == 2) { // Fixed Deposit
            interest = depositedAmount * 0.06;
        } else if (fixedAmount == 3) { // Recurring Deposit
            interest = depositedAmount * 0.05;
        } else {
            System.out.println("Invalid fixed amount for account type");
        }
        return interest;
    }
}


public class Interest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter account type (Savings, Fixed Deposit, Recurring Deposit):");
        Bank bank = new Bank();

        // Read input values
        System.out.println("Enter account type:");
        String accountType = scanner.nextLine();
        System.out.println("Enter amount deposited:");
        double amount = Double.parseDouble(scanner.nextLine());

        // Calculate interest using the overloaded method
        System.out.println("Calculating interest using String account type...");
        double interest = bank.getInterestRate(accountType, amount);

        // Display the calculated interest
        System.out.println("Interest: " + interest);

        scanner.close();
    }

}












/*THEORY CONCEPTS: 
1. Introduction to Polymorphism, Compile-time and runtime polymorphism 
2. Method overriding 
3. Method overloading 
4. Final classes, methods, and variables 
PROGRAM 1 
Ravi wants to build a simple banking system that can calculate interest for different types of 
bank accounts. The types of accounts are: 
Savings account with an interest rate of 4%. 
• Fixed Deposit account with an interest rate of 6%. 
• Recurring Deposit account with an interest rate of 5%. 
To calculate the interest, Ravi creates a class Bank with overloaded methods, where the 
method signature is based on the account type and the amount deposited. The method 
overloading is done by having methods with the same name but different parameter types or 
numbers. 
The method getInterestRate() will calculate the interest based on the account type and 
amount. The account type can be passed as a String, int, or double, depending on the 
overloaded method. 
Requirements: 
• Implement the overloaded methods of getInterestRate() based on account type. 
Method overloading should demonstrate using different parameter types: 
One method should accept String (for account type) and double (for amount). 
Another method should accept an int (for account type code) and double (for amount). 
Another method should accept two double parameters (for a fixed amount and 
deposited amount). 
31 
BIZOTIC 
Input Format: 
The first input will be the account type (either "Savings", "Fixed Deposit", or 
"Recurring Deposit"). 
The second input will be the amount deposited (double). 
Output Format: 
Display the calculated interest based on the account type and the deposited amount. 
Sample Input 1: 
Savings 
10000 
Sample Output 1: 
makefile 
Interest: 400.0 
Sample Input 2: 
Fixed Deposit 
15000 
Sample Output 2: 
makefile 
Interest: 900.0 
 */