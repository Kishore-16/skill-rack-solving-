/*
DAILY CHALLENGE
ProgramID-8430
SkillRack
Zero Sum Columns
The program must accept an NxN matrix as the input. The program must print yes if the sum of each column in the matrix is equal to 0. Else the program must print no as the output.
Boundary Condition(s):
1 <= N <= 100
Input Format:
The first line contains N.
The next N lines contain N integers each separated by space.
Output Format:
The first line contains yes or no.
Example Input/Output 1:
Input:
3
10-17
-1-8 1
-99-8
Output:
yes
Explanation:
The sum of elements in the first column is 10 + (- 1) + (- 9) = 0
The sum of elements in the second column is (- 1) + (- 8) + 9 = 0
The sum of elements in the third column is 7 + 1 + (- 8) = 0
Example Input/Output 2:
Input:
5
10-3-73
52-7-6-4
8-10-6-39
-10-5-93-10
-4 12 25 13 2
*/

import java.util.*;
public class Hello {

    public static void main(String[] args) {
		//Your Code Here
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int sum=0;
    int[][] a = new int[n][n];
    for(int i=0;i<n;i++){
        for(int j=0;j<n;j++){
            a[i][j]=sc.nextInt();
        }
    }
    boolean f= false;
    for(int i=0;i<n;i++ ){
        sum=0;
        
       for(int j=0;j<n;j++){
          sum+= a[j][i];
         // System.out.println(sum);
       }
       if(sum==0){
           f=true;
       }
       else{
           f=false;
           break;
       }
    }
    if(f){
        System.out.print("yes");
    }
    else{
        System.out.print("no");
    }
	}
}
