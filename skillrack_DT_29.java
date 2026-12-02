/*
DAILY TEST
ProgramID-8436
SkillRack
Replace Odd by Even Digits
The program must accept an integer N as the input. The program must replace the odd digits by even digits and replace the even digits by odd digits in the given order. Then the program must print the modified N as the output.
Note: The number of odd digits will be equal to the number of even digits.
Boundary Condition(s): 1 <= N <= 10 ^ 9
Input Format:
The first line contains N.
Output Format:
The first line contains the modified N.
Example Input/Output 1:
Input: 534632
Output: 465323
Explanation:
The odd digits 5 3 and 3 are replaced by the even digits 4 6 and 2. Also, the even digits 4 6 and 2 replaced by the odd digits 5 3 and 3. So 465323 is printed as the output.
Example Input/Output 2:
Input: 2327
Output: 3272
Max Execution Time Limit: 4000 millisecs
*/

import java.util.*;
public class Hello {

    public static void main(String[] args) {
		//Your Code Here
     Scanner sc = new Scanner(System.in);
     String s = sc.nextLine();
     char[] c= s.toCharArray();
   //  System.out.print(c);
     int[] o=new int[s.length()],e= new int[s.length()];
     int ei=0,oi=0;
     for( int i=0; i<s.length();i++){
         if((c[i]-'0')%2==0 ){
             e[ei++]=i;
         }else if((c[i]-'0')%2==1){
             o[oi++]=i;
         }
     }
         for(int i =0;i<oi;i++){
             char t = c[e[i]];
             c[e[i]]=c[o[i]];
             c[o[i]]=t;
             
         }
     
     System.out.print(new String(c));
	}
}
