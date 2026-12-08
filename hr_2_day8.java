/*
Given a square matrix of size n x n, where n represents both the number of rows and columns, write a program to traverse the matrix in a spiral order.

Input Format

The first line contains N, indicating the number of rows and columns in the matrix. The following N lines each contain N values, representing the elements of the matrix.

Constraints

NA

Output Format

A single line containing integers with space represents the desired traversal.

Sample Input 0

3 
1 2 3
4 5 6
7 8 9
Sample Output 0

1 2 3 6 9 8 7 4 5
Sample Input 1

2
1 2
2 3
Sample Output 1

1 2 3 2 
*/

import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[][] a= new int[n][n];
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++)
            a[i][j]=sc.nextInt();
        }
        int top=0,lft=0,rgt=n-1,bot=n-1;
        while(top<=bot && lft<=rgt){
            for(int i=lft;i<=rgt;i++){
                System.out.print(a[top][i]+" ");
            }
            top++;
            for(int i=top;i<=bot;i++){
                System.out.print(a[i][rgt]+" ");
            }
            rgt--;
            for(int i=rgt;i>=lft;i--){
                System.out.print(a[bot][i]+" ");
            }
            bot--;
             for(int i=bot;i>=top;i--){
                System.out.print(a[i][lft]+" ");
            }
            lft++;
        }
    }
}
