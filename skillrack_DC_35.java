/*
DAILY CHALLENGE
ProgramID-8325
SkillRack
Next Integer with Unit Digit
The program must print accept an integer N as the input. The program must print the next integer of N which has the unit digit as 2 as the output.
Boundary Condition(s):
1 <= N <= 10 ^ 8
Input Format:
The first line contains N.
Output Format:
The first line contains an integer.
Example Input/Output 1:
Input:
2
Output:
12
Explanation:
The first integer after 2 which has its unit digit as 2 is 12.
Example Input/Output 2:
Input: 145
Output:
152
Max Execution Time Limit: 4000 millisecs
*/

import java.util.*;
public class Hello {

    public static void main(String[] args) {
		//Your Code Here
   Scanner sc = new Scanner(System.in);
   int n = sc.nextInt();
   while(++n%10!=2){
       continue;
   }
      System.out.print(n);
	}
}
