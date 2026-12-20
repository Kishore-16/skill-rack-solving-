/*
DAILY TEST
ProgramID-8482
SkillRack
First Two Larger Columns
The program must accept a matrix of size NxN as the input. The program must print two different columns in the matrix based on the following condition. The program must print the column C1 having the largest integer in the matrix then the program must print the column C2 having the largest integer in the matrix excluding the column C1.
Note: If more than one column exist with the largest integer, print the first occurring column. Also if more than one column exist with next greater integer value, print the first occurring column.
Boundary Condition(s):
2 <= N <= 100
Input Format:
The first line contains N.
The next N lines contain N integers each separated by a space.
Output Format:
The first N lines contain two integers each separated by a space.
Example Input/Output 1:
Input:
4
19
27
24
21
30
16 1
13
35 18 29 9
4 21
4
18
Output:
19 24
30 1
35 29
44
Explanation:
The largest integer in the matrix is 35 which is in the first column. So the first column is printed. The next greater value in other columns is 29 which is in the third column. So the third column is printed.
*/


/*
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        
        int[][] matrix = new int[N][N];
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }

        // Step 1: Find column C1
        int max1 = Integer.MIN_VALUE, c1 = 0;
        for (int col = 0; col < N; col++) {
            for (int row = 0; row < N; row++) {
                if (matrix[row][col] > max1) {
                    max1 = matrix[row][col];
                    c1 = col;
                }
            }
        }

        // Step 2: Find column C2 excluding C1
        int max2 = Integer.MIN_VALUE, c2 = 0;
        for (int col = 0; col < N; col++) {
            if (col == c1) continue;
            for (int row = 0; row < N; row++) {
                if (matrix[row][col] > max2) {
                    max2 = matrix[row][col];
                    c2 = col;
                }
            }
        }

        // Step 3: Print C1 and C2
        for (int row = 0; row < N; row++) {
            System.out.println(matrix[row][c1] + " " + matrix[row][c2]);
        }
    }
}


*/

// another simple method above   ---------------------------------------------------^^^^^^^^
import java.util.*;
public class Hello {

    public static void main(String[] args) {
		//Your Code Here
      Scanner sc = new Scanner(System.in);
      int n =sc.nextInt();
      int[][] a =new int[n][n];
      for(int i=0;i<n;i++){
          for(int j=0;j<n;j++){
              a[i][j]=sc.nextInt();
          }
      }
      int[] ind=new int[n];
      int k=0;
      for(int i=0;i<n;i++){
          int max =0;
          for(int j=0;j<n;j++){
              max=Math.max(max,a[j][i]);
           
              
          }
          ind[k]=max;
          k++;
        //  System.out.print(max);
      }
     int max1=0,max2=0;
     int[] pos =new int[2];
      for(int i=0;i<n;i++){
          
              if(ind[i]>max1){
                  max2=max1;
                  max1=ind[i];
                  pos[1]=pos[0];
                  pos[0]=i;
              }
              else if(ind[i]>max2 ){
                  max2=ind[i];
                  pos[1]=i;
              }
          }
      
      for(int j=0;j<n;j++){
          
    
        System.out.println(a[j][pos[0]]+" "+a[j][pos[1]]); 

      }
     // System.out.println("hi");
	}
}
