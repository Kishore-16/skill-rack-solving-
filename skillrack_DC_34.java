/*
DAILY CHALLENGE
ProgramID-8014
SkillRack
Product of Xth Digits - First and Last
The program must accept two integers N and X as the input. The program must print the product of the Xth digit from the first and the Xth digit from the last in the integer N as the output.
Boundary Condition(s):
1 <= N <= 10 ^ 18
1 <= X <= Number of digits in N
Input Format:
The first line contains two integers N and X separated by a space.
Output Format:
Xth digit from the last The first line contains the product of the Xth digit from the first and the Xt in the integer N.
Example Input/Output 1:
Input: 34586 2
Output: 32
Explanation:
The 2nd digit from the first in 34586 is 4.
The 2nd digit from the last in 34586 is 8.
So their product is 32 (4*8).
Hence the output is 32
Example Input/Output 2:
Input: 16840 5
Output: 0
*/
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String n = sc.next();
        int x = sc.nextInt();
        
        int len = n.length();
        int firstXDigit = n.charAt(x - 1) - '0';
        int lastXDigit = n.charAt(len - x) - '0';
        
        System.out.println(firstXDigit * lastXDigit);
    }
}


import java.util.*;
public class Hello {

    public static void main(String[] args) {
		//Your Code Here
     Scanner sc = new Scanner(System.in);
     String n= sc.next();
     int a = sc.nextInt();
     System.out.print(Integer.parseInt(Character.toString(n.charAt(a-1)))*Integer.parseInt(Character.toString(n.charAt(n.length()-a))));
    }
}
