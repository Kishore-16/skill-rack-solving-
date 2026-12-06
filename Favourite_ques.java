/*Given an array of size N, rotate it to the right by K positions.

Input Format

First line: Integer N

Second line: N space-separated integers

Third line: Integer K

Constraints

1 ≤ N ≤ 10⁵

0 ≤ K ≤ 10⁹

Output Format

Print the rotated array

Sample Input 0

5
1 2 3 4 5
2
Sample Output 0

4 5 1 2 3
Explanation 0

Right rotation by 2 shifts last two elements to front

Sample Input 1

5
1 2 3 4 5
1
Sample Output 1

5 1 2 3 4
Sample Input 2

5
9 8 7 6 5
7
Sample Output 2

6 5 9 8 7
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
                int[] a= new int[n];
                for( int i=0;i<n;i++){
                    a[i]=sc.nextInt();
                }
                int k=sc.nextInt();
                k=k%n;
                for( int i=0,j=n-1;i<j;i++,j--){
                    a[i]=(a[i]+a[j])-(a[j]=a[i]);
                }
                for( int i=0,j=k-1;i<j;i++,j--){
                    a[i]=(a[i]+a[j])-(a[j]=a[i]);
                }
                 for( int i=k,j=n-1;i<j;i++,j--){
                    a[i]=(a[i]+a[j])-(a[j]=a[i]);
                }
                for( int i=0;i<n;i++){
                    System.out.print(a[i]+" ");
                }
            }
        }
