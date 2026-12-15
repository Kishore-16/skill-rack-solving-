/*
DAILY CHALLENGE
ProgramID-7599
SkillRack
Reverse Last X Integers
The program must accept N integers and an integer X as the input. The program must print the last X integers (among N integers) in reverse order as the output.
Boundary Condition(s):
1 <= N <= 1000 1 <= X <= N
Input Format:
The first line contains the values of N and X separated by a space.
The second line contains N integers separated by space(s).
Output Format:
The first line contains the last X integers in reverse order separated by space.
Example Input/Output 1:
Input:
74 20 84 64 19 63 26 99
Output: 99 26 63 19
Explanation:
The last 4 integers are 19, 63, 26 and 99.
The last 4 integers in reverse order are 99, 26, 63 and 19.
Hence the output is 99 26 63 19
Example Input/Output 2:
Input: 10 10 1234567 8 9 10
Output:
10 9 8 7 6 5 4321
*/

import java.util.*;
public class Hello {

    public static void main(String[] args) {
		//Your Code Here
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int x= sc.nextInt();
    int[] a = new int[n];
    for(int i=0;i<n;i++){
        a[i]=sc.nextInt();
    }
    for(int i=n-1;i>=n-x;i--){
        System.out.print(a[i]+" ");
    }
	}
}
