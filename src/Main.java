public class Main {
    public static void main(String[] args) {
        // Create a Book
        Book javaBook = new Book(1, "Java OOP", "Author Name", "Education", 20.0, 50.0);
        Inventory.addBook(javaBook);

        // Create a SalesPerson
        SalesPerson seller = new SalesPerson(101, "Vijay Kumar", 0.0, 10.0);

        // Execute a Transaction
        Transaction sale = new Transaction(501, javaBook, "sale", 50.0, new java.sql.Date(System.currentTimeMillis()), seller);
        sale.executeTransaction(seller);

        // Display results
        seller.displaySalesReport();
    }
}