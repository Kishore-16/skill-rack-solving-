/*You have a basket containing oranges and bananas. Your task is to adjust the number of oranges and bananas based on a given amount of rupees. You need to create a function that takes three integers as arguments: o, b, and rs. Here, o is the number of oranges, b is the number of bananas, and rs is the amount of rupees you have.

To balance the number of oranges and bananas, follow these steps:

If the number of oranges (o) exceeds the number of bananas (b), calculate the difference (o - b). Use this difference to determine how many bananas you need to buy at a rate of Rs 1 per banana. Subtract the total cost from your rupees.

If the number of oranges (o) is less than the number of bananas (b), calculate the difference (b - o). This difference represents how many bananas you need to sell at a rate of Rs 1 per banana. Add the total earnings from selling to your rupees.

Return the remaining rupees after adjusting the number of fruits.

Input Format

a : 8 m : 4 rs : 6

Constraints

o > = 0, b > = 0 and rs > = 0 rs > = (o - b)

Output Format

2

Sample Input 0

8
7
5
Sample Output 0

4
Sample Input 1

2
10
4
Sample Output 1

12*/

import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.util.regex.*;

public class Solution {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        
        Scanner sc = new Scanner(System.in);
        int o=sc.nextInt();
        int b=sc.nextInt();
        int rs=sc.nextInt();
        rs+=(o>b)?(o-b)*-1:(b-o);        
        System.out.print(rs);
        
    }
}
