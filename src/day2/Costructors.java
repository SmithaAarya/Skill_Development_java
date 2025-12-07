package day2;
import java.util.*;
import java.util.Scanner;
class Shape {
    int length;
    int breadth;
    int height;
    int radius;

    // Constructor for Cube
    public Shape(int length, int breadth, int height) {
        this.length = length;
        this.breadth = breadth;
        this.height = height;
    }

    // Constructor for Sphere
    public Shape(int radius) {
        this.radius = radius;
    }

    // Constructor for Cylinder
    public Shape(int radius, int height) {
        this.radius = radius;
        this.height = height;
    }

    public int calculateAreaOfCube() {
        return 6 * length * breadth; // Surface area of cube    
    }

    public double calculateAreaOfSphere() {
        return 4 * Math.PI * radius * radius; // Surface area of sphere
    }

    public double calculateAreaOfCylinder() {
        return 2 * Math.PI * radius * (radius + height); // Surface area of cylinder
    }
}

public class Costructors {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter length, breadth, height and radius:");
        int length=sc.nextInt();
        int breadth=sc.nextInt();
        int height=sc.nextInt();
        int radius=sc.nextInt();    
        Shape shape1=new Shape(length,breadth,height);
        Shape shape2=new Shape(radius);
        Shape shape3=new Shape(radius,height);
        System.out.printf("Area of Cube is %d\n",shape1.calculateAreaOfCube());
        System.out.printf("Area of Sphere is %.2f\n",shape2.calculateAreaOfSphere());
        System.out.printf("Area of Cylinder is %.1f\n",shape3.calculateAreaOfCylinder());
        sc.close();
    }
}





























































/*THEORY CONCEPTS: 
1. Constructor types (default, parameterized) 
2. Constructor Overloading 
3. this keyword usage 
4. Static Variables and Methods,Static Blocks 
PROGRAM 1 
Create a class Main with the following member variables int length int breadth int height int 
radius In Main class, get the details of the values of all variables and pass it to the shape class 
Create a class Shape with the following member variables int length int breadth int height int 
radius The values are passed from the Main class as parameters to the constructors in Shape 
class. In Shape class, create four constructors. The first constructor is the default 
constructor.Shape(){} The second constructor is for the cube, which receives length, breadth, 
and height as arguments. Shape(int length, int breadth, int height) {constructor body} The 
third constructor is for the sphere, which receives radius as arguments. Shape(int 
radius) {constructor body} The fourth constructor is for the cylinder, which receives radius 
and height as arguments. Shape(int radius, int height) {Constructor body} Include three 
methods in Shape class namely public float calculateAreaOfCylinder() public float 
calculate AreaOfSphere() public Integer calculateAreaOfCube() to calculate the area of each 
shapes. 
Sample Input and Output 1 : 
1.Cube 
2.Sphere 
3.Cylinder 
Enter the choice 
1 
length 
Y7 
21 
10 
breadth 
20 
height 
30 
Area of Cube is 6000 
Sample Input and Output 2: 
1. Cube 
2. Sphere 
3. Cylinder 
Enter the choice 
2 
radius 
10 
Area of Sphere is 4186.67 
Sample Input and Output 3: 
1. Cube 
2. Sphere 
3. Cylinder 
Enter the choice 
3 
radius 
10 
height 
5 
Area of Cylinders is 1570.0 
Case 1 
Input (stdin) 
1 
10 
222 
20 
30 
Output (stdout) 
1.Cube 
2.Sphere 
3.Cylinder 
Enter the choice 
length 
breadth 
height 
Area of Cube is 6000 

 */