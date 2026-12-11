/*
Write a function differenceOfMultiples(n, m) that takes two integers, n and m, as arguments. The function should compute the sum of all numbers from 1 to m (both inclusive) that are divisible by n and the sum of all numbers from 1 to m that are not divisible by n. Then, it should return the absolute difference between these two sums.

Note:

You should compute the sum of numbers divisible by n and the sum of numbers not divisible by n. The result should be the absolute difference between these two sums. Example:

Input:

n: 4 m: 20 Output:

90 Explanation:

Sum of numbers divisible by 4: 4 + 8 + 12 + 16 + 20 = 60 Sum of numbers not divisible by 4: 1 + 2 + 3 + 5 + 6 + 7 + 9 + 10 + 11 + 13 + 14 + 15 + 17 + 18 + 19 = 150 Difference: 150 - 60 = 90

Input Format

4 20

Constraints

n > 0 and m > 0 Sum lies within the integral range.

Output Format

90

Sample Input 0

4
20
Sample Output 0

90
Sample Input 1

3
10
Sample Output 1

19
*/

import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m =sc.nextInt();
        int dsum=0,nsum=0;
        for(int i=1 ;i<=m;i++){
            if(i%n==0){
                dsum+=i;
            }
            else{
                nsum+=i;
            }
        }
        System.out.print((dsum-nsum < 0)?nsum-dsum : dsum-nsum);
    }
}
