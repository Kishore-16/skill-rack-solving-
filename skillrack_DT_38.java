/*
DAILY TEST
ProgramID-8457
SkillRack
Largest Positive or Largest Negative
The program must accept N integers as the input. The program must print the output based on the following conditions.
-If the count of positive integers is greater than or equal to the count of negative integers then print the largest positive integer.
-If the count of negative integers is greater than the count of positive integers then print the largest negative integer as the output.
-If there is no positive integer and no negative integer then print -1 as the output.
Boundary Condition(s):
1 <= N <= 100
-10^8 <= Each integer value <= 10^8
Input Format:
The first line contains the value of N.
The second line contains N integers separated by space(s).
Output Format:
The first line contains either the largest positive integer or the largest negative integer or -1.
Example Input/Output 1:
Input:
7 17-915-5-20 19 4
Output:
19
Explanation:
The count of positive integers is 4.
The count of negative integers is 3.
Here the count of positive integers is greater than the count of negative integers.
So the largest positive integer 19 is printed as the output.
*/

import java.util.*;
public class Hello {

    public static void main(String[] args) {
		//Your Code Here
      Scanner sc= new Scanner(System.in);
      int num = sc.nextInt();
      int pmax=Integer.MIN_VALUE;
      int nmax=Integer.MIN_VALUE;
      int z=0,p=0,n=0;
      for(int i=0;i<num;i++){
          int a = sc.nextInt();
          
          if(a>0){
              if(pmax<a){
                  pmax=a;
              }
              p++;
          }
          else if (a<0){
              if(nmax<a){
                  nmax=a;
              }
              n++;
          }
          else{
              z++;
          }
      }
      if(z==num){
          System.out.print(-1);
      }
      else if(p>=n){
          System.out.print(pmax);
      }
      else if (p<n){
          System.out.print(nmax);
      }
      
	}
}
