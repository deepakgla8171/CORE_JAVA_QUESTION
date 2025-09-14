package imponacte_Qustion_5;
import java.util.*;
public class Palindram {

	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.print("Enter Any NUmber: ");
	int num=sc.nextInt();
	int rev=0;
	int temp=num;
	while(num>0) {
		rev=rev*10+num%10;
		num=num/10;
	}
  System.out.println("rev "+rev);
  if(rev==temp) {
	  System.out.print("Yes Palindrom");
  }else {
	  System.out.print("No Palindrom");
  }

	}

}
