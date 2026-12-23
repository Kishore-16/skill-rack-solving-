/*
Bring O's to Left or Right
The program must accept an integer matrix of size RxC which contains only 0's and 1's as the input. For the odd rows, the program must bring all the O's to the left side of the matrix. For the even rows, the program must bring all the 1's to the right side of the matrix. Finally, the program must print the modified matrix as the output.
Boundary Condition(s): 1 <= R, C <= 50
Input Format:
The first line contains the values of R and C separated by a space.
The next R lines each contain C integers separated by space(s).
Output Format:
The first R lines each contain C integers of the modified matrix separated by a space.
Example Input/Output 1:
Input:
44
0110
1101
0010
1001
Output:
0011
1110
0001
1100
Explanation:
All the O's in the odd rows (1st and 3rd) are moved to the left side.
All the 0's in the even rows (2nd and 14th) 4t are moved to the right side.
Hence the output is
0011
1110
0001
1100
*/

import java.util.*;
public class Hello {

    public static void main(String[] args) {
		//Your Code Here
  Scanner sc = new Scanner(System.in);
  int r=sc.nextInt();
  int c=sc.nextInt();
  int[][] a = new int[r][c];
  for(int i=0;i<r;i++){
      for(int j=0;j<c;j++){
          a[i][j]=sc.nextInt();
      }
  }
  for(int i=0;i<r;i++){
      if(i%2==0){
          int lft=0,rgt=c-1;
          while(lft<rgt){
              if(a[i][lft]==0){
                  lft++;
              }
               else if(a[i][rgt]==1){
                   rgt--;
               }
         else{
     a[i][lft]=(a[i][rgt]+a[i][lft])-(a[i][rgt]=a[i][lft]);
              lft++;
              rgt--;
             
         }
          }
      }
      else{
          int lft=0,rgt=c-1;
          while(lft<rgt){
              if(a[i][lft]==1){
                  lft++;
              }
              else if(a[i][rgt]==0){
                  rgt--;
              }
              else{
                  a[i][lft]=(a[i][rgt]+a[i][lft])-(a[i][rgt]=a[i][lft]);
                  lft++;
                  rgt--;
              }
          }
      }
  }
  for(int i=0;i<r;i++){
      for(int j=0;j<c;j++){
          System.out.print(a[i][j]+" ");
      }
      System.out.println();
  }
	}
}
