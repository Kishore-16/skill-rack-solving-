/*
N-base notation is a system for writing numbers that uses only n different symbols, This symbols are the first n symbols from the given notation list(Including the symbol for o) Decimal to n base notation are (0:0, 1:1, 2:2, 3:3, 4:4, 5:5, 6:6, 7:7, 8:8, 9:9, 10:A,11:B and so on upto 35:Z) Implement the following function Char* DectoNBase(int n, int num): The function accept positive integer n and num Implement the function to calculate the n-base equivalent of num and return the same as a string Steps: 1. Divide the decimal number by n,Treat the division as the integer division 2. Write the the remainder (in n-base notation) 3. Divide the quotient again by n, Treat the division as integer division 4. Repeat step 2 and 3 until the quotient is 0 5. The n-base value is the sequence of the remainders from last to first

Input Format

n: 12 num: 718

Constraints

1 < n < = 36

Output Format

4BA

Sample Input 0

45
4567
Sample Output 0

2BM
Sample Input 1

7
123456
Sample Output 1

1022634
*/

import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int num =sc.nextInt();
        int rem=0,t=0;
        String s ="";
        while(num>0){
            t=num%n;
            //t=(t>9)?t: t-10+65;
            s=(t<9) ? t+s: (char) (t-10+65)+s ;
            num/=n;
        }
        System.out.print(s);
    }
}
