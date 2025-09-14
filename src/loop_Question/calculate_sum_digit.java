package loop_Question;
import java.util.*;
public class calculate_sum_digit {

	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.print("Enter Digit: ");
	int num=sc.nextInt();
	int digitcount=0;
	
	while(num>0) {
	num+=digitcount;
	digitcount++;
		
	}
      System.out.print(digitcount);
	}

}
