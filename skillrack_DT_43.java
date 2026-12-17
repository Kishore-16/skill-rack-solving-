/*
DAILY TEST
ProgramID-8466
SkillRack
Factors of Factors of N
The program must accept an integer N as the input. The program must find the factors of N and sort them in ascending order. Then the program must print the factors of all the factors of N in ascending order as the output.
Boundary Condition(s):
1 <= N <= 10 ^ 9
Input Format:
The first line contains the value of N.
Output Format:
The lines each contain the integers separated by a space.
Example Input/Output 1:
Input:
24
Output:
1
12
13
124
1236
1248
1 2 3 4 6 12
123468 12 24
Explanation:
The factors of 24 are 1, 2, 3, 4, 6, 8, 12 and 24.
So the factors of all the factors of 24 are printed as the output.
*/


import java.util.*;
public class Hello {

    public static void main(String[] args) {
		//Your Code Here
     Scanner sc = new Scanner(System.in);
     int n= sc.nextInt();
     int i=1,sum=0;
     while(i<=n){
        if(n%i==0){
            int j=1;
            while(j<=i){
                if(i%j==0){
                    System.out.print(j+" ");
                }
                j++;
            }
             System.out.println();
        }
        i++;
         
     }
	}
}
