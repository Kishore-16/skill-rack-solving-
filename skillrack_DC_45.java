/*
DAILY CHALLENGE
ProgramID-8387
Skill Rack
String - YES or NO or EQUAL
The program must accept a string S (where S always contains y and n) as the input. The program must print the output based on the following conditions.
- If the count of y is greater than the count of n in the string S, print "YES".
- If the count of y is less than the count of n in the string S, print "NO".
If the count of y is equal to the count of n in the string S, print "EQUAL".
Boundary Condition(s): 1 <= Length of S <= 100
Input Format:
The first line contains the string S.
Output Format:
The first line contains YES or NO or EQUAL.
Example Input/Output 1:
Input:
Output: NO
Explanation:
The count of y in the string is 3.
The count of n in the string is 4.
So the count of y is less than the count of n.
Hence the output is NO
Example Input/Output 2:
Input:
ynynyn
Output: EQUAL
*/

import java.util.*;
public class Hello {

    public static void main(String[] args) {
		//Your Code Here
    Scanner sc = new Scanner(System.in);
    String s = sc.nextLine();
    int y=0,n=0;
    for(int i=0;i<s.length();i++){
        if(s.charAt(i)=='y')
           y++;
         else
            n++;
    }
    if(y>n){
        System.out.print("YES");
    }
    else if(n>y){
        System.out.print("NO");
    }
    else{
        System.out.print("EQUAL");
    }
	}
}
