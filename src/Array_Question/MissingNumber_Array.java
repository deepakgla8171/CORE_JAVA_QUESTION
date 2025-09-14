package Array_Question;
import java.util.Scanner;
public class MissingNumber_Array {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter Size: ");
		int Size=sc.nextInt();
		int arr []=new int[Size];
		int sum1=0;
		int sum2=0;
		for(int i=0; i<Size; i++) {
			System.out.print("Enter Array Element"+(i+1)+": ");
			arr[i]=sc.nextInt();
		}
		for(int i=0; i<Size; i++) {
			sum1+=arr[i];
		}
		System.out.println("Element Sum: "+sum1);
		
		for(int i=1; i<Size; i++) {
			sum2+=arr[i];
		}
		System.out.println("Index of Sum: "+sum2);
		
		int missingNumber=sum1-sum2;
		
		System.out.println("Array Missing Number: "+missingNumber);

	}

}
