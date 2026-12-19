/*
DAILY TEST
ProgramID-7765
SkillRack
Remove Consecutively Repeated Words
The program must accept a string S with space as the input. The program must remove the words which are repeated consecutively and print the modified string as the output.
Boundary Condition(s):
1 <= Length of the string <= 1000
Input Format:
The first line contains the string S.
Output Format:
The first line contains the modified string.
Example Input/Output 1:
Input:
he is very very famous
Output:
he is famous
Explanation:
very is repeated two times consecutively so it is removed.
Example Input/Output 2:
Input:
the new car is the the the latest latest available model model
Output:
the new car is available
Max Execution Time Limit: 4000 millisecs
*/

import java.util.*;
public class Hello {

    public static void main(String[] args) {
		//Your Code Here
 Scanner sc = new Scanner(System.in);
 String[] s = sc.nextLine().split(" ");
 
 for(int i=0;i<s.length;i++){
     if(i<s.length-1&&s[i+1].equals(s[i])){
         continue;
         }
     if(i>0 && s[i].equals(s[i-1])){
        continue;
         
     }
    
    
         System.out.print(s[i]+" ");

 }
	}
}
