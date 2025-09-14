package Array_Question;
import java.util.*;
public class Maximum_Number {

	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
		System.out.print("Enter Size: ");
		int size=sc.nextInt();
		int arr[]=new int[size];
		
		for(int i=0; i<size; i++) {
			System.out.print("Enter Array Elemnt"+(i+1)+": ");
			arr[i]=sc.nextInt();
		}
		 int max=arr[0];
		 int min=arr[0];
	
		
		for(int i=1; i<size; i++) {
			
		
			if(arr[i]>max) {
				max=arr[i];
			}
			
	    
	       
			if(arr[i]<min) {
				min=arr[i];
		}
	
	}
		System.out.println("Max Number:"+max);
		System.out.print("Min Number:"+min);

}
}
