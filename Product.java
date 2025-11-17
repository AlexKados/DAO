public class Product {
    private Integer id;
    private int stock;
    private double price;
    private String name;
    private String category;

    public Product(Integer id, int stock, double price, String name, String category) {
        this.id = id; this.stock = stock; this.price = price; this.name = name; this.category = category;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    @Override public String toString() {
        return "Product{id=" + id + ", stock=" + stock + ", price=" + price +
               ", name='" + name + "', category='" + category + "'}";
    }
}
