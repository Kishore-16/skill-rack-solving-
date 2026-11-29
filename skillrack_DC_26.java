/*
DAILY CHALLENGE
ProgramID-8212
Skill Rack
String Values - Except the length X
The program must accept N string values and an integer X as the input. The program must print all the string values except the string values with the length X. If all the N string values are of the same length as X then the program must print -1 as the output.
Boundary Condition(s):
1 <= N <= 100
1 <= X_{1} Length of each string <= 1000
Input Format:
The first line contains the values of N and X separated by a space.
The next N lines each contain a string.
Output Format:
The list of lines each contains a string or the first line contains -1.
Example Input/Output 1:
Input:
46
football
player
cricket
coder
Output:
football
cricket
coder
Explanation:
Only the string "player" has the length 6. So it is not printed in the output.
Example Input/Output 2:
Input:
43 all age and are
Output:
-1
Max Execution Time Limit: 4000 millisecs
*/

import java.util.*;
public class Hello {

    public static void main(String[] args) {
		//Your Code Here
   Scanner sc = new Scanner(System.in);
   int n = sc.nextInt();
   int x = sc.nextInt();
   boolean boo=false;
   for(int i =0 ;i<n;i++){
       String s = sc.next();
       if(s.length()!=x){
           System.out.print(s+"\n");
           boo=true;
       }
   }
   if(!boo){
       System.out.print(-1);
   }
	}
}
