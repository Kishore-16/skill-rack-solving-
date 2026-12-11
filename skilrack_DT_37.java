/*
DAILY TEST
ProgramID-8376
SkillRack
Previous Occurring Vowel/Consonant
The program must accept a string S and replace each vowel with the previous occurring vowel in S. Similarly the program must replace each consonant with the previous occurring consonant. The first occurring vowel or consonant remain unchanged.
Boundary Condition(s):
1 <= Length of S <= 1000
Input Format:
The first line contains the value of S.
Output Format:
The first line contains the modified value of S.
Example Input/Output 1:
Input:
apple
Output:
Explanation:
a is a vowel and is the first. So it remains unchanged.
p is a consonant and is the second. So it remains unchanged.
p is then repeated and is a consonant. The previous occurring consonant is p.
I is a consonant and previous occurring vowel is p.
e is a vowel and previous occurring vowel is a.
Example Input/Output 2:
Input:
manager
Output: mamanag
*/

import java.util.*;
public class Hello {

    public static void main(String[] args) {
		//Your Code Here
		Scanner sc= new Scanner(System.in);
		String s = sc.next();
		char pc=' ',pv=' ';
		String fin="";
		for(int i=0;i<s.length();i++){
		    char c = s.charAt(i);
		   
		    if(vowel(c) && pv==' '){
		        fin+=c;
		        pv=c;
	
		    }
		    else if((!vowel(c)) && pc==' '){
		      fin+=c;
		      pc=c;
		    }
		    else if(vowel(c)){
		        fin+=pv;
		        pv=c;
		    }
		    else if(!vowel(c)){
		        fin+=pc;
		        pc=c;
		    }
		    
		    /*if(pc==' '){
		        pc=c;
		    }
		    else if(pv==' '){
		        pv=c;
		    }
		    */
		    
		}
		System.out.print(fin);
 
	}
	public static boolean vowel(char c){
	    switch(c){
	           case 'a':
	           case 'A':
	           case 'e':
	           case 'E':
	           case 'i':
	           case 'I':
	           case 'o':
	           case 'O':
	           case 'u':
	           case 'U':
	               return true;
	    }
	    return false;
	}
}
