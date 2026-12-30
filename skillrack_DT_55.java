/*
DAILY TEST
ProgramID-8514
SkillRack
Sum - Multiples of X
The program must accept N integers and an integer S as the input. The program must calculate the value of X such that the sum of integers at the positions of multiple of X is equal to S. Then the program must print the value of X. If more than one such value exists, then the program must print the smallest value of X as the output.
Boundary Condition(s):
1 <= S <= 10 ^ 18
1 <= N <= 100
1 <= Value of each integer <= 10^9
Input Format:
The first line contains the values of N and S separated by a space.
The second line contains N integers separated by space(s).
Output Format:
The first line contains the value of X.
Example Input/Output 1:
Input:
5 11 45367
Output: 2
Explanation:
The integers which are present at the positions of mutiple of 2 are 5 and 6. So their sum is 11
which is equal to S.
Hence the output is 2
Example Input/Output 2:
Input:
8 34
11 14
18
20
12
34
19
14
Output: 4
*/

import java.util.*;
public class Hello {

    public static void main(String[] args) {
		//Your Code Here
     Scanner sc = new Scanner(System.in);
     int n = sc.nextInt();
     long s = sc.nextLong();
     long[] a = new long[n];
     for(int i=0;i<n;i++){
          a[i]=sc.nextLong();
     }
     int j=0;
     for(int i=1;i<=n;i++){
         long sum=0;
         for(j=0;j<n;j++){
             if((j+1)%i==0){
                 sum=sum+a[j];
             }
         }
           if(sum==s){
               System.out.print(i);
               break;
           }
     }
	}
}
