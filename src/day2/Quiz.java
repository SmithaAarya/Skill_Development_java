package day2;
import java.util.Scanner;
public class Quiz {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.printf("Enter the reg code:\n");
        int n=sc.nextInt();
        if(n<10)
        {
            System.out.println("Invalid Input");
        }
        else
        {
            int lastDigit=n%10;
            int firstDigit=0;
            while(n>0)
            {
                firstDigit=n%10;
                n=n/10;
            }
            int diff=firstDigit - lastDigit;
            int absDiff=Math.abs(diff);
            System.out.println("Team Assigned:"+absDiff);
        }   
        sc.close();

    }
}
/*
         ex: 345
          first dig=3
          last dig=5
          3-5= -2
          mod of the diff = | -2 | = 2 
          2 is the team assigned for participant with reg code 345
Super Quiz Bee is a famous quiz Competition that tests students on a wide variety of 
academic subjects. This week's competition was a Team event and students who register for 
the event will be given a unique registration code N. The participants are teamed into 10 
teams and the team to which a participant is assigned depends on the absolute difference 
between the first and last digit in the registration code. 
The event organisers wanted your help in writing an automated program that will ease their 
job of assigning teams to the participants. If the registration number given is less than 10, 
then the program should display "Invalid Input". 
Input Format 
The only line of input contains an integer N. 
Output Format 
Output the absolute difference between the first and last digit of N. 
Sample Input 
345 
Sample Input 
9 
Sample Output 
2 
Sample Output 
Invalid Input */