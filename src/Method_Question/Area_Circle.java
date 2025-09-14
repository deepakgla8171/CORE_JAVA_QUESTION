package Method_Question;
import java.util.*;
public class Area_Circle {
	static void Area_Redius(double redius) {
		double p=3.14;
		double area=p*redius*redius;
		System.out.print("Area of Circle: "+area);
		
	}
    public static void main(String[] args) {
	
    	Scanner sc=new Scanner(System.in);
    	System.out.print("Enter Redius: ");
    	double redius=sc.nextDouble();
    	
    	Area_Redius(redius);
    	

	}

}
