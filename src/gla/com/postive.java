package gla.com;
import java.util.*;
public class postive {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter Number: ");
		int num1=sc.nextInt();
		if(num1>0) {
			System.out.print("Number is Postive");
		}
		else if(num1<0) {
			System.out.print("Number is negtive");
		}
		else {
			System.out.print("Number is Zero ");
		}
}
}
