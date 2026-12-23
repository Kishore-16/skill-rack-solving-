/*
Input: A single character (R, Y, or G) Output:

R → "Stop"

Y → "Ready"

G → "Go"

Any other input → "Invalid Signal"

Input Format

B

Constraints

NA

Output Format

Invalid Signal

Sample Input 0

Y
Sample Output 0

Ready
*/


import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        Scanner sc = new Scanner(System.in);
        char c = sc.next().charAt(0);
        switch(c){
            case 'R':
               System.out.print("Stop");
               break;
            case 'Y':
               System.out.print("Ready");
              break;
            case 'G':
               System.out.print("Go");
               break;
            default:
              System.out.print("Invalid Signal");
        }
    }
}
