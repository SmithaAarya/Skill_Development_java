package day4;
import java.util.Scanner;
public class HalfReverse {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String s = scanner.nextLine();
        int n = s.length();
        String s1 = s.substring(0, n / 2);
        String s2 = s.substring(n / 2);
        String reversedS1 = new StringBuilder(s1).reverse().toString();
        String reversedS2 = new StringBuilder(s2).reverse().toString();
        String result = reversedS1 + reversedS2;
        System.out.println("Resulting string after half reverse: " + result);
        scanner.close();
        
    }
}






























/* Given a string of length 'n' and split the string into two, perform the reverse of both the splitted string and then join the reversed splitted strings into one and print
 ex: Input:  s="Harshith"
    s1=Hars
    s2=hith
    reverse(s1)=sraH
    reverse(s2)=htih
    Output: s="sraHhtih"
  */