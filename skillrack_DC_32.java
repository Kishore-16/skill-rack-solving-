import java.util.*;
public class Hello {

    public static void main(String[] args) {
		//Your Code Here
   Scanner sc = new Scanner(System.in);
   int n =sc.nextInt(),i;
   int[] a= new int[n];
   for(  i=0 ;i<n ;i++){
       a[i] =sc.nextInt();
   }
   int t = sc.nextInt();
   int temp=t;
   //System.out.print(t);
   for( i=0 ;i<t;i++){
       if(a[i]!=a[n-temp]){
           break;
       }
       //System.out.print(a[i]+" "+a[n-temp]+" "+temp);
       temp--;
   }
   if(i==t)
   System.out.print("yes");
   else
   System.out.print("no");
	}
}
