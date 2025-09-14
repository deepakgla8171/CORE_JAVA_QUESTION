package Lab_Sheet_2;

public class student {


	
		    String name;
		    double marks;
		    public student(String name, double marks) {
		        if (marks >= 0 && marks <= 100) {
		            this.name = name;
		            this.marks = marks;
		        } else {
		            System.out.println("Invalid marks. Setting default values.");
		            this.name = "Unknown";
		            this.marks = 0.0;
		        }
		    }
		 public void displayInfo() {
		        System.out.println("Name: " + name + ", Marks: " + marks);
		    }
		 public static void main(String[] args) {
		    
		       student s1 = new student("Deepak", 85);
		        s1.displayInfo();  
		    }
		}

