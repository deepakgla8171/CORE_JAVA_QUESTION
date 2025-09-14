package Array_Question;
import java.util.*;
public class UserArrayInput {

	
	 public static void main(String[] args) {
	        int[] numbers = new int[5]; // Array of size 10
	        Scanner scanner = new Scanner(System.in);

	        System.out.println("Enter 5 numbers:");

	        // Taking input
	        for (int i = 0; i < 5; i++) {
	            System.out.print("Enter number " + (i + 1) + ": ");
	            numbers[i] = scanner.nextInt();
	        }

	        // Printing array
	        System.out.println("You entered the following numbers:");
	        for (int i = 0; i < 5; i++) {
	            System.out.print(numbers[i] + " ,");
	        }
	    }
	
	
	
}
