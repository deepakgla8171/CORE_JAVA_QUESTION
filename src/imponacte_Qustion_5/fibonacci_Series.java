package imponacte_Qustion_5;
import java.util.*;
public class fibonacci_Series {

	public static void main(String[] args) {
   Scanner Sc=new Scanner(System.in);
   System.out.print("Enter Any Number: ");
   int num=Sc.nextInt();
   int n1=0, n2=1;
   int sum=0;
      System.out.println(n1+" "+n2);
      for(int i=2; i<num; i++) {
    	 sum=n1+n2;
    	  System.out.print(sum+" ");
    	  n1=n2;
    	  n2=sum;
    	  
      }

	}

}
