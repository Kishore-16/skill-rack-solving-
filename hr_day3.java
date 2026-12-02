/*
In the secret intelligence department, Agent Alex receives a mysterious code number from the enemy's communication system. To decode the message, Alex must determine whether the given number is a Spy Number or not.

The intelligence department follows a special rule: a number is considered a Spy Number if the sum of its digits is equal to the product of its digits.

For example, consider the number 1124.

Sum of digits = 1 + 1 + 2 + 4 = 8
Product of digits = 1 × 1 × 2 × 4 = 8
Since both the sum and product are equal, 1124 is classified as a Spy Number.

Your task is to help Agent Alex write a program that takes an integer as input and determines whether it is a Spy Number or not.

Input Format

A single integer N representing the secret code number.

Constraints

1≤N≤10^9

Output Format

Print "Spy Number" if the given number is a Spy Number.

Otherwise, print "Not a Spy Number".

Sample Input 0

1124
Sample Output 0

Spy Number
Explanation 0

Explanation The given number is 1124.

Sum of digits = 1 + 1 + 2 + 4 = 8
Product of digits = 1 × 1 × 2 × 4 = 8
Since the sum of digits is equal to the product of digits, the given number is a Spy Number.

Sample Input 1

1234
Sample Output 1

Not a Spy Number
Explanation 1

The given number is 1234.

Sum of digits = 1 + 2 + 3 + 4 = 10
Product of digits = 1 × 2 × 3 × 4 = 24
Since the sum of digits is not equal to the product of digits, the given number is not a Spy Number.
*/

import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if(spy(n)){
            System.out.print("Spy Number");
        }
        else{
             System.out.print("Not a Spy Number");
        }
    }
    public static boolean spy(int n ){
        int sum=0,pro=1;
        while(n>0){
            sum=sum+(n%10);
            pro=pro*(n%10);
            n=n/10;
        }
        if(sum==pro){
            return true;
        }
        else{
            return false;
        }
    }
}
