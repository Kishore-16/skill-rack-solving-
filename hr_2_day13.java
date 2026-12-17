/*
Two arrays are said to be compatible if they are of the same size, and the ith element in the first array is greater than or equal to the ith element in the second array for all values of i. Write a program to determine whether the two arrays are compatible

Input Format

The input consists of 2n+2 integers. The first integer corresponds to ‘n1’, the size of the first array. The next ‘n1’ integers represent the elements of the first array. The following integer corresponds to 'n2', the size of the second array, and the remaining 'n2' integers represent the elements of the second array."

Constraints

NA

Output Format

The output is any one of the two strings "Compatible" or "Incompatible"

Sample Input 0

3
2
3
3
3
1
2
3
Sample Output 0

Compatible
Sample Input 1

5
2
3
6
8
1
5
1
1
1
1
2
Sample Output 1

Incompatible
*/


import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        int[] a = new int[n1];
        for(int i=0;i<n1;i++){
            a[i]=sc.nextInt();
        }
        int n2 =sc.nextInt();
        int b[] = new int[n2]; 
        int i;
        for(i=0;i<n2;i++){
            if(sc.hasNextInt()){
                 b[i]=sc.nextInt();
            }
            else{
                break;
            }
           
        }
        n2=i;
         i=0;
        if(n1==n2){
            for( i=0;i<n1;i++){
                if(a[i]<b[i]) break;
        }
        }
        if(n1!=n2 || i!=n1){
            System.out.print("Incompatible");
        }
        else{
             System.out.print("Compatible");
        }
            
}
}
