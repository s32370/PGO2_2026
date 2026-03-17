public class Main {
    public static void main(String[] args) {

        Book book1 = new Book("1984", "Georg Orwell", 144, false);
        Book book2 = new Book("The Hobbit", "J.R. Tolkien", 144, true);
        Book book3 = new Book("Test book", "Test author", 777, true);

        book1.printInfo();
        book2.printInfo();
        book3.printInfo();

        book3.borrow();

        book3.returnBook();

        Reader Reader1 = new Reader("john", "doe", 00001, 12);
        Reader Reader2 = new Reader("jane", "doe", 00002, 0);



    }



}