package loop_Question;
import java.util.*;
public class Sum_loop {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter Number:");
		int num=sc.nextInt();
		int sum=0;
		int i=1;
		while(i<=num) {
			sum=sum+i;
			i++;
		}
		System.out.print(sum);

	}

}
