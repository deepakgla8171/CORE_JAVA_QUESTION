package Array_Question;
import java.util.*;
public class Q1_Read {

	public static void main(String[] args) {
	Scanner sc=new Scanner (System.in);
	System.out.print("Enter Size: ");
	int size=sc.nextInt();
	int arr[]=new int[size];
	System.out.println("Enter "+size+" Elemnt:");
	for(int i=0; i<size; i++) {
		System.out.print("Elemnt Array"+(i+1)+ ": ");
		arr[i]=sc.nextInt();
		System.out.print(arr[i]);
		}



	}

}
