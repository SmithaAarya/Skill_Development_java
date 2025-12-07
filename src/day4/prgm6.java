package day4;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
public class prgm6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a string: ");
        String input = scanner.nextLine();

        // Remove punctuation and convert to lowercase
        String sanitizedInput = input.replaceAll("[^a-zA-Z0-9\\s]", "").toLowerCase();
        String[] words = sanitizedInput.split("\\s+");

        Map<String, Integer> wordCountMap = new HashMap<>();

        for (String word : words) {
            if (!word.isEmpty()) {
                wordCountMap.put(word, wordCountMap.getOrDefault(word, 0) + 1);
            }
        }

        System.out.println("Word occurrences:");
        for (Map.Entry<String, Integer> entry : wordCountMap.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }

        scanner.close();
    }
}






































/*Harini is a content analyst at an online media company that tracks trending topics on social 
media. Her team receives large blocks of text data daily, filled with various user comments 
and hashtags. To quickly identify frequently mentioned words or topics, Harini is tasked with 
creating a tool that counts the occurrences of each word in a given text block. 
How can Harini implement this Java program to efficiently count each word's occurrences in 
a given text block, using the Map interface and HashMap? Ensure the implementation is 
case-insensitive and ignores punctuation. 
Sample Input: 
Enter a string: 
This is a test. This test is only a test. 
Sample Output: 
Word occurrences: 
a: 2 
test: 1 
this: 2 
only: 1 
is: 2 
test.: 2 

 */
