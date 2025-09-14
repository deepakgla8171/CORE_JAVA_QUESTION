package Array_Question;

import java.util.Scanner;

public class Question_1 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter Size: ");
		int size=sc.nextInt();
		int [] arr=new int[size];
		
		      
		for(int i=0; i < size; i++) {
			 System.out.print("Enter number " + (i + 1) + ": ");
		   arr[i]=sc.nextInt();
		      }
		 int max=arr[0];
		
	
		
		for(int i=1; i<size; i++) {
			
		
			if(arr[i]>max) {
				max=arr[i];
			}
			
	}
		int b []=new int [max+1];
		for(int i=0; i<arr.length; i++) {
			b[arr[i]]++;
		}
		for(int i=0; i<arr.length; i++) {
			System.out.print(arr[i]+" ");

		
			}
		System.out.println();
		System.out.print("Print Unique Elemnet: ");
	         for(int i=0; i<b.length; i++) {
	        	if(b[i]==1)
	        		System.out.print(i+" ");
	         }
				System.out.println();
				System.out.println("Print Duplicate Elemnet: ");
				for(int i=0; i<b.length; i++) {
					if(b[i]>1)
						System.out.print(i+" ");
				}
				System.out.println();
				System.out.println("Print frequence of Each Elemnet");
				for(int i=0; i<b.length; i++) {
					if(b[i]>0)
						System.out.print(ln);
				}
	       

}
}
