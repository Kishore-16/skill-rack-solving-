import java.util.*;
public class Hello {

    public static void main(String[] args) {
		//Your Code Here
 Scanner sc = new Scanner(System.in);
 long n = sc.nextInt();
 long b1= sc.nextInt();
 long b2 = sc.nextInt();
 long i=0,t=0;
 while(n>0){
     t=t+((n%10) * (int)Math.pow(b1,i));
     n=n/10;
     i++;
 }
 
 n=0;
 i=1;
 while(t>0){
     n=n+(t%b2)*i;
     i=i*10;
     t=t/b2;
 }
 System.out.print(n);
	}
}
