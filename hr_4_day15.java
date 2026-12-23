/*
Input: First line: N (the range 1 to N) Second line: N-1 integers (the array elements) Output: The missing number

Input Format

5 1 2 3 5

Constraints

NA

Output Format

4

Sample Input 0

7
1 2 3 4 6 7
Sample Output 0

5
*/

import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        int[] a =new int[n];
        int s=0;
        for(int i=0;i<n-1;i++){
            a[i]=sc.nextInt();
            s=s+a[i];
        }
        System.out.print((n*(n+1))/2 - s);
    }
}
