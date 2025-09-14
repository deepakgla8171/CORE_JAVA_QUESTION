package gla.com;
import java.util.*;
public class marks {

	public static void main(String[] args) {
   Scanner sc=new Scanner(System.in);
   System.out.print("Enter Marks: ");
   int marks=sc.nextInt();
   if(marks>=75) {
	   System.out.print("You Are Good:");
   }
   else if(marks>=60) {
	   System.out.print("You are averge: ");
   }
   else {
	   System.out.print("You are bad: ");
   }

	}

}
