/*
DAILY TEST
ProgramID-8458
SkillRack
First Occurring Alphabet - Maximum Integer
The program must accept N pairs as the input. Each pair contains an alphabet followed by an integer. The program must print the pair which has the first occurring alphabet in alphabetical order among the given alphabets as the output. If more than one pair has the same alphabet then consider the pair which has the maximum integer among them. If more than one maximum pair occurs then print the first occurring pair.
Boundary Condition(s):
1 <= N <= 100
a <= Alphabet in each pair <= z 1 <= Integer value in each pair <= 999
Input Format:
The first line contains the value of N.
The second line contains N pairs separated by space(s).
Output Format:
The first line contains the pair based on the given conditions.
Example Input/Output 1:
Input:
7 g45 j42 n78 c43 v94 a50 d300
Output:
a50
Explanation:
The first occurring alphabet is a in alphabetical among g, j, n, c, v, a and d. So a50 is printed as the output.
Example Input/Output 2:
Input:
5 k34 k56 k23 189 k7
Output: k56
*/


import java.util.*;
public class Hello {

    public static void main(String[] args) {
		//Your Code Here
     Scanner sc = new Scanner(System.in);
     int n= sc.nextInt();
      sc.nextLine();
     String[] s=sc.nextLine().split(" ");
     //System.out.print(s[0]);
     int min=0;
     for(int i=1;i<n;i++){
        if(s[i].charAt(0)<s[min].charAt(0)){
             min=i;
         }
         else if(s[i].charAt(0)==s[min].charAt(0)){
             int a= Integer.parseInt(s[i].substring(1));
             int b = Integer.parseInt(s[min].substring(1));
             
             if(a>b){
                 min=i;
             }
         }
     }
     System.out.print(s[min]);
	}
}
