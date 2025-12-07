package day2;
import java.util.Scanner;
class Employee {
    public int empId;
    public float salary;

    // Constructor
    public Employee(int empId, float salary) {
        this.empId = empId;
        this.salary = salary;
    }
}
class EmpLevel extends Employee {
    // Constructor
    public EmpLevel(int empId, float salary) {
        super(empId, salary);
    }

    // Method to determine level
    public int determineLevel() {
        if (salary > 1000) {
            return 1; // Level 1
        } else {
            return 2; // Level 2
        }
    }
}
public class Salary {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter employee id");
        int empId=sc.nextInt();
        System.out.println("Enter salary");
        float salary=sc.nextFloat();    
        System.out.println(empId);
        System.out.println(salary);
        EmpLevel empLevel=new EmpLevel(empId,salary);
        System.out.println(empLevel.determineLevel());
        sc.close();
    }
}























































/*A company maintains a database that has the details of all the employees. 
There are two levels of employees where level 1 is the top management having a salary more 
than 1000 dollars and level 2 is the staff who are getting a salary less than 1000 dollars. 
Create a base class named "Employee" with empId and salary as attributes. Create a subclass, 
empLevel, that extends the employee and categorises the employee into various levels, and 
implements the following concept. 
Input Format 
The input should contain integer the employee ID and salary of the employee 
Note: Employee id should be of integer type and salary float type. 
Output Format 
The output of the program must display the employee id, salary, and level of the employee, 
one below the other in the same order. 
Sample Input 
253 5.6 
Sample Output 
253 
5.6 
2 
 */