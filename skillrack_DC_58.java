/*
DAILY CHALLENGE
ProgramID-8449
SkillRack
Remove Middle Digits
An integer N is passed as the input to the program. The program must remove the digits between the first and last digit of N. Then the program must print the modified N as the output.
Boundary Condition(s):
100 <= N <=10^ ^9
Input Format:
The first line contains N.
Output Format:
The first line contains the modified N.
Example Input/Output 1:
Input:
4785
Output: 45
Explanation:
The digits between the first and last digit are 7 and 8.
Which are removed and printed as 45.
Example Input/Output 2:
Input:
543158
Output: 58
Max Execution Time Limit: 4000 millisecs
*/

import java.util.*;
public class Hello {

    public static void main(String[] args) {
		//Your Code Here
		Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int s= n%10;
    while(n>9){
        n=n/10;
    }
    s=s+(n*10);
    System.out.print(s);
	}
}
