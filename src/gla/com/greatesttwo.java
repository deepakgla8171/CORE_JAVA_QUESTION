package gla.com;
import java.util.Scanner;
public class greatesttwo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      Scanner sc=new Scanner(System.in);
      System.out.print("Enter Fist Number: ");
      int num1=sc.nextInt();
      System.out.print("Enter Two Number: ");
      int num2=sc.nextInt();
      if(num1>num2) {
    	  System.out.println("Greated Number num1");
      }
      else {
    	  System.out.println("Less than Num2");
      }
}

}
