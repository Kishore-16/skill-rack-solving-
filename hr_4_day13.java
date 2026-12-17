/*
A bus stop queue has 'n' groups of people. The i-th group from the front has 'ai' people. Every 30 minutes, an empty bus arrives at the stop and can carry at most 'm' people. Naturally, the people from the first group board the bus first, followed by the people from the second group, and so on. Note that the order of the groups in the queue never changes. Moreover, if a group cannot fit all its members into the current bus, they wait for the next bus and join the groups standing behind them in the queue. Your task is to determine the number of buses required to transport all 'n' groups to the Jeju Island countryside.

Input Format

The first line contains two integers n and m (1 ≤ n, m ≤ 100). The next line contains n integers: a1, a2, ..., an (1 ≤ ai ≤ m).

Constraints

NA

Output Format

Print a single integer — the number of buses needed to transport all n groups to the Jeju Island countryside.

Sample Input 0

4 3
2 3 2 1
Sample Output 0

3
Sample Input 1

4 4
3 3 3 3
Sample Output 1

4
*/



import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int[] a= new int[n];
        for(int i=0;i<n;i++){
             a[i] = sc.nextInt();
        }
        int c=0;
        int i=0;
        while(i<n){
            if(i!=n-1 && a[i]<m){
                int sum = a[i];
                while(sum<m){
                    i++;
                     sum+=a[i];
                }
                if(sum==m){
                    c++;
                }
                else{
                    i--;
                    c++;
                }
            }
            else{
              c++;  
            }
            i++;
        }
        System.out.print(c);
    }
}
