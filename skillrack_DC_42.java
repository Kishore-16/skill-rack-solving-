/*
DAILY CHALLENGE
ProgramID-8350
Skill Rack
Print Formatted Integer
The program must accept an integer N of exactly nine digits as the input. The program must print the given integer in the format of (ddd) ddd ddd as the output.
Input Format:
The first line contains N.
Output Format:
The first line contains the formatted value of N.
Example Input/Output 1:
Input:
142547878
Output: (142) 547 878
Explanation:
The given integer 142547878 is formatted as (142) 547 878
Example Input/Output 2:
Input:
154735914
Output: (154) 735 914
Max Execution Time Limit: 4000 millisecs
*/

import java.util.*;
public class Hello {

    public static void main(String[] args) {
		//Your Code Here
     Scanner sc = new Scanner(System.in);
     String s = sc.nextLine();
     for(int i=0;i<s.length();i++){
         char c = s.charAt(i);
         if(i==0){
             System.out.print("("+c);
         }
         else if(i==2){
             System.out.print(c+")");
         }
         else if(i%3==0){
             System.out.print(" "+c);
         }
         else{
             System.out.print(c);
         }
         
     }
	}
}
