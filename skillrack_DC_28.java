/*
DAILY CHALLENGE
ProgramID-8049
Skill Rack
Print from X to Y - Increment by 0.1
The program must accept two float values X and Y as the input. The program must print the values from X to Y where the values must be incremented by 0.1.
Boundary Conditions:
0 <= X Y <= 100
Input Format:
The first line contains X and Y separated by a space.
Output Format:
The first line contains the values separated by a space.
Example Input/Output 1:
Input:
3.2 3.8
Output:
3.2 3.3 3.4 3.5 3.6 3.7 3.8
Example Input/Output 2:
Input:
9.4 10.2
Output:
9.4 9.5 9.6 9.7 9.8 9.9 10.0 10.1 10.2
Max Execution Time Limit: 4000 millisecs
*/
import java.util.*;
public class Hello {

    public static void main(String[] args) {
		//Your Code Here
     Scanner sc = new Scanner(System.in);
     int a = (int) (10*sc.nextDouble());
     int b = (int) (10*sc.nextDouble());
    // int
     while(a<=b){
         System.out.printf("%.1f ",(double)a/10);
      //   System.out.print(a+0.100000);
         a+=1;
     }
     //System.out.printf("%.1f",a);
	}
}
