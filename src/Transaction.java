import java.sql.Date;

public class Transaction {
    private Integer id;
    private Book book;
    private String transactionType;
    private Double price;
    private Date date;
    private SalesPerson salesPerson;

    public Transaction(Integer id, Book book, String transactionType, Double price, Date date, SalesPerson salesPerson) {
        this.id = id;
        this.book = book;
        this.setTransactionType(transactionType);
        this.price = price;
        this.date = date;
        this.salesPerson = salesPerson;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public String getTransactionType() {
        return transactionType;
    }

    public void setTransactionType(String transactionType) {
        if (transactionType.equals("sale") || transactionType.equals("purchase")) {
            this.transactionType = transactionType;
        }
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public SalesPerson getSalesPerson() {
        return salesPerson;
    }

    public void setSalesPerson(SalesPerson salesPerson) {
        this.salesPerson = salesPerson;
    }

    public void executeTransaction(SalesPerson salesPerson) {
        if (transactionType.equalsIgnoreCase("sale")) {
            book.setSellingPrice(price);
            Inventory.removeBook(book.getId());
            this.setSalesPerson(salesPerson);
        } else {
            book.setPurchasePrice(price);
            Inventory.addBook(book);
        }
    }

    public double calculateProfit() {
        if (transactionType.equalsIgnoreCase("sale")) {
            return price - book.getPurchasePrice();
        }
        return 0;
    }
}
