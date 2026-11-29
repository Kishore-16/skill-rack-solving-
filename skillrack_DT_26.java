/*
DAILY TEST
ProgramID-8431
Skill Rack
Remove Prime Digits - Sum
The program must accept two integers X and Y as the input. The program must remove the prime digits (2, 3, 5 and 7) from X and Y. Then the program must print the sum of X and Y as the output. If all the digits in an integer are removed then consider it as 0.
Boundary Condition(s):
1 <= X, Y <= 10 ^ 9
Input Format:
The first line contains the values of X and Y separated by a space.
Output Format:
The first line contains the sum of the modified values of X and Y.
Example Input/Output 1:
Input: 2159 4934
Output: 513
Explanation:
After removing the prime digits in 19, the integer X becomes 19.
After removing the prime digits in 49 4, the integer Y becomes 494.
So the sum of 19 and 494 is 513.
Example Input/Output 2:
Input: 2303 5010
Output: 10
Max Execution Time Limit: 4000 millisecs
*/

import java.util.*;
public class Hello {
    public static boolean prime(int n ){
        if(n<2) return false;
        for(int i =2;i<=Math.sqrt(n);i++){
            if(n%i==0 ){
                return false;
            }
        }
        return true;
    }   
    public static void main(String[] args) {
		//Your Code Here
   Scanner sc = new Scanner(System.in);
   String s1=sc.next();
   String s2 = sc.next();
   String a="",b="";
   for(int i =0;i<s1.length();i++){
       if(!prime(Integer.parseInt(String.valueOf(s1.charAt(i))))){
           a+=s1.charAt(i);
       }
   }
   for(int i=0 ;i<s2.length();i++){
       if(!prime(Integer.parseInt(String.valueOf(s2.charAt(i))))){
           b+=s2.charAt(i);
       }
   }
   int x = a.isEmpty() ? 0 : Integer.parseInt(a);
   int y = b.isEmpty() ? 0 : Integer.parseInt(b);
   System.out.print(x+y);
	}
}
