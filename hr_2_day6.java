/*
A person's Body Mass Index (BMI) is a straightforward calculation based on height and weight that classifies the person as underweight, normal weight, overweight, or obese. The formula for BMI using metric units is:

BMI
weight in kilograms ( height in meters ) 2 BMI= (height in meters) 2

weight in kilograms​

You are provided with the function:

int GetBMICategory(int weight, float height);

This function accepts two parameters: weight, an integer representing the person's weight in kilograms, and height, a floating-point number representing the person's height in meters. The function should compute the BMI and return an integer that represents the person's BMI category according to the following rules:

If BMI is less than 18, return 0. If BMI is between 18 (inclusive) and 25 (exclusive), return 1. If BMI is between 25 (inclusive) and 30 (exclusive), return 2. If BMI is between 30 (inclusive) and 40 (exclusive), return 3. If BMI is 40 or greater, return 4. Note:

Weight is always greater than 0 and is measured in kilograms. Height is always greater than 0 and is measured in meters. Compute BMI as a floating-point value.

Input Format

42 1.54

Constraints

1

Output Format

0

Sample Input 0

10
1.5
Sample Output 0

0
Sample Input 1

63
1.7
Sample Output 1

1
*/
import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.util.regex.*;

public class Solution {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        Scanner sc = new Scanner(System.in);
        int w = sc.nextInt();
        float h= sc.nextFloat();
       System.out.print(getbmi(w,h));
    
    }
    public static int getbmi(int w, float h){
          float a =  w / (h*h);
          if(a<18) return 0;
          else if(18<=a && a<25) return 1;
          else if(25<=a && a<30) return 2;
          else if(a<=30 && a<40) return 3;
          else return 4;
    }
}
