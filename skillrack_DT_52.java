/*
DAILY TEST
ProgramID-8499
SkillRack
Maximum Sum - Two Digit Integers
The program must accept an integer N as the input. The program must print the maximum possible sum S obtained by adding the two digit integers formed from the digits of N as the output. If the number of digits is odd, then one digit must be excluded from the sum as it is not possible to form two digit integer.
Boundary Condition(s): 10 <= N <=10^ ^9
Input Format:
The first line contains the value of N.
Output Format:
The first line contains the value of S.
Example Input/Output 1:
Input: 1452
Output: 93
Explanation:
Here the formed two digit integers are 51 and 42. So their sum is 93.
Example Input/Output 2:
Input: 87224
Output: 156
Max Execution Time Limit: 2000 millisecs
*/

import java.util.*;
public class Hello {

    public static void main(String[] args) {
		//Your Code Here
    Scanner sc = new Scanner(System.in);
    //StringBuilder n = new StringBuilder(sc.next());
    char[] c =sc.next().toCharArray(); 
    Arrays.sort(c);
    int sum=0,n=c.length;
    int strt=n%2,k=n/2;
    for(int i =0;i<k;i++){
        sum+=(c[n-k+i]-'0')*10 + (c[strt+i]-'0');
    }
//     if(c.length<4){
//         sum=(c[c.length-1]-'0')*10+(c[c.length-2]-'0');
//     }
//     else
//     {
//     sum=((c[c.length-1]-'0') + (c[c.length-2]-'0'))*10;
// 	sum+=(c[c.length-3]-'0') +(c[c.length-4]-'0');
//     }
	System.out.print(sum);
    }
}
