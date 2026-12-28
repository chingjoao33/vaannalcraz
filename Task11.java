//import static java.lang.Math.toIntExact;

class Book {

    String Author;
    String Title;
    int yearPublished;
    double price;

    public Book(String Author, String Title, int yearPublished, double price) {
    this.Author=Author;
    this.Title=Title;
    this.yearPublished=yearPublished;
    this.price=price;

    }
    @Override
     public String toString() {
        return "Author:  " +Author + "  \nTitle:  " +Title + "  \nYear Published:  " +yearPublished+  " \nPrice: $" + String.format(" %.2f", price);
    }


public class Task11 {
    public static void main(String[] args) {
        Book book1 = new Book("John Smith", "Java Programming", 20210,39.33);
        Book book2 = new Book("Jane Doe","Python Basics", 2020, 29.99);
        Book book3 = new Book("Mochael Johnson", "C++ Essentials", 2019,493.99);
   
        System.out.println("BOOK 1: ");
        System.out.println(book1.toString());

        System.out.println("\nBOOK 2: ");
        System.out.println(book2.toString());

        System.out.println("\nBOOK 3: ");
        System.out.println(book3.toString());

   
    }

}
}