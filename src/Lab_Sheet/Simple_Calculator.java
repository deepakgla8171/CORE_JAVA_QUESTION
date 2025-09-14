package Lab_Sheet;
import java.util.*;
public class Simple_Calculator {
     public static void perfromOpertion(int num1, int num2) {
    	  System.out.println("Sum: "+(num1+num2));
    	  System.out.println("Difference: "+(num1-num2));
    	  System.out.println("Product: " +(num1*num2));
    	  if(num2 != 0) {
    		  System.out.println("Quotient: "+(num1/num2));
    	  }else {
    		  System.out.print("Erro by Dived by 0");
    	  }
    		  
     }
	
	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.print("First NUmber: ");
	int num1=sc.nextInt();
	System.out.print("Second NUmber: ");
	int num2=sc.nextInt();
	perfromOpertion( num1,  num2);
	}

}
