package Array_Question;
import java.util.*;
public class Array_sum {

	public static void main(String[] args) {
   Scanner sc=new Scanner(System.in);
   System.out.print("Enter size: ");
     int size=sc.nextInt();
      int arr[]=new int[size];
      int sum=0;
      for(int i=0; i<=arr.length-1; i++) {
    	  System.out.print("Enter Array"+(i+1)+": ");
    	  arr[i]=sc.nextInt();
    	  sum=sum+arr[i];
    	  
      }
      System.out.print("Total Sum Array: "+sum);
      
     
	}

}
