/*
Remove Repeated K Characters
The program must accept a string S and an integer K as the input. The program must remove every K characters which are repeated consecutively. Then the program must print the modified S as the output.
Boundary Condition(s):
2 <= Length of the String S <= 1000 2 <= K <= Length of the String
Input Format:
The first line contains S and K separated by a space.
Output Format:
The first line contains the modified S.
Example Input/Output 1:
Input:
mrtqqqq 2
Output: rt
Explanation:
The K value is 2.
The first two characters of rrrrrtqqqq are consecutively repeated so they are removed. The string becomes rrrtqqqq.
The first two characters of rrrtqqqq are consecutively repeated so they are removed. The string becomes rtqq99-
The third and fourth characters of rtqqqq are consecutively repeated so they are removed. The string becomes rtqq
The third and fourth characters of rtqq are consecutively repeated so they are removed. The string becomes rt.
So the output is rt.
Example Input/Output 2:
Input:
cooltemmmmmmmper 3
Output: cooltemper
*/

import java.util.*;
public class Hello {

    public static void main(String[] args) {
		//Your Code Here
    Scanner sc = new Scanner(System.in);
    char[] s = sc.next().toCharArray();
    int k = sc.nextInt(),i=0,c=0;
   // StringBuilder sb = new StringBuilder();
    char[] stk = new char[s.length];
    int[] cnt = new int[s.length];
    int top=-1;
    for( i=0;i<s.length;i++){
        
            if(top==-1||stk[top]!=s[i]){
                stk[++top]=s[i];
                cnt[top]=1;
                
            }
            else{
                cnt[top]++;
                }
            if(cnt[top]==k){
                top--;
                
            }
        
        
    }
    for(i=0;i<=top;i++){
        for(int j=0;j<cnt[i];j++)
        System.out.print(stk[i]);
    }
  //  System.out.print(" kishore");
	}
}
