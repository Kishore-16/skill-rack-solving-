/*
An Armstrong number is a number that is equal to the sum of its own digits each raised to the power of the number of digits

For a 3-digit number, it is an Armstrong number if ABC = A^3 + B^3 + C^3
For a 4-digit number, it is an Armstrong number if ABCD = A^4 + B^4 + C^4 + D^4
Your task is to determine if a given number is an Armstrong number.

Input Format

The input consists of a single integer 𝑁

Constraints

1<=N<=10^6

Output Format

Print "YES" if the number is an Armstrong number.
Print "NO" if the number is not an Armstrong number.
Sample Input 0

153
Sample Output 0

YES
Explanation 0

The number 153 has 3 digits.
Compute 1^3 + 5^3 + 3^3 = 1 + 125 + 27 = 153
Since 153 equals the sum, it is an Armstrong number.
Sample Input 1

9474
Sample Output 1

YES
Explanation 1

The number 9474 has 4 digits.
Compute 9^4 + 4^4 + 7^4 + 4^4 = 6561 + 256 + 2401 + 256 = 9474
Since 9474 equals the sum, it is an Armstrong number.
*/

import java.io.*;
        import java.util.*;
        import java.text.*;
        import java.math.*;
        import java.util.regex.*;

        public class Solution {
            public static void main(String args[] ) throws Exception {
                /* Enter your code here. Read input from STDIN. Print output to STDOUT */
                Scanner sc = new Scanner(System.in);
                int n = sc.nextInt();
                int t=n,c=0,sum=0;
                while(t>0){
                    c++;
                    t=t/10;
                }
                t=n;
                while(t>0){
                    sum= sum +(int) Math.pow(t%10,c);
                    t=t/10;
                    
                }
                if(sum==n){
                    System.out.print("YES");
                }
                else{
                    System.out.print("NO");
                }
            }
        }
