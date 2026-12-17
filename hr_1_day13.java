/*
Int Calculate(int m, int n);

You are required to implement a function that calculates the sum of all integers within a given range that are divisible by both 3 and 5. The range is defined by two positive integers, m and n, inclusive. Your function should return this sum.

The task involves iterating through all integers from m to n (both inclusive) and checking if each number is divisible by both 3 and 5. If a number meets this condition, it should be added to a cumulative sum, which will be returned at the end of the function. Enter the value of m: 1 Enter the value of n: 15 15

Input Format

Two positive integers, m and n, where 1≤𝑚≤𝑛≤10^6,1≤m≤n≤10^6

Constraints

1≤m≤n≤10^6

Output Format

A single integer representing the sum of all numbers divisible by both 3 and 5 in the specified range.

Sample Input 0

Enter the value of m: 1
Enter the value of n: 15
Sample Output 0

15
Sample Input 1

Enter the value of m: 20
Enter the value of n: 50
Sample Output 1

75
*/


import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        Scanner sc = new Scanner(System.in);
        for(int i=0;i<5;i++){
            sc.next();
        }
        int m=sc.nextInt();
        
        for(int i=0;i<5;i++){
            sc.next();
        }
        int n=sc.nextInt();
        int sum=0;
        for(int i=m;i<=n;i++){
            if(i%3==0 && i%5==0){
                sum+=i;
            }
        }
        System.out.print(sum);
    }
}
