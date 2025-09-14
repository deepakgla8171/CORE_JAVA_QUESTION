package Encapsulation;

public class Simple_question {
     private float sal;
     private String pass;
     public float getSal() {
 		return sal;
 	}
 	public void setSal(float sal) {
 		this.sal = sal;
 	}
 	public String getPass() {
 		return pass;
 	}
 	public void setPass(String pass) {
 		this.pass = pass;
 	}
 	void display() {
 		System.out.print("Heloo");
 	}
	public static void main(String[] args) {
		Simple_question e1=new Simple_question ();
		e1.setSal(20000);
		System.out.print(e1.getSal());
		
		
	}
	

}
