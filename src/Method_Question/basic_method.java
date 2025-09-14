package Method_Question;
 import java.util.Scanner;
public class basic_method {
    
	static int sum(int num1 ,int num2) {
		
		 return num1+num2;
	}
	
	
	public static void main(String[] args) {
	 Scanner sc=new Scanner(System.in);
	 System.out.print("Enter Number1: ");
	 int num1=sc.nextInt();
	 
	 System.out.print("Enter Number2: ");
	 int num2=sc.nextInt();
	 
	 int res=sum(num1, num2);
	 System.out.print(num1+" + "+num2+" = "+res);

	}

}
