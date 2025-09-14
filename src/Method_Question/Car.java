package Method_Question;



public class Car {
	 String brand;
     String color;
     int price;
     void display(){
     	System.out.println("Brand: "+brand);
     	System.out.println("Color: "+color);
     	System.out.println("Price: "+price);
     }
	
	public static void main(String[] args) {
		Car car1=new Car();
		car1.brand="BMW";
		car1.color="Red";
		car1.price=25000000;
		
		Car car2=new Car();
		car2.brand="Honda";
		car2.color="Black";
		car2.price=20000000;
		
		System.out.println("Car 1 Detalis:");
	car1.display();
	
	System.out.println("Car 2 Detalis:");
	car2.display();
	
	}

}
