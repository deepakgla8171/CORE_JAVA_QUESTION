package java_basic_question;

public class add_Binary {

	public static void main(String[] args) {
		String st1="1010";
		String st2="1101";
		int num1=Integer.parseInt(st1,2);
		int num2=Integer.parseInt(st2,2);
		int sum=num1+num2;
		String result=Integer.toBinaryString(sum);
		System.out.print(result);
		

	}

}
