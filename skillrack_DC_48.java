/*
DAILY CHALLENGE
ProgramID-8405
SkillRack
Swap Alternate Integers
The program must accept N integers as the input. The program must swap the first and third integer then the program must swap fourth and sixth integer and so on. Finally, the program must print those N integers as the output.
Note: N is always divisible by 3.
Boundary Condition(s):
3 <= N <= 999
Input Format:
The first line contains the integer N.
The second line contains N integers separated by space.
Output Format:
The first line contains N integers separated by space.
Example Input/Output 1:
Input:
6 123456
Output: 321654
Explanation:
The first integer is 1 and the third integer is 3 which are swapped to get 3 2 1.
The fourth integer is 4 and the sixth integer is 6 which are swapped to get 6 5 4.
Example Input/Output 2:
Input:
9 47 87 9 6 12 44 5 7
Output:
87 7 4 12 6 9 7 5 44
*/

import java.util.*;
public class Hello {

    public static void main(String[] args) {
		//Your Code Here
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int[] a = new int[n];
    for(int i =0;i<n;i++){
        a[i]=sc.nextInt();
    }
    for(int i=0;i+2<n;i=i+3){
        a[i]=(a[i]+a[i+2])-(a[i+2]=a[i]);
    }
    for(int i=0;i<n;i++){
        System.out.print(a[i]+" ");
    }
	}
}
