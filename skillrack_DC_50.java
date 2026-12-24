/*
DAILY CHALLENGE
ProgramID-8010
Skill Rack
Xth Character - First and Last
The program must accept a string S and an integer X as the input. The program must print the Xth character from the first and then print the Xth character from the last in the string S as the output.
Boundary Condition(s):
1 <= Length of S <= 100
1 <= X <= Length of S
Input Format:
The first line contains the string S.
The second line contains the integer X.
Output Format:
The first line contains two characters.
Example Input/Output 1:
Input:
watermelon 3
Output:
tl
Example Input/Output 2:
Input:
umbrella 6
Output: Ib
Max Execution Time Limit: 4000 millisecs
*/


import java.util.*;
public class Hello {

    public static void main(String[] args) {
		//Your Code Here
    Scanner sc = new Scanner(System.in);
    String s = sc.nextLine();
    int n = sc.nextInt();
    System.out.print(s.charAt(n-1)+""+s.charAt(s.length()-n));
	}
}
