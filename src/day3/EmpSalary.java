package day3;
import java.util.Scanner;
class Employee {
    public double calculateBonus(double salary) {
        return salary * 0.10;
    }
}
class Manager extends Employee {
    @Override
    public double calculateBonus(double salary) {
        return salary * 0.15;
    }
}

public class EmpSalary {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter role (Employee/Manager):");
        String role = scanner.nextLine();
        System.out.println("Enter salary:");
        double salary = scanner.nextDouble();
        Employee emp;
        if (role.equals("Manager")) {
            emp = new Manager();
        } else {
            emp = new Employee();
        }
        double bonus = emp.calculateBonus(salary);
        System.out.println("Bonus: " + bonus);
        scanner.close();

    }
}











































/*Sunil is building a system for an office where employees and managers get different bonuses. 
He creates a superclass Employee with a method calculateBonus() that returns a 10% bonus 
of the salary. The Manager subclass overrides the method to return a 15% bonus of the salary. 
Implement method overriding to display the bonus amount for both employee and manager. 
Input Format: 
The first input is the role of the employee ("Employee" or "Manager"). 
The second input is the salary of the employee (double). 
Output Format: 
• Display the bonus amount for the given employee. 
Sample Input 1: 
Employee 
50000 
Sample Output 1: 
Bonus: 5000.0 
Sample Input 2: 
Manager 
70000 
Sample Output 2: 
Bonus: 10500.0 
 */