package day4;

import java.util.ArrayList;
import java.util.List;  
import java.util.Scanner;
public class Prgm5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number of elements (N > 0): ");
        int n = Integer.parseInt(scanner.nextLine());

        List<Integer> increasingList = new ArrayList<>();
        int lastAdded = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {
            System.out.print("Enter integer " + (i + 1) + ": ");
            int num = Integer.parseInt(scanner.nextLine());

            if (num > lastAdded) {
                increasingList.add(num);
                lastAdded = num;
            }
        }

        System.out.println("List of integers in increasing sequence: " + increasingList);
        scanner.close();
    }
}


























/*. Overview of Collections Framework 
2. Lists 
3. Set 
4. Queue 
PROGRAM 1 
Using Java Library ArrayList as a List Interface implementation, input N integers from 
standard input and add to the list only if they form an increasing 
sequence. 
1. Take a number, N > 0 as input 
2. Accept N integers as input 
a. Add the number to the list only if it forms an increasing sequence else ignore 
3. Print the list 
Input Format 
Input number of elements, N > 0 
Enter each integer on the next N lines 
Output Format 
List of integers in increasing sequence ignoring out of order elements 
Sample Input 
7 
3 
5 
9 
4 
11 
13 
2 
Sample Output 
[3, 5, 9, 11, 13] 
Explanation 
The input numbers are 3, 5, 9, 4, 11, 13, 2. The numbers 4 and 2 are ignored as they do not 
form an increasing sequence. Hence the output is [3, 5, 9, 11, 13]. 

 */