package day1.conditional_stmt;
import java.util.Scanner;
public class KepricanNum {
    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
/* Kaprekar number 
A Kaprekar number is a number whose square when divided into two parts and such that the 
sum of parts is equal to the original number and none of the parts has value 0. 
Input: n = 45 
Output: Yes 
Explanation : 45*45 = 2025 and 20+ 25 is 45 
Input: n = 13 
Output: No 
Explanation : 13^2 = 169. Neither 16+ 9 nor 1 + 69 is equal to 13 
Input: n = 297 
Output: Yes 
Explanation: 297^2 = 88209 and 88+ 209 is 297 
Input: n = 10 
Output: No 
Explanation: 102 = 100. It is not a Kaprekar number even if sum of 100+ 0 is 100. This is 
because of the condition that none of the parts should have value 0. 
 */  
System.out.println("Enter a number to check whether it is Kaprekar number or not:");
long n=sc.nextLong();
long sq=n*n;
String str=Long.toString(sq);
boolean kp=false;
for(int i=1;i<str.length();i++)
{
    String left=str.substring(0,i);
    String right=str.substring(i);
    long l=Long.parseLong(left);
    long r=Long.parseLong(right);
    if(l+r==n && r!=0 && l!=0)
    {
        kp=true;
        break;

    }
}
System.out.println("Is Kaprekar number: "+kp);
sc.close();
    }
}










