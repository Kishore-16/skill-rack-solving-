/*
DAILY TEST
ProgramID-8491
SkillRack
Uncommon Factors of X and Y
The program must accept two integers X and Y as the input. The program must print the uncommon factors of X and Y in ascending order as the output. If there is no uncommon factor of X and Y then the program must print -1 as the output.
Boundary Condition(s):
1 <= X_{r} Y <= 1000
Input Format:
The first line contains the value of X and Y separated by a space.
Output Format:
The first line contains either the uncommon factors of X and Y or -1.
Example Input/Output 1:
Input:
24 100
Output:
3 5 6 8 10 12 20 24 25 50 100
Explanation:
The factors of 24 are 1, 2, 3, 4, 6, 8, 12 and 24.
The factors of 100 are 1, 2, 4, 5, 10, 20, 25, 50 and 100.
So the uncommon factors are 3, 5, 6, 8, 10, 12, 20, 24, 25, 50 and 100.
Hence the output is 3 5 6 8 10 12 20 24 25 50 100
Example Input/Output 2:
Input:
36 36
Output:
-1
Max Execution Time Limit: 4000 millisecs
*/

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        int y = sc.nextInt();

        int max = Math.max(x, y);
        boolean found = false;

        for (int i = 1; i <= max; i++) {
            if ((x % i == 0) ^ (y % i == 0)) {         // fantastic logic and most simple when we use XOR (^) SYMBOL FOR THIS
                System.out.print(i + " ");
                found = true;
            }
        }

        if (!found) {
            System.out.print(-1);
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
    int f = sc.nextInt();
    int l = sc.nextInt(),c=0;
    for(int i=2;i<=Math.max(f,l);i++){
        if(((f%i==0) && (l%i!=0))|| ((f%i!=0)&&(l%i==0))){
            System.out.print(i+" ");
            c=1;
        }
    }
    if(c==0) System.out.print("-1");
	}
}

*/
