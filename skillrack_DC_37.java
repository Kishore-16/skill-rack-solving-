/*

DAILY CHALLENGE
ProgramID-8333
SkillRack
Remove every 2nd Integer
The program must accept an integer N as the input. The program must remove every 2nd integer and print the remaining integers as the output.
Boundary Condition(s):
1 <= N <= 1000
1 <= Each integer value <= 10^8
Input Format:
The first line contains N.
The second line contains N integers separated by a space.
Output Format:
The first line contains integers separated by a space.
Example Input/Output 1:
Input:
6 41 69 73 43 5 3
Output:
41 73 5
Explanation:
The 2nd, 4th and 6th integers are removed and the remaining integers are printed as the output.
Example Input/Output 2:
Input:
7 71 21 67 53 57 97 11
Output:
71 67 57 11
*/

import java.util.*;
public class Hello {

    public static void main(String[] args) {
		//Your Code Here
    Scanner sc = new Scanner(System.in);
    int n =sc.nextInt();
    int[] a = new int[n];
    for(int i=0;i<n;i++){
        a[i]=sc.nextInt();
    }
    int k=0;
    for( int i=0;i<n;i++){
        if(i%2==0){
            a[k++]=a[i];
        }
    }
    int j=k;
    while(k<n){
        a[k++]=0;
    }
    for( int i=0;i<j;i++){
        System.out.print(a[i]+" ");
	}
}
}
