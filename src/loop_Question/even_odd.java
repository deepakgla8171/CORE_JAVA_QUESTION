package loop_Question;
import java.util.*;
public class even_odd {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter Number: ");
		int num=sc.nextInt();
		
		int i=0;
		while(i<=num) {
			System.out.print(i);
			i+=2;
		}
		
		
	}

}
