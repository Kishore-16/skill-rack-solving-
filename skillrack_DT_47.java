/*
DAILY TEST
ProgramID-8484
SkillRack
Inplace Sort Odd Digits
The program must accept an integer N as the input. The program must sort the odd digits of N in their positions in ascending order. Then the program must print the modified value of N as the output.
Boundary Condition(s):
1 <= N <= 10 ^ 18
Input Format:
The first line contains the value of N.
Output Format:
The first line contains the modified value of N.
Example Input/Output 1:
Input:
385613
Output: 183635
Explanation:
The odd digits in 86 are 3, 5, 1 and 3.
After sorting the odd digits in their positions in ascending order, the value becomes 8 6
Example Input/Output 2:
Input:
971500973311
Output:
111300357799
Max Execution Time Limit: 4000 millisecs

*/


import java.util.*;

public class Hello {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String[] s = sc.nextLine().split("");

        int l = s.length;
        int[] h = new int[10];

        // Count odd digits
        for (int i = 0; i < l; i++) {
            int d = Integer.parseInt(s[i]);                      // best version in line 62

            if (d % 2 == 1) {
                h[d]++;
            }
        }

        StringBuilder sb = new StringBuilder();
        int k = 1;

        for (int i = 0; i < l; i++) {

            int d = Integer.parseInt(s[i]);

            if (d % 2 == 0) {
                sb.append(d);
            } 
            else {
                while (h[k] == 0) {
                    k += 2;                    // checks the freq of the odd numbers alone for sorting
                }

                sb.append(k);
                h[k]--;
            }
        }

        System.out.print(sb);
    }
}

/*
import java.util.*;
public class Hello {

    public static void main(String[] args) {
		//Your Code Here
    Scanner sc = new Scanner(System.in);
    String[] s = sc.nextLine().split("");
    int l= s.length;
    int[] h= new int[10];
    int k=0;
    for(int i=0;i<l;i++){
        if(Integer.parseInt(s[i])%2==1){
            h[Integer.parseInt(s[i])]++;
        }
    }
    StringBuilder sb = new StringBuilder();
   for(int i=0;i<l;i++){
       if(Integer.parseInt(s[i])%2==0){
           sb.append(s[i]);
       }
       else{
           while(h[k]<1){
               k++;
           }
           sb.append(k);
           h[k]--;
       }
   }
   System.out.print(sb.toString());
	}
}
*/
