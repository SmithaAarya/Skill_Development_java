package day4;

import java.util.Scanner;

class AgeNotWithinRangeException extends Exception {
    public AgeNotWithinRangeException(String message) {
        super(message);
    }
}
class NameNotValidException extends Exception {
    public NameNotValidException(String message) {
        super(message);
    }
}
class Student {
    private int rollNo;
    private String name;
    private int age;
    private String course;

    public Student(int rollNo, String name, int age, String course) throws AgeNotWithinRangeException, NameNotValidException {
        if (age < 15 || age > 21) {
            throw new AgeNotWithinRangeException("Age is not between 15 and 21");
        }
        if (!name.matches("[a-zA-Z]+")) {
            throw new NameNotValidException("Name contains invalid characters");
        }
        this.rollNo = rollNo;
        this.name = name;
        this.age = age;
        this.course = course;
    }

    @Override
    public String toString() {
        return rollNo + " " + name + " " + age + " " + course;
    }
}
public class UserException {
    public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    try {
        System.out.print("Enter roll no: ");
        int rollNo = Integer.parseInt(scanner.nextLine());
        System.out.print("Enter name: ");
        String name = scanner.nextLine();
        System.out.print("Enter age: ");
        int age = Integer.parseInt(scanner.nextLine());
        System.out.print("Enter course: ");
        String course = scanner.nextLine();

        Student student = new Student(rollNo, name, age, course);
        System.out.println(student);
    } catch (AgeNotWithinRangeException | NameNotValidException e) {
        System.out.println(e.getMessage());
    } catch (NumberFormatException e) {
        System.out.println("Invalid input format");
    } finally {
        scanner.close();
    }
}   
}



































/*Create a class Student with attributes roll no, name, age and course. Initialize values through 
the parameterized constructor. 
If the age of a student is not between 15 and 21 then generate a user-defined exception 
"AgeNotWithinRangeException". If the name contains numbers or special symbols raise 
exception 
"NameNotValidException". Define the two exception classes to display the message as shown 
in sample output. 
Example1 
Input 
100 
Babu 
20 
MCA 
Output 
100 Babu 20 MCA 
Explanation 
Since the input values satisfy the constraint, print the given data. 
Example2 
Input 
48 
100 
Babu 
24 
MCA 

Output 
Age is not between 15 and 21 
100 Babu 24 MCA 
Explanation 
Since the age input value did not satisfy the constraint, print the appropriate exception. 
 */