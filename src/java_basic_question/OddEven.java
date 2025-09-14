package java_basic_question;
import java.util.Scanner;
public class OddEven {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter Any Value: ");
		int number=sc.nextInt();
		if(number%2==0) {
			System.out.print("Number is Even:");
			
		}
		else {
			System.out.print("Number is Odd: ");
		}

	}

}
