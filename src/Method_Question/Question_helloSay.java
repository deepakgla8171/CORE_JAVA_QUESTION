package Method_Question;
    import java.util.*;
public class Question_helloSay {
	static void sayHello(String name) {
	   System.out.print("Hello, "+name+"! Weclcome to Java programming.");	
	}

	public static void main(String[] args) {
	Scanner sc=new Scanner (System.in);
	System.out.print("Enter Name: ");
	String name=sc.next();
	
	
//	sayHello obj=new sayHello ();
	
	sayHello(name);


	

	}

}
