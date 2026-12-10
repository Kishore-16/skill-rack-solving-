/*
DAILY TEST
ProgramID-7969
SkillRack
Matrix - Row and Column Swap
The program must accept an integer matrix of size RxC as the input. The program must swap the first row and the last row. Then the program must swap the first column and the last column. Finally, the program must print the modified matrix as the output.
Boundary Condition(s):
2 <= R C <= 50
1 <= Matrix Element Value <= 999
Input Format:
The first line contains two integers R and C separated by a space.
The next R lines each contain C integers separated by space(s).
Output Format:
The first R lines each contains C integers the modified matrix separated by a space.
Example Input/Output 1:
Input:
55
12345
6789
10
11 12
13
14
15
16
17
18
19
20
21
22
23
24
25
Output:
25
22
23
24
21
10
7896
15
12
13
14
11
20
17
18
19
16
52341
*/

import java.util.*;
public class Hello {

    public static void main(String[] args) {
		//Your Code Here
  Scanner sc = new Scanner(System.in);
  int r=sc.nextInt();
  int c = sc.nextInt();
  int[][] a=new int[r][c];
  for(int i=0;i<r;i++){
      for(int j=0;j<c;j++){
          a[i][j]=sc.nextInt();
      }
  }
 
      for(int j=0;j<c;j++){
          a[0][j]=(a[0][j]+a[r-1][j])-(a[r-1][j]=a[0][j]);
      }
      for(int i=0;i<r;i++){
          a[i][0]=(a[i][0]+a[i][c-1])-(a[i][c-1]=a[i][0]);
      }
  for(int i=0;i<r;i++){
      for(int j=0;j<c;j++){
          System.out.print(a[i][j]+" ");
      }
      System.out.println();
  }
	}
}
