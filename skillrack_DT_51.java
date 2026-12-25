/*
DAILY TEST
ProgramID-8503
SkillRack
Remove Alphabets at Consonants Position
A string S is passed as the input to the program. The program must reverse the string S and then remove all the characters present at the positions of consonants in the given string (before reversing) as the output.
Note:
There will be at least one vowel in S.
Boundary Condition(s):
1 <= Length of S <= 1000
Input Format:
The first line contains S.
Output Format:
The first line contains the modified string.
Example Input/Output 1:
Input: baggage
Output: ggb
Explanation:
The string baggage is reversed to get egaggab.
The positions of consonants in the orignal string are 1, 3, 4 and 6.
The alphabets at these positions are removed in egaggab to get ggb.
Example Input/Output 2:
Input: transformer
Output: msr
Max Execution Time Limit: 4000 millisecs
*/

import java.util.*;
public class Hello {

    public static void main(String[] args) {
		//Your Code Here
   Scanner sc = new Scanner(System.in);
   String s = sc.nextLine();
   int k=s.length()-1;
   StringBuilder  sb = new StringBuilder();
   for(int i=0;i<s.length();i++){
       if("aeiou".contains(Character.toString(s.charAt(i)))){
           sb.append(s.charAt(k-i));
       }
   }
   System.out.print(sb.toString());
	}
}
