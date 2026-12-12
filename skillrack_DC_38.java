/*
DAILY CHALLENGE
ProgramID-8332
Skill Rack
Previous K Integers
The program must accept two integers N and K as the input. The program must print the integers from N - K to N as the input.
Boundary Condition(s):
1 <= K <= 1000 - 1000 <= N <= 1000
Input Format:
The first line contains N and K separated by a space.
Output Format:
The first line contains K + 1 integers separated by a space.
Example Input/Output 1:
Input: 10 3
Output: 7 8 9 10
Explanation:
The value of N - K is 10-3= 7. So the integers from 7 to 10 are printed as the output.
Example Input/Output 2:
Input:
35
Output: -2-10123
*/
import java.util.*;
public class Hello {

    public static void main(String[] args) {
		//Your Code Here
    Scanner sc = new Scanner(System.in);
    int n=sc.nextInt();
    int end=sc.nextInt();
    for(int i=n-end;i<=n;i++){
        System.out.print(i+" ");
    }
	}
}
