package loop_Question;
import java.util.*;
public class Sum_Digit {

	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.print("Enter Digit: ");
	int num=sc.nextInt();
	int sum=0;
	while(num>0) {
		int k=num%10;
		sum=sum+k;
		num=num/10;
	}
	System.out.print(sum);
	}

}
