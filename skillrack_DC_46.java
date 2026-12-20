/*
DAILY CHALLENGE
ProgramID-8400
SkillRack
Leap Year from Y1 to Y2
The program must accept two years Y1 and Y2 as the input. The program must print all the leap years from Y1 to Y2 (inclusive of Y1 and Y2) as the output. If there is no leap year from Y1 to Y2 then the program must print -1 as the output.
Boundary Condition(s):
1 <= Y * 1 < Y * 2 <= 9999
Input Format:
The first line contains Y1 and Y2 separated by a space.
Output Format:
The first line contains the leap years from Y1 to Y2 or -1.
Example Input/Output 1:
Input:
1996 2019
Output: 1996 2000 2004 2008 2012 2016
Example Input/Output 2:
Input:
1897 1903
Output:
-1
Max Execution Time Limit: 4000 millisecs
*/

import java.util.*;
public class Hello {

    public static void main(String[] args) {
		//Your Code Here
   Scanner sc = new Scanner(System.in);
   int n1 = sc.nextInt();
   int n2 = sc.nextInt();
   int i,f=0;
   for( i=n1;i<=n2;i++){
       if(i%400==0){
           System.out.print(i+" ");
           f=1;
       }
       else if(i%4==0 && i%100!=0){
           System.out.print(i+" ");
           f=1;
       }
   }
   if(f==0){
       System.out.print(-1);
   }
	}
}
