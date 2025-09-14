package Array_Question;

import java.util.Scanner;

public class Even_Count {

	public static void main(String[] args) {
		 Scanner sc=new Scanner(System.in);
			System.out.print("Enter Size: ");
			int size=sc.nextInt();
			int [] number=new int[size];
			int count=1;
			int count1=1;
			      
			for(int i=0; i < size; i++) {
				 System.out.print("Enter number " + (i + 1) + ": ");
			   number[i]=sc.nextInt();
			      }
			
			 for ( count = 1; size>0; count+=2) {
				 size=size/10;
 }
			  System.out.println("Odd number: "+count );


				 for (  count1 = 1; size>0; count1++) {
					 size=size/10;
	 }
				  System.out.println("Even number: "+count1 );
	}

}
