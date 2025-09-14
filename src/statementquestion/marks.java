package statementquestion;
import java.util.*;
public class marks {
public static void main(String[] args) {
	int marks;
	Scanner sc=new Scanner(System.in);
	System.out.print("Enter Your Marks: ");
	marks=sc.nextInt();
	if(marks>=70 && marks<=100) {
		System.out.print("First Division");
	}
	 else if(marks>=50 && marks<=69) {
		System.out.print("Second Division");
	}
	 else if(marks>=25 && marks<=49) {
		 System.out.print("Third Division");
	 }
	else {
		System.out.print("Fail");
	}

	}

}

