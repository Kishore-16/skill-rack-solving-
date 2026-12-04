/*
DAILY TEST
ProgramID-6018
SkillRack
Tenth Odd Even Digits Sum Max
The program must accept a list of integers (whose count is less than 100) as the input. The program must calculate the sum of odd digits in the tenth digit position as X. The program must calculate the sum of even digits in the tenth digit position as Y. Then the program must print the maximum value between X and Y.
Boundary Condition(s):
10 <= Value of each integer <= 999
Input Format:
The first line contains the list of numbers separated by space(s).
Output Format:
The first line contains the maximum value between X and Y.
Example Input/Format 1:
Input: 10 20 30 40 50
Output: 9
Explanation:
Sum of odd digits in the tenth digit position is 9 (1 + 3 + 5 = 9)
Sum of even digits in the in the tenth digit position is 6 (2+4=6). 9 > 6. So, 9 is printed as the output.
Example Input/Output 2:
Input: 100 120 240 360
output: 12
Max Execution Time Limit: 5000 millisecs
*/

import java.util.*;
public class Hello {

    public static void main(String[] args) {
		//Your Code Here
      Scanner sc = new Scanner(System.in);
     // int n = sc.nextInt();
      int so=0,se=0;
      
      while(sc.hasNextInt()){
          int a=sc.nextInt();
         
          int dig = (a/10)%10;
          if(dig%2==1){
              so=so+dig;
          }
          else{
              se=se+dig;
          }
         
      }
      
          System.out.print(se>so? se :so);
   
	}
}
