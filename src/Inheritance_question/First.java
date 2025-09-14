package Inheritance_question;

public class First extends Arithmatic1 {
	
	
	int num=89;
	void mul(int x,int y)
	{
		z=x*y;
		System.out.println("multiply = "+z);
		System.out.println("num ="+num);
		System.out.println("num ="+(super.num-num));
		
	}
	void display()
	{
		System.out.println("Drive class");
		super.display();
	}
	
	public static void main(String[] a)
	{
		Arithmatic1 a1=new Arithmatic1();
		a1.add(7,5);
		a1.sub(7,5);
	    a1.display();
       First f=new First();
        f.add(2, 8);
       f.sub(10,8);
       f.mul(3, 9);
       f.display();
      }
	}

