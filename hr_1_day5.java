/*
During the annual Mega Shopping Festival, a popular supermarket introduces a special discount offer on N products displayed in a row.

According to the offer, each product receives a discount equal to the price of the first product appearing to its right that is cheaper than the current product. If no cheaper product is found on the right, the discount is zero.

The supermarket wants to automate this process to calculate the final payable price of every product.

Your task is to write a program that takes the original prices of N products and prints their final prices after applying the discounts.

Note:

Discounts must be calculated using the original product prices.
Search for the first cheaper product only on the right side.
If no cheaper product exists, the discount is zero.
Final Price = Original Price − Discount.
Input Format

The first line contains an integer N, representing the total number of products.

The second line contains N space-separated integers representing the original prices of the products.

Constraints

1 ≤ N ≤ 10^9

1 ≤ Price[i] ≤ 10^9

Output Format

Print N space-separated integers representing the final prices of all products after applying the discount.

Sample Input 0

4
8 4 6 2
Sample Output 0

4 2 4 2
Explanation 0

The original product prices are:

8 4 6 2

Now calculate the discount for each product:

Product 1: Original price = 8. The first cheaper product on its right is 4. Discount = 4. Final price = 8 - 4 = 4.

Product 2: Original price = 4. The first cheaper product on its right is 2. Discount = 2. Final price = 4 - 2 = 2.

Product 3: Original price = 6. The first cheaper product on its right is 2. Discount = 2. Final price = 6 - 2 = 4.

Product 4: Original price = 2. No product exists on its right. Discount = 0. Final price = 2 - 0 = 2.

Therefore, the final prices are:

4 2 4 2

Sample Input 1

7
5 3 8 4 6 2 7
Sample Output 1

2 1 4 2 4 2 7
Explanation 1

Discount calculations:

5 → First cheaper price = 3 → Final = 2

3 → First cheaper price = 2 → Final = 1

8 → First cheaper price = 4 → Final = 4

4 → First cheaper price = 2 → Final = 2

6 → First cheaper price = 2 → Final = 4

2 → No cheaper product → Final = 2

7 → No product on right → Final = 7

*/

import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(),j;
        int[] a= new int[n];
        for(int i=0;i<n;i++){
            a[i]=sc.nextInt();
        }
        for(int i=0;i<n;i++){
            for(j=i+1;j<n;j++){
                if(a[i]>a[j]){
                    System.out.print(a[i]-a[j]+" ");
                    break;
                }
            }
            if(j==n){
                System.out.print(a[i]+" ");
            }
        }
    }
}
