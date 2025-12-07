package day4;


import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.Scanner;

public class HomeWork4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter product IDs separated by spaces:");
        String input = scanner.nextLine();
        List<Integer> productIds = Arrays.stream(input.split(" "))
                                         .map(Integer::parseInt)
                                         .collect(Collectors.toList());
        List<Integer> uniqueProductIds = productIds.stream()
                                                   .distinct()
                                                   .collect(Collectors.toList());
        System.out.println("Unique product IDs: " + uniqueProductIds);
        scanner.close();
    }
}











































/*Consider a case where an e-commerce platform displays a list of product IDs on the 
homepage. Occasionally, due to database issues or filtering errors, some product IDs appear 
multiple times. The goal is to clean up the list by removing duplicates, while ensuring that the 
order in which the product IDs appear is maintained. 
A programmer needs to write code that removes duplicates from a list of product IDs, while 
keeping the original order intact. The task involves using Java Streams to perform this 
operation efficiently. 
Input Format 
A list of integers representing product IDs, which may contain duplicates. 
Output Format 
A list of integers with duplicates removed, maintaining the order of their first occurrence. 
Sample Input 
[101, 102, 103, 102, 104, 101, 105] 
Sample output: 
[101, 102, 103, 104, 105] 
 */