package Lab_Sheet_2;

public class Rectangle_Question {
             double length;
		    double breadth;
    public Rectangle_Question() {
		        this.length = 1;   
		        this.breadth = 1;  
		    }

		    public Rectangle_Question(double length, double breadth) {
		        if(length > 0 && breadth > 0) {
		            this.length = length;
		            this.breadth = breadth;
		        } else {
		            System.out.println("Length and breadth must be greater than 0. Using default values.");
		            this.length = 1;
		            this.breadth = 1;
		        }
		    }

		   
		    public void calculateArea() {
		        double area = length * breadth;
		        System.out.println("Area: " + area);
		    }
               public static void main(String[] args) {
	         Rectangle_Question rect1 = new Rectangle_Question();
		        rect1.calculateArea(); 

		       
		        Rectangle_Question rect2 = new Rectangle_Question(5, 3);
		        rect2.calculateArea(); 
		    }
		


	

}
