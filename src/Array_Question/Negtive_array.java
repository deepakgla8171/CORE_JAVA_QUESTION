package Array_Question;
import java.util.*;
public class Negtive_array {

	public static void main(String[] args) {
  Scanner sc=new Scanner(System.in);
     System.out.print("Enter Size: ");
     int size=sc.nextInt();
     int arr[]=new int[size];
     System.out.println("Enter "+size+" Element");
     for(int i=0; i<size; i++) {
    	 System.out.print("Enter Array"+(i+1)+": ");
    	 arr[i]=sc.nextInt();
    	 
    	 }
     for(int i=0; i<size; i++) {
    	 if(arr[i]<0) {
    		 System.out.print(arr[i]); 
    	 }
    	 
    		
    	
     }


	}

}
