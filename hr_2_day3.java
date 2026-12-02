/*
In a magical kingdom, a young wizard named Arin discovers an ancient dragon that stores its magical energy in the form of numbers.

The dragon reveals that its energy follows a mysterious pattern called the Tribonacci Sequence.

According to the dragon, the first three energy values are 0, 1, and 1. Every new energy value is obtained by adding the previous three energy values.

For example:

The first energy value is 0.
The second energy value is 1.
The third energy value is 1.
The fourth energy value is 0 + 1 + 1 = 2.
The fifth energy value is 1 + 1 + 2 = 4.
The magical energy sequence becomes:

0, 1, 1, 2, 4, 7, 13, 24, 44, 81, ...

The dragon challenges Arin to discover the energy pattern for a given number of days.

Your task is to help Arin write a program that accepts an integer N, representing the number of days, and generates the first N magical energy values using the Tribonacci sequence.

Input Format

A single integer N representing the number of magical energy values to be generated.

Constraints

1≤N≤30

Output Format

Print the first N terms of the Tribonacci sequence separated by spaces.

Sample Input 0

7
Sample Output 0

0 1 1 2 4 7 13
Explanation 0

The given input is N = 7.

The first three terms are:

T1 = 0
T2 = 1
T3 = 1
Each subsequent term is calculated by adding the previous three terms.

T4 = 0 + 1 + 1 = 2
T5 = 1 + 1 + 2 = 4
T6 = 1 + 2 + 4 = 7
T7 = 2 + 4 + 7 = 13
Therefore, the first 7 terms are:

0 1 1 2 4 7 13

Sample Input 1

10
Sample Output 1

0 1 1 2 4 7 13 24 44 81
Explanation 1

The given input is N = 10.

The first three terms are 0, 1, and 1.

The remaining terms are calculated as follows:

T4 = 0 + 1 + 1 = 2
T5 = 1 + 1 + 2 = 4
T6 = 1 + 2 + 4 = 7
T7 = 2 + 4 + 7 = 13
T8 = 4 + 7 + 13 = 24
T9 = 7 + 13 + 24 = 44
T10 = 13 + 24 + 44 = 81
Therefore, the first 10 terms are:

0 1 1 2 4 7 13 24 44 81
*/
import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int t1=0,t2=1,t3=1,sum;
        if(n==1){
            System.out.print(t1);
        }
        else if(n==2){
            System.out.print(t1+" "+t2+" ");
        }
        else{
        System.out.print(t1+" "+t2+" "+t3+" ");
        for(int i =4;i<=n;i++){
            sum=t1+t2+t3;
            System.out.print(sum+" ");
            t1=t2;
            t2=t3;
            t3=sum;
        }
        }
    }
}
