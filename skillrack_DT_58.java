/*
DAILY TEST
ProgramID-7788
SkillRack
Sequence Number
The program must accept a string S as the input. The program must print the sequence number for the string S as the output. The sequence numbers are 1 (a), 2 (b), 3 (c), 4 (d), .... 26 (z), 27 (aa), 28 (ab), 29 (ac), ... and so on.
Note: All the alphabets in S are only in lower case.
Boundary Condition(s):
1 <= Length of S <= 12
Input Format:
The first line contains the string S.
Output Format:
The first line contains the sequence number for the string S.
Example Input/Output 1:
Input:
ac
Output:
29
Example Input/Output 2:
Input:
all
Output:
1000
Max Execution Time Limit: 4000 millisecs
*/

import java.util.*;
public class Hello {

    public static void main(String[] args) {
		//Your Code Here
    Scanner sc = new Scanner(System.in);
    String s =sc.next();
    long sum=0;
    for(int i=0;i<s.length();i++){
        sum= (sum*26)+(s.charAt(i)-'a'+1);
    }
    System.out.print(sum);
	}
}
