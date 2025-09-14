package Constructurs_Question;

public class hello {
	int a;
	int b;
	hello(){
		this(4,8);
		System.out.println("a= "+a+" "+"b= "+b);
	}
	hello(int a){
		this.a=a;
		System.out.println("a= "+a+" "+"b= "+b);
	}

	hello(int a,int b){
		this.a=a;
		this.b=b;
		System.out.println("a= "+a+" "+"b= "+b);
	}
	void display() {
		System.out.println(a+b);
	}
	public static void main(String[] args) {
	     hello g1=new hello();
	     hello g2=new hello(2);
	     hello g3=new hello(3,6);
	     g1.display();
	     g2.display();
	     g3.display();

	}

}
