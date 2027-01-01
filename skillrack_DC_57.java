/*
DAILY CHALLENGE
ProgramID-8440
SkillRack
Missing Keys
Some of the keys in a keyboard which supports only lowercase alphabets were not working. Mr. XYZ presses all the keys in the keyboard one by one in random order. The program must accept a string S representing the keys typed as the input. Then the program must print the keys which are not working in alphabetical order as the output.
Boundary Condition(s):
1 <= Length of String S <= 25
Input Format:
The first line contains the string S.
Output Format:
The first line contains alphabets without any space.
Example Input/Output 1:
Input:
abcdefghijlmnopqrtuvwxyz
Output:
ks
Explanation:
The alphabets k and s are missing in the given string abcdefghijlmnopqrtuvwxyz so those keys are not working.
Example Input/Output 2:
Input:
zfrsydigxhlounpkewaj
Output: abcmtv
Max Execution Time Limit: 4000 millisecs
*/


import java.util.*;
public class Hello {

    public static void main(String[] args) {
		//Your Code Here
    Scanner sc = new Scanner(System.in);
    int[] a = new int[26];
    String s = sc.next();
    for( int i=0;i<s.length();i++){
        a[s.charAt(i)-'a']++;
    }
    for(int i=0;i<26;i++){
        if(a[i]==0){
            System.out.print((char)('a'+i));
        }
    }
	}
}
