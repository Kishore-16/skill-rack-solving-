/*
DAILY TEST
ProgramID-7965
SkillRack
Non Repeated Alphabets at most K
The program must accept N string values and an integer K as the input. The program must print the count of string values having at most K non repeated alphabets as the output.
Note: All the alphabets in each string are in lowercase.
Boundary Condition(s):
1 <= N <= 1000
1 <= Length of each string <= 100
1 <= K <= 26
Input Format:
The first line contains the values of N and K separated by a space.
The next N lines each contain a string value.
Output Format:
The first line contains the count of string values having at most K non repeated alphabets.
Example Input/Output 1:
Input:
43
onion
radish
cabbage
yam
Output:
3
Explanation:
The string "on on" has only one non repeated alphabet.
The string has 6 non repeated alphabets.
The string" abba has 3 non repeated alphabets.
The string "has 3 non repeated alphabets.
So only 3 string values ("onion", "cabbage" and "yam") have at most 3 non repeated alphabets.
Hence the output is 3
*/

import java.util.*;
public class Hello {

    public static void main(String[] args) {
		//Your Code Here
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int scount=0;
    int k=sc.nextInt();
    for(int j=0;j<n;j++){
        String s = sc.next();
        
        int[] arr = new int[26];
        for(int i=0;i<s.length();i++){
            arr[s.charAt(i)-'a']++;
        }
        int ctr=0;
        for(int i=0;i<s.length();i++){
            if(arr[s.charAt(i)-'a']==1){
                ctr++;
                arr[s.charAt(i)-'a']=0;
            }
        }
        if(ctr<=k){
            scount++;
        }
    }
    System.out.print(scount);
	}
}
