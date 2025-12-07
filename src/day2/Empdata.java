package day2;
import java.util.Scanner;
public class Empdata {
    class Employee {

        private String name;
        private double salary;
        private double newsalary;

        // Getter for name
        public String getName() {
            return name;
        }

        // Setter for name
        public void setName(String name) {
            this.name = name;
        }

         // Setter for salary
        public void setSalary(double salary) {
            this.salary = salary;
        }
        // Getter for salary
        public double getSalary() {
            return salary;
        }
        
    }

    private String name;
    private double salary;
    private double newSalary;
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Empdata emp = new Empdata();
        System.out.println("Enter Employee Name:"); 
        emp.name = sc.nextLine();
        System.out.println("Enter Employee Salary:");
        emp.salary = sc.nextDouble();
        System.out.println("Enter New Salary to Update:");
        emp.newSalary = sc.nextDouble();
        Empdata updatedEmp = new Empdata();
        Employee employee = updatedEmp.new Employee();
        employee.setName(emp.name);
        employee.setSalary(emp.newSalary);
        System.out.println("Employee Name: " + employee.getName() + ", Salary: " + employee.getSalary());
        sc.close();
    }
}



/*Employee Data Management using Encapsulation 
Arjun works in an HR department and needs to store employee data securely. He wants to 
create a class Employee where name and salary are private instance variables. Provide getter 
and setter methods to access and modify the private data. Implement encapsulation to ensure 
the employee's salary can be updated only through the setter. 
Input Format: 
The first input is the employee name (string). 
The second input is the salary of the employee (double). 
The third input is the new salary (double). 
Output Format: 
Display the employee's name and salary after updating it. 
Sample Input 1: 
Rajesh 
50000 
55000 
Sample Output 1: 
Employee Name: Rajesh, Salary: 55000.0 
Sample Input 2: 
Suresh */
