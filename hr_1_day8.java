/*
An online test was administered to students as part of their application for a new course. In the test, each student is given two words. The task is to remove all characters from the second word that appear in the first word and then type out the remaining characters. Write a program that removes all the characters from the second string that are present in the first string.

Input Format

Input consists of two strings.

Constraints

NA

Output Format

The output consists of one string.

Sample Input 0

Motor
Motorcycle
Sample Output 0

cycle
Sample Input 1

Pin
PinMode
Sample Output 1

Mode
*/

import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        Scanner sc = new Scanner(System.in);
        String s1 = sc.nextLine();
        String s2 = sc.nextLine();
        System.out.print(s2.replace(s1,""));
    }
}
