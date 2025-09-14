package gla.com;
import java.util.*;
public class gla8 {
   public static void main(String[] args) {
	 Scanner sc=new Scanner(System.in);
	 int var1,var2, var3;
	 System.out.print("Enter var1: ");
	 var1=sc.nextInt();
	 System.out.print("Enter var2: ");
	 var2=sc.nextInt();

	 System.out.println("Before Swpi: " + var1+ " "+var2);
	 
      var3=var1;
      var1=var2;
      var2=var3;
 	 System.out.println("After Swapi: "+ var1+" "+var2+" ");
	 
	}

}
