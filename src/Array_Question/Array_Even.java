package Array_Question;
import java.util.*;
public class Array_Even {

	public static void main(String[] args) {
		 Scanner sc=new Scanner(System.in);
		System.out.print("Enter Size: ");
		int size=sc.nextInt();
		int [] number=new int[size];
		int count=0;
		      
		for(int i=0; i < size; i++) {
			 System.out.print("Enter number " + (i + 1) + ": ");
		   number[i]=sc.nextInt();
		      }
		
		 for (int i = 0; i < size; i+=2) {
			
	            System.out.println("Odd number: "+number[i] );
	            
	        }

		 for (int i = 1; i < size; i+=2) {
			
	            System.out.println("Even Number: "+number[i] );
	            
	        }
		 
	}

}
