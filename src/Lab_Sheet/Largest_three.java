package Lab_Sheet;
import java.util.*;
public class Largest_three {
     public static void FindLargrst(int num1,int num2, int num3) {
    	   if(num1>num2) {
    	  System.out.print("Num1 largest:"+num1);  
    	   }
    	   else if(num2>num3) {
    		   System.out.print("Num2 largest:"+num2);  
    	   }else if(num3>num1) {
    		   System.out.print("Num3 largest:"+num3);  
    	   }
     }
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter Num1: ");
		int num1=sc.nextInt();
		System.out.print("Enter Num2: ");
		int num2=sc.nextInt();
		System.out.print("Enter Num3: ");
		int num3=sc.nextInt();
		FindLargrst( num1, num2,  num3);
	}

}
