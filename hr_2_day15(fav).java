/*
You are required to implement a function to evaluate a binary string expression consisting of binary digits separated by operation characters. The operations are defined as follows:

A denotes AND operation B denotes OR operation C denotes XOR operation The function should compute the result of the binary expression by scanning the string from right to left, performing one operation at a time.

Input Format

The length of the string is always odd. If the input string is NULL or None (in Python), the function should return -1. Input: 0B1A1C1

Constraints

The input string will always be in the format where binary digits are separated by operations, and the length of the string is always odd. Input string length: 1 ≤ len(str) ≤ 1000

Output Format

Output: 0

Sample Input 0

0B1A1C1
Sample Output 0

0
Sample Input 1

None
Sample Output 1

-1
*/

import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        Scanner sc = new Scanner(System.in);
        if(!sc.hasNext()){
            System.out.print(-1);
           return;
        }
        String s = sc.next(); 
         if(s.equals("None")){
            System.out.print(-1);
            return;
        }
        int prev= s.charAt(s.length()-1)-'0';
        for(int i=s.length()-2;i>=0;i-=2){
            char c = s.charAt(i);
            
                switch(c){
                    case 'A':
                         prev =  s.charAt(i-1)-'0' & prev;
                         break;
                    case 'B':
                          prev =  s.charAt(i-1)-'0'  | prev;
                          break;
                    case 'C':
                          prev = prev^ s.charAt(i-1)-'0' ;
                          break;
                }
            
        }
       
       
              System.out.print(prev);
        
      
    }
}
