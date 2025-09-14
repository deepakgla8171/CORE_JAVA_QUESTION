package statementquestion;
import java.util.*;
public class num_postive_negtive {
    
	public static void main(String[] args) {
		int num;
		Scanner sc=new Scanner(System.in);
		System.out.print("Any Number Enter: ");
		num=sc.nextInt();
		if(num>=0) {
			System.out.print("Postive Number:");
		}
		else {
			System.out.print("Negtive Number");
		}

	}

}
