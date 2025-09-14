package loop_Question;
import java.util.*;
public class Reverse_question {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter Number: ");
		int num=sc.nextInt();
		int rev=0;
		int temp=num;
		while(num>0) {
			rev=rev*10+num%10;
			num=num/10;
		}
		System.out.println("Reverse "+rev);
		if(rev==temp)
	System.out.println("Yes Palindrome Number");
		else {
			System.out.println("No Palindrome Number");
		}
	}

}
