/*
DAILY TEST
ProgramID-8517
SkillRack
Drake Consonant String
Drake has a string S consisting of lower case alphabets. He wants to write a program which will traverse each alphabet in the string S and print the number of consonants from that specific position till the end of the string S.
Boundary Condition(s):
1 <= Length of S <= 10 ^ 5
Input Format:
The first line contains S.
Output Format:
The first line contains N integer values (separated by a space) representing the consonants count.
Example Input/Output 1:
Input:
telegraph
Output:
655443221
Explanation:
from t to h 6 consonants.
from the first e to h - 5 consonants.
from I to h 5 consonants.
from the second e to h - 4 consonants.
from g to h - 4 consonants.
from r to h 3 consonants.
from a to h 2 consonants.
from p to h-2 consonants.
from h to h 1 consonant.
Max Execution Time Limit: 4000 millisecs
*/

import java.util.*;
public class Hello {

    public static void main(String[] args) {
		//Your Code Here
    Scanner sc = new Scanner(System.in);
    String s = sc.next();
    List<Integer> l = new ArrayList<>();
    int ctr=0;
    for(int i=s.length()-1;i>=0;i--){
        char c = s.charAt(i);
        if(!(c=='a' || c=='e' || c=='i' || c=='o' || c=='u')){
            ctr++;
        }
        l.add(ctr);
    }
    Collections.reverse(l);
    for(int i : l){
        System.out.print(i+" ");
    }
   // System.out.print(new String(Collections.reverse(l)) );
	}
}
