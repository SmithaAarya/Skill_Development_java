package day1;

import java.util.Scanner;
public class Cricket {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int l = sc.nextInt();
        int b =  sc.nextInt();
        int rl=2*(l+b);
        int area=l*b;
        System.out.println(rl);
        System.out.println(area);
    }
}
