/*
DAILY CHALLENGE
ProgramID-8331
SkillRack
Print the Next Occurring Consonant
The program must accept a character ch as the input. The program must print the next occurring consonant as the output.
Note: The output character must be of same case as the input character.
Input Format:
The first line contains the character ch.
Output Format:
The first line contains the character as per the given condition.
Example Input/Output 1:
Input:
T
Output:
V
Explanation:
The next consonant after T is V hence V is printed as the output.
Example Input/Output 2:
Input:
F
Output:
G
Max Execution Time Limit: 4000 millisecs
*/


import java.util.*;
public class Hello {

    public static void main(String[] args) {
		//Your Code Here
      Scanner sc = new Scanner(System.in);
      char c = sc.next().charAt(0);
      int ind=0,f=0,i;
      if(c>='a' && c<='z'){
          ind=c-'a';
          
      }
      else if(c>='A' && c<='Z'){
          ind = c-'A';
          f=1;
      }
      for(i=ind+1;i<26;i++)
      {
          if(cons((char) (i+'a')))
              break;
      }
      if(f==1){
          System.out.print((char) (i+'A'));
      }
      else{
          System.out.print((char) (i+'a'));
      }
      }
      public static boolean cons(char c ){
          switch(c){
              case 'a':
              case 'e':
              case 'i':
              case 'o':
              case 'u':
                  return false;
              default:
                  return true;
          }
      }
}
