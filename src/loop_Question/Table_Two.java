package loop_Question;
   import java.util.*;
public class Table_Two {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter Any Table: ");
		int num=sc.nextInt();
		int i=1;
		 while(i<=10){
	            int table=i*num;
	           i++;
	               System.out.println(table);
	        }
	}

}
