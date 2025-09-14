package gla.com;
import java.util.Scanner;
public class odd_Even {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.print("Enter Number: ");
		int num1=sc.nextInt();
		if(num1%2==0) {
			System.out.print("Number is Even: ");
		}
		else {
			System.out.print("Number is Odd: ");
		}

	}

}
