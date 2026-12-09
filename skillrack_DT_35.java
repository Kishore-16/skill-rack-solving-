/*
DAILY TEST
ProgramID-8416
SkillRack
Subset Largest Value
The program must accept two integer values N and T where N is divisible by T. Then the program must accept N integer values and must print the largest value in subsets of size T.
Boundary Condition(s):
1 <= N <= 10000 1 <= T <= 100
Input Format:
The first line contains the value of N and T separated by a space.
The second line contains the N values separated by a space.
Output Format:
The first line contains N/T values which are the largest values in each subset of size T.
Example Input/Output 1:
Input:
93 12347 2 100 21 33
Output:
3 7 100
Explanation:
Here T = 3 So the first subset of size 3 is 1 2 3. The largest value is 3.
The second subset is 4 7 2 and the largest value is 7.
The third subset is 100 21 33 and the smallest value is 100.
Max Execution Time Limit: 4000 millisecs
*/

import java.util.*;
public class Hello {

    public static void main(String[] args) {
		//Your Code Here
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int t=sc.nextInt();
    int max=-1;
    for(int i=0;i<n;i++){
        int a =sc.nextInt();
        if(a>max ){
        max=a;
        }
        //System.out.print(i+"-"+max+"  ");
        if((i+1)%t==0){
            System.out.print(max+" ");
            max=-1;
        }
    }
	}
}
