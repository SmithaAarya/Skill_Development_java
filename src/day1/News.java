package day1;
import java.util.Scanner;

public class News {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("w:"+"Enter the num of newspapers sold");
        int w = sc.nextInt();
        System.out.println("x:"+"Enter the cost per copy");
        int x = sc.nextInt();
        System.out.println("y:"+"Enter the cost agency spent");
        int y= sc.nextInt();
        int profit = (x - y) * w;
        System.out.println("profit: "+profit);
    }
}
