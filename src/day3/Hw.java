package day3;
import java.util.Scanner;
class Person {
    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
}
class Student extends Person {
    String university;

    Student(String name, int age, String university) {
        super(name, age);
        this.university = university;
    }
}
class Graduate extends Student {
    int graduationYear;

    Graduate(String name, int age, String university, int graduationYear) {
        super(name, age, university);
        this.graduationYear = graduationYear;
    }

    @Override
    public String toString() {
        return "Graduate " + name + ", Age: " + age + ", University: " + university + ", Year: " + graduationYear;
    }
}

public class Hw {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Read input values
        System.out.println("Enter name:");
        String name = scanner.nextLine();
        System.out.println("Enter age:");
        int age = Integer.parseInt(scanner.nextLine());
        System.out.println("Enter university:");
        String university = scanner.nextLine();
        System.out.println("Enter graduation year:");
        int graduationYear = Integer.parseInt(scanner.nextLine());

        // Create Graduate object
        Graduate graduate = new Graduate(name, age, university, graduationYear);

        // Print graduate details
        System.out.println(graduate);

        scanner.close();
    }
}

















































/*Pooja is developing a system to track students and their education history. She creates a 
superclass Person with attributes name and age. The Student subclass inherits from Person 
and adds an attribute university. Another subclass, Graduate, inherits from Student and adds 
an attribute graduation Year. Implement these classes and print the details of the graduate. 
Input Format: 
The first line contains the name of the person (string). 
The second line contains the age of the person (integer). 
The third line contains the university the student attended (string). 
The fourth line contains the graduation Year of the graduate (integer). 
Output Format: 
Display the details of the graduate in the following format: "Graduate <name>, Age: 
<age>, University: <university>, Year: <graduation Year>" 
Sample Input 1: 
Neeraj 
24 
IIT Delhi 
2023 
Sample Output 1: 
Graduate Neeraj, Age: 24, University: IIT Delhi, Year: 2023 
Sample Input 2: 
Shreya 
22 
Anna University 
2022 
Sample Output 2: 
Graduate Shreya, Age: 22, University: Anna University, Year: 2022 */