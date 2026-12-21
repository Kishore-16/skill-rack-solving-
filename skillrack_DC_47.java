/*
DAILY CHALLENGE
ProgramID-8402
SkillRack
Swap or Remove Digits
The program must accept an integer N as the input. The program must swap the last two digits of N if N is an odd integer. Else the program must remove the last two digits. Finally, the program must print the modified N as the output.
Boundary Condition(s):
100 <= N <= 10^8
Input Format:
The first line contains N.
Output Format:
The first line contains the modified N.
Example Input/Output 1:
Input:
1245
Output:
1254
Explanation:
1245 is an odd integer so the last two digits are swapped and the output 1254 is printed.
Example Input/Output 2:
Input: 63532
Output: 635
Max Execution Time Limit: 4000 millisecs
*/


import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (sc.hasNextInt()) {
            int n = sc.nextInt();
            if (n % 2 != 0) {                                             // best version
                int last = n % 10;
                int secondLast = (n / 10) % 10;
                int result = (n / 100) * 100 + (last * 10) + secondLast;
                System.out.println(result);
            } else {
                System.out.println(n / 100);
            }
        }
        sc.close();
    }
}
/*
import java.util.*;
public class Hello {

    public static void main(String[] args) {
		//Your Code Here
    Scanner sc = new Scanner(System.in);
    String s = sc.nextLine();
    StringBuilder sb = new StringBuilder();
    if((s.charAt(s.length()-1)-'0')%2==1){
        sb.append(s.substring(0,s.length()-2));
        sb.append(new StringBuilder(s.substring(s.length()-2)).reverse());
    }
    else{
        sb.append(s.substring(0,s.length()-2));
    }
    System.out.print(sb.toString());
	}
}

*/
