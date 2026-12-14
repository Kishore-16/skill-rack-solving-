/*
DAILY CHALLENGE
ProgramID-8346
SkillRack
Count Consonants in Range
The program must accept two alphabets ch1 and ch2 as the input. The program must print the count of consonants between the given alphabets (including ch1 and ch2) as the output.
Input Format:
The first line contains ch1 and ch2 separated by a space.
Output Format:
The first line contains the count of consonants between ch1 and ch2.
Example Input/Output 1:
Input:
dj
Output:
5
Example Input/Output 2:
Input:
su
Output: 2
Max Execution Time Limit: 4000 millisecs
*/

import java.util.*;
public class Hello {

    public static void main(String[] args) {
		//Your Code Here
     Scanner sc = new Scanner(System.in);
     char c1= sc.next().charAt(0);
     char c2= sc.next().charAt(0);
     int cnt=0;
     for(int i=c1;i<=c2;i++){
         if(!("aeiou".contains(Character.toString((char)(i))))){
             cnt++;
         }
     }
     System.out.print(cnt);
	}
}
