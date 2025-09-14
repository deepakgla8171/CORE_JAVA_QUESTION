package Array_Question;
   import java.util.*;
public class Check_Array_Equals {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter Size: ");
		 int size=sc.nextInt();
		
		 int arr1[]=new int[size];
			System.out.print("Enter Size: ");
			 int size1=sc.nextInt();
		 
		 int arr2[]=new int[size1];
        
		 boolean res=Arrays.equals(arr1, arr2);
		 for(int i=0; i<size; i++) {
			 System.out.print("Enter Array1 Element"+(i+1)+": ");
			 arr1[i]=sc.nextInt();
		 }
		 for(int i=0; i<size1; i++) {
			 System.out.print("Enter Array2 Element"+(i+1)+": ");
			 arr2[i]=sc.nextInt();
		 }
		 if(res == true) {
			 System.out.print("are Equlas:");
		 }
		 else {
			 System.out.print("not Equlas:");
		 }
	}

}
