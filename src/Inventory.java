import java.util.ArrayList;

public class Inventory {
    private static ArrayList<Book> books = new ArrayList<>();

    public static void addBook(Book book) {
         books.add(book);
    }

    public static boolean removeBook(int id) {
        return books.removeIf(book -> book.getId() == id);
    }

    public static void displayInventory() {
        for (Book book : books) {
            System.out.println("title" + book.getTitle());
            System.out.println("author" + book.getAuthor());
        }
    }


}
