/*
DAILY CHALLENGE
ProgramID-7998
SkillRack
Count of Special Characters
The program must accept a string S as the input. The program must print the count of special characters in the string S as the output.
Note: Special character is a character which is not an alphabet or not a digit.
Boundary Condition(s):
1 <= Length of S <= 100
Input Format:
The first line contains the string S.
Output Format:
The first line contains the count of special characters in S.
Example Input/Output 1:
Input:
eur09!^rp!e*!1*
Output:
6
Example Input/Output 2:
Input:
o$ra^nge*
Output: 3
Max Execution Time Limit: 4000 millisecs
*/


import java.util.*;
public class Hello {

    public static void main(String[] args) {
		//Your Code Here
   Scanner sc = new Scanner(System.in);
   String s = sc.nextLine();
   int t=0;
   for(int i=0;i<s.length();i++){
       char c = s.charAt(i);
       if(!Character.isLetter(c) && ! Character.isDigit(c)){
           t++;
       }
   }
   System.out.print(t);
	}
}
