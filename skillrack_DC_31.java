/*
The program must accept a string S as the input. The program must count the number of occurrences of each vowel in the string S and print all the vowels along with their count as the
output. The order of vowels must be a, e, i, o and u.
Note: All the alphabets in S are only in lowercase.
Boundary Condition(s):
1 <= Length of S <= 1000
Input Format:
The first line contains the string S.
Output Format:
The first line contains the vowel a with its count separated by a space.
The second line contains the vowel e with its count separated by a space.
The third line contains the vowel i with its count separated by a space.
The fourth line contains the vowel o with its count separated by a space.
The fifth line contains the vowel u with its count separated by a space.
Example Input/Output 1:
Input:
bcdefghijklmnopqrstvwxyz
Output:
a 0
e 1
11
01
u0
Explanation:
The vowel e has occurred once.
The vowel i has occurred once.
The vowel o has occurred once.
Hence the output is
a 0
e 1
i1
01
*/

import java.util.*;
public class Hello {

    public static void main(String[] args) {
		//Your Code Here
    Scanner sc = new Scanner(System.in);
    String s = sc.nextLine();
    int a=0,e=0,i=0,o=0,u=0;
    for(int j =0;j<s.length();j++){
        char c = s.charAt(j);
      
        switch(c){
            case 'a':
                a++;
                break;
            case 'e':
                e++;
                break;
            case 'i':
                i++;
                break;
            case 'o':
                o++;
                break;
            case 'u':
                u++;
                break;
            default:
                continue;
                 
        }
        
    }
  
    System.out.printf("a %d\ne %d\ni %d\no %d\nu %d",a,e,i,o,u);
	}
}
