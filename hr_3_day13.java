/*
Arun wanted to excel in Math. He was learning about Kaprekar numbers from Meena, his Math teacher. She gave him a few random numbers and asked him to find out whether they are Kaprekar numbers or not.

(Consider an n-digit number k. Square it and add the right n digits to the left n or n-1 digits. If the resultant sum is k, then k is called a Kaprekar number. For example, 9 is a Kaprekar number since 9^2 = 81 and 8 + 1 = 9. Similarly, 297 is a Kaprekar number as 297^2 = 88209 and 88 + 209 = 297).

Can you help Arun write a program to determine whether a given number is a Kaprekar number?

Input Format

Input consists of a single integer.

Constraints

NA

Output Format

If the output is a Kaprekar number print "Kaprekar Number" else "Not a Kaprekar Number".

Sample Input 0

45
Sample Output 0

Kaprekar Number
Sample Input 1

23
Sample Output 1

Not a Kaprekar Number
*/

import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        int c=1,t=x;
        while(t>0){
            c*=10;
            t/=10;
        }
        t=(int)Math.pow(x,2);
        if((t%c + t/c)==x){
            System.out.print("Kaprekar Number");
        }
        else{
            System.out.print("Not a Kaprekar Number");
        }
    }
}
