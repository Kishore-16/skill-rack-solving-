/*
Implement a function MoveDollars(s) which accepts a string s and moves all dollar signs to the front, maintaining the relative order of the other characters in the string. If no dollar sign is found, return -1. If the string is None, return -1. Explanation: Given a string like "DSign$$", the function counts the number of dollar signs and moves them to the front. The remaining characters are concatenated in their original order.

For example:

Input: "DSign

$$DollarSign" In the case where no dollar signs are present in the string:
Input: "DollarSign" Output: -1

Input Format

A single string s which can contain alphabets and dollar signs ($).

Constraints

The string can have a length between 1 and 10^5. The string can contain uppercase and lowercase English letters and dollar signs ($). The string can be empty or None.

Output Format

Return a string where all dollar signs are moved to the front of the string while keeping the other characters in their original order. If no dollar signs are found, return -1. If the input string is None, return -1.

Sample Input 0

D$ollar$Sign$$
Sample Output 0

$$$$DollarSign
Sample Input 1

DollarSign
Sample Output 1

-1
*/

import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        Scanner sc = new Scanner(System.in);
        if(!sc.hasNextLine()){
            System.out.print("-1");
            return;
        }
        String s = sc.nextLine();
        System.out.print(movedoll(s));
        
    }
    public static String movedoll(String s ){
        String t="",h="";
        if(s==null || s.length()==0){
            return "-1";
        }
        int i=0;
       // char[] c = s.toCharArray();
        while(i<s.length()){
            char a = s.charAt(i);
           // System.out.print(a+" "+s);
            if(a!='$'){
                t+=a;
            }
            else{
                h+=a;
            }
            i++;
        }
        
        h=h+t;
       if(t.length()<s.length()){
            return h;
       }
        else{
            return "-1";
        }
    

        
        
    }
}
