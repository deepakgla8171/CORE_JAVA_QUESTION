package Lab_Sheet_2;

public class Book_title {
    String title;
    String author;
    int price;

      Book_title(String title, String author, int price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }
    public void display() {
        System.out.println("Title: " + title + ", Author: " + author + ", Price: " + price);
    }

    public static void main(String[] args) {
     Book_title b1 = new Book_title("Java Programming", "James Gosling", 599);
        b1.display();
    }
}
