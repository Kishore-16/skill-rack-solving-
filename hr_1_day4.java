/*
In the kingdom of Numeria, a treasure collector named Alex discovers several ancient treasure chests. Each chest contains a secret number engraved on it. According to an ancient rule, some numbers are considered Generous Numbers because their smaller divisors, when added together, produce a value greater than the number itself.

The king decides to reward the treasure collectors who can identify these special numbers.

A number is called an Abundant Number if the sum of all its proper divisors is greater than the original number.

A proper divisor is a positive integer that divides the given number exactly, excluding the number itself.

For example, consider the number 12.

The proper divisors of 12 are:

1, 2, 3, 4, 6

Their sum is:

1+2+3+4+6=16

Since 16 is greater than 12, the number 12 is an Abundant Number.

Now, Alex needs your help to identify whether a given treasure number is abundant or not.

Input Format

A single integer N representing the secret number engraved on the treasure chest.

Constraints

1 <= N <= 10^6

Output Format

Print "Abundant Number" if the sum of its proper divisors is greater than the given number.

Otherwise, print "Not an Abundant Number".

Sample Input 0

12
Sample Output 0

Abundant Number
Explanation 0

The given number is 12.

The proper divisors of 12 are:

1, 2, 3, 4, 6

Calculate their sum:

1+2+3+4+6=16

Since the sum of proper divisors (16) is greater than the original number (12), it is an Abundant Number.

Sample Input 1

15
Sample Output 1

Not an Abundant Number
Explanation 1

The given number is 15.

The proper divisors of 15 are:

1, 3, 5

Calculate their sum:

1+3+5=9

Since the sum of proper divisors (9) is less than the original number (15), it is not an Abundant Number.
*/

import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sum=0;
        for(int i =1;i<=n/2;i++){
            if(n%i==0){
                sum=sum+i;
            }
        }
        if(sum>n){
            System.out.print("Abundant Number");
        }
        else{
            System.out.print("Not an Abundant Number");
        }
    }
}
