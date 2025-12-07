package day3;
import java.util.Arrays;
import java.util.Scanner;

public class Speed {
    public static int[] calculateScores(int[] speeds) {
        int n = speeds.length;
        int[] score = new int[n];

        // Initialize the score array with 1s
        Arrays.fill(score, 1);

        // Calculate the product of all elements to the left of each index
        int leftProduct = 1;
        for (int i = 0; i < n; i++) {
            score[i] *= leftProduct;
            leftProduct *= speeds[i];
        }

        int rightProduct = 1;
        for (int i = n - 1; i >= 0; i--) {
            score[i] *= rightProduct;
            rightProduct *= speeds[i];
        }
        // Calculate the product of all elements to the right of each index
        return score;
    }



    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the speeds of Ravi, Sita, Mohan, and Geeta separated by spaces:");
        String input = scanner.nextLine();
        String[] inputArray = input.split(" ");
        int[] speeds = new int[inputArray.length];

        for (int i = 0; i < inputArray.length; i++) {
            speeds[i] = Integer.parseInt(inputArray[i]);
        }

        int[] scores = calculateScores(speeds);
        System.out.println("The scores are: " + Arrays.toString(scores));
    } 
}







































/*Ravi, Sita, Mohan, and Geeta are in a relay race, and their speeds are represented as an
integer array. After the race, you want to determine a special score for each of them. This
score is the product of the speeds of all participants except their own speed. The challenge is
to calculate this without using division.

Problem Statement:
Given an integer array speeds representing the running speeds of Ravi, Sita, Mohan, and
Geeta, return a new array score where score[i] is the product of all elements of speeds except
speeds[i].

Example 1:
Input:
speeds = [1, 2, 3, 4]
Output:
score = [24, 12, 8, 6]

Example 2:
Input:
speeds = [-1,1,0,-3,3]
Output:
score =[0,0,9,0,0] */
