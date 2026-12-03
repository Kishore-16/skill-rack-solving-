/*
To do post-winning commentary for the game-winning match, Stephen wants to analyse how many centuries and half-centuries were secured by the team “CircMadness”.

image Include a module for identifying the number of centuries and half-centuries secured by the team “CircMadness”.

Input Format

In the first line, read a positive integer that represents the number of players done batting.

In the second line, read the positive integers which represent the runs scored by the above players.

Constraints

1 <= size <= 10^3

0 <= arr[i] <= 10^3

Output Format

Display the number of centuries and half-centuries in “CircMadness” scoring.

Sample Input 0

11
0 10 25 105 74 49 67 150 1 0 0
Sample Output 0

Centuries : 2
Half Centuries : 2
Explanation 0

Centuries: 105 and 150 are greater than or equal to 100. Count = 2.

Half Centuries: 74 and 67 are greater than or equal to 50 but less than 100. Count = 2.

Sample Input 1

6
10 20 30 40 45 0
Sample Output 1

Centuries : 0
Half Centuries : 0
Explanation 1

No score is greater than or equal to 100.

No score is greater than or equal to 50 and less than 100.
*/

import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a= new int[n];
        int h=0,c=0;
        for(int i=0;i<n;i++){
            a[i]=sc.nextInt();
            if(a[i]>=100){
                c++;
            }else if(a[i]>=50){
                h++;
            }
        }
        System.out.print("Centuries : "+c+"\nHalf Centuries : "+h);
    }
}
