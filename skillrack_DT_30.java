/*
DAILY TEST
ProgramID-8437
Skill Rack
Print Even Digits
The program must accept N integers as the input. The program must print only the integers containing only even digits as the output. If there is no such integer then the program must print -1 as the output.
Boundary Condition(s):
1 <= N <= 1000
1 <= Each integer value <= 10^9
Input Format:
The first line contains N.
The second line contains N integers separated by space.
Output Format:
The first line contains integers separated by space.
Example Input/Output 1:
Input:
5 245 62 87 108 24
Output:
62 24
Explanation:
The first integer has both odd and even digits so it is not printed.
The second integer has only even digits so it is printed.
The third integer has both odd and even digits so it is not printed.
The fourth integer has only even digits so it is printed.
The fifth integer has only even digits so it is printed.
Example Input/Output 2:
Input:
4 41 3826 123 921
Output: -1
*/

import java.util.*;
public class Hello {

    public static void main(String[] args) {
		//Your Code Here
     Scanner sc = new Scanner(System.in);
     int n= sc.nextInt();
     boolean b=false;
     for(int i =0;i<n;i++){
         int a = sc.nextInt();
         int t=a;
         while(a>0){
             if((a%10)%2==1){
                 break;
             }
             a/=10;
         }
         if(a==0){
             System.out.print(t+" ");
             b=true;
         }
     }
     if(!b)
     System.out.print(-1);
	}
}
