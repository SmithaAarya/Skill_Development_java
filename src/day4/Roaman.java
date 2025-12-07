package day4;
import java.util.HashMap;
import java.util.Map;   
import java.util.Scanner;
public class Roaman {   
    public static int romanToInt(String s) {
        Map<Character, Integer> romanMap = new HashMap<>();
        romanMap.put('I', 1);
        romanMap.put('V', 5);
        romanMap.put('X', 10);
        romanMap.put('L', 50);
        romanMap.put('C', 100);
        romanMap.put('D', 500);
        romanMap.put('M', 1000);

        int total = 0;
        int prevValue = 0;

        for (int i = s.length() - 1; i >= 0; i--) {
            char currentChar = s.charAt(i);
            int currentValue = romanMap.get(currentChar);

            if (currentValue < prevValue) {
                total -= currentValue;
            } else {
                total += currentValue;
            }
            prevValue = currentValue;
        }

        return total;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a Roman numeral: ");
        String s = scanner.nextLine();
        int result = romanToInt(s);
        System.out.println("The integer value is: " + result);
        scanner.close();
    }
}   


































/*Roman numerals are represented by seven different symbols: I, V, X, L, C, D and M. 
Symbol 
Value 
1 I 
V 5 
X 10 
L 50 
C 100 
D 500 
M 1000 
For example, 2 is written as II in Roman numerals, just two ones added together. 12 is written 
as XII, which is simply X + II. The number 27 is written as XXVII, which is XX + V + II. 
Roman numerals are usually written largest to smallest from left to right. However, the 
numeral for four is not IIII. Instead, the number four is written as IV. Because the one is 
before the five we subtract it making four. The same principle applies to the number nine, 
which is written as IX. There are six instances where subtraction is used: 
I can be placed before V (5) and X (10) to make 4 and 9. 
X can be placed before L (50) and C (100) to make 40 and 90. 
C can be placed before D (500) and M (1000) to make 400 and 900. 
Given a roman numeral, convert it to an integer. 
Example 1: 
Input: s = "III" 
Output: 3 
Explanation: III = 3. 

Example 2: 
Input: s = "LVIII" 
Output: 58 
Explanation: L= 50, V= 5, III = 3. 

Example 3: 
Input: s = "MCMXCIV" 
Output: 1994 
Explanation: M = 1000, CM = 900, XC 90 and IV = 4. 

 */