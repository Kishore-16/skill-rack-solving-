/*
An oil factory has N containers, each with a different capacity. During renovation, the manager decided to make some changes to the containers. He wants to create pairs of containers in such a way that, in the first pair, the container with the maximum capacity is paired with the container with the minimum capacity, and similarly for the rest of the containers, to maintain balance across all pairs.

Write an algorithm to form pairs of containers where, in each pair, the first container is the one with the maximum capacity, and the second container is the one with the minimum capacity.

Input Format

The first line of the input consists of an integer - numContainers, representing the number of containers (N). The next line consists of N space-separated integers - cont1, cont2, .... contN, representing container capacity.

Constraints

1 <= numContainers <= 1000 1 <= conti <= 1000 1 <= i <= numContainers

Output Format

Print K lines, each consisting of two space-separated integers, representing the pairs formed to maintain balance by pairing the container with the maximum capacity with the container with the minimum capacity, and so on.

Sample Input 0

6
100 560 23 19 53 20
Sample Output 0

560 19
100 20
53 23
Sample Input 1

3
10 20 30
Sample Output 1

30 10
20 0
*/

import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        
        for(int i=0;i<n ;i++){
            a[i]=sc.nextInt();
        }
        Arrays.sort(a);
        int i=0;
        int j=n-1;
        while(i<j){
            System.out.println(a[j]+" "+a[i]);
            i++;
            j--;
        }
        if(i==j){
            System.out.print(a[j]+" "+0);
        }
    }
}
