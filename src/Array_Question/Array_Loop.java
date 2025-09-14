package Array_Question;
 import java.util.*;
public class Array_Loop {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		 int[] numbers = new int[5]; 
	        int sum = 0;

	        System.out.println("Enter 5 numbers:");

	     
	        for (int i = 0; i < 5; i++) {
	            System.out.print("Enter number " + (i + 1) + ": ");
	            numbers[i] = sc.nextInt();
	            sum += numbers[i]; 
	        }

	        System.out.println("Sum " + sum);
		
		}
		

	}


