/*
Compare words in Two String Values
Two string values with space (S1 and S2) are passed as the input to the program. The program must compare words in S1 with words in S2 at the same positions and print the words having the larger length as the output. If two words have the same length then the program must print the word in S1. If the number of words is not equal in both the string values, then the remaining words in the string must be printed as it is as they cannot be compared.
Boundary Condition(s):
1 <= Length of S1 and S * 2 <= 1000
Input Format:
The first line contains S1.
The second line contains S2.
Output Format:
The first line contains words separated by a space.
Example Input/Output 1:
Input:
He is helping me to study
The data is valid
Output:
The data helping valid to study
Explanation:
On comparing He and The, The has larger length so The is printed.
On comparing is and data, data has the larger length so data is printed.
On comparing helping and is, helping has the larger length so helping is printed.
On comparing me and valid, valid has the larger length so valid is printed.
The remaining two words (to and study) are printed as it is as there is no word to compare.
Example Input/Output 2:
Input:
Please get me a coffee
he is so strange
Output:
Please get me strange coffee
*/

import java.util.*;
public class Hello {

    public static void main(String[] args) {
		//Your Code Here
   Scanner sc = new Scanner(System.in);
   String[] s1= sc.nextLine().split(" ");
   String[] s2 = sc.nextLine().split(" ");
   String max = "";
   StringBuilder sb = new StringBuilder(); 
   int i;
   for( i=0;i<Math.min(s1.length,s2.length);i++){
       if(s1[i].length()>=s2[i].length()){
           sb.append(s1[i]);
       }
       else{
           sb.append(s2[i]);
       }
       sb.append(" ");
   }
   while(i<s1.length){
       sb.append(s1[i]+" ");
       i++;
   }
   while(i<s2.length){
       sb.append(s2[i]+" ");
       i++;
   }
   System.out.print(sb);
	}
}
