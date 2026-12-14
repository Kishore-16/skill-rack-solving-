/*
DAILY TEST
ProgramID-8463
SkillRack
String - Middle Integer(s)
The program must accept a string S (where S contains only alphabets and digits) as the input.
The program must form integers by concatenating the consecutive digits in the string S. Then the program must print the middle integer among the formed integers as the output. If there are even number of integers in S then the program must print both integers which are present in the middle.
Note: The string S contains at least one integer.
Boundary Condition(s):
1 <= Length of S <= 100
Input Format:
The first line contains the string S.
Output Format:
The first line contains the integer(s) based on the given conditions.
Example Input/Output 1:
Input:
dj4334fguer845jfhj309ksdj
Output: 845
Explanation:
The integers formed from the string S are 4334, and 309.
Here the middle integer is 845. So it is printed as the output.
Example Input/Output 2:
Input:
445kdjh349mdjf94jf949
Output:
349 94
*/

import java.util.*;
public class Hello {

    public static void main(String[] args) {
		//Your Code Here
     Scanner sc = new Scanner(System.in);
     String s = sc.nextLine();
    int i=0;
    long x=0;
    int j=0;
    long[] a = new long[100];
    while(i<s.length()){
        if(i<s.length()){
            if(!Character.isLetter(s.charAt(i))){
                x=x*10+s.charAt(i)-'0';
            
        if(i==s.length()-1 || Character.isLetter(s.charAt(i+1))){
                a[j++]=x;
                x=0;
                //System.out.println(a[j-1]);
            }
            }
            
        }
        i++;
    }
	
	if(j%2==0){
	    j=(j/2)-1;
	    System.out.print(a[j]+" "+a[j+1]);
	}
	else{
	    j=j/2;
	    System.out.print(a[j]);
	}
}
}
