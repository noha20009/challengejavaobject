public class Book {
    String title;
    String author;
    double price;


    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }


    public void display() {
        System.out.println("Titre  : " + title);
        System.out.println("Auteur : " + author);
        System.out.println("Prix   : " + price + " €");
        System.out.println("----------------------");
    }


    public static void main(String[] args) {
        Book book1 = new Book("yohoo", "jean", 12.5);
        Book book2 = new Book("1888", "noha", 15.0);
        Book book3 = new Book("la planet des singes", "albert", 10.0);

        book1.display();
        book2.display();
        book3.display();
    }
}

