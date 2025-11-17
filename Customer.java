public class Customer {
    private Integer id;      
    private int age;
    private double creditLimit;
    private String name;
    private String city;

    public Customer(Integer id, int age, double creditLimit, String name, String city) {
        this.id = id; this.age = age; this.creditLimit = creditLimit; this.name = name; this.city = city;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
    public double getCreditLimit() { return creditLimit; }
    public void setCreditLimit(double creditLimit) { this.creditLimit = creditLimit; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    @Override public String toString() {
        return "Customer{id=" + id + ", age=" + age + ", creditLimit=" + creditLimit +
               ", name='" + name + "', city='" + city + "'}";
    }
}
