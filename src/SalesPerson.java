public class SalesPerson {

    private Integer id;
    private String name;
    private double totalSales;
    private double commissionRate;

    public SalesPerson(Integer id, String name, double totalSales, double commissionRate) {
        this.id = id;
        this.name = name;
        this.totalSales = totalSales;
        this.commissionRate = commissionRate;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getTotalSales() {
        return totalSales;
    }

    public void setTotalSales(double totalSales) {
        this.totalSales = totalSales;
    }

    public double getCommissionRate() {
        return commissionRate;
    }

    public void setCommissionRate(double commissionRate) {
        this.commissionRate = commissionRate;
    }
    public void recordSale(Transaction transaction) {
        if (transaction.getTransactionType().equalsIgnoreCase("sale")) {
            this.totalSales += transaction.getPrice();
        }
    }

    public double calculateCommission() {
        return this.totalSales * (this.commissionRate / 100);
    }

    public void displaySalesReport() {
        System.out.println("Total Sales To Date" + this.totalSales);
        System.out.println("Total Commission Earned" + this.calculateCommission());
    }

}
