import java.sql.SQLException;

public class App {
    public static void main(String[] args) {
        CustomerDAO cdao = new CustomerDAO();
        ProductDAO  pdao = new ProductDAO();

        try {
            Customer c = new Customer(null, 21, 1500.0, "Alex", "Oradea");
            int cid = cdao.create(c);
            System.out.println("Inserted customer id = " + cid);
            System.out.println("Find customer: " + cdao.findById(cid));
            c.setCity("Bucuresti"); c.setCreditLimit(2000.0);
            cdao.update(c);
            System.out.println("After update: " + cdao.findById(cid));
          
            Product p = new Product(null, 50, 19.99, "Chocolate Box", "Sweets");
            int pid = pdao.create(p);
            System.out.println("Inserted product id = " + pid);
            System.out.println("Find product: " + pdao.findById(pid));
            p.setPrice(17.49); p.setStock(60);
            pdao.update(p);
            System.out.println("After update: " + pdao.findById(pid));

            System.out.println("\nAll customers:");
            for (Customer cx : cdao.findAll()) System.out.println(cx);

            System.out.println("\nAll products:");
            for (Product px : pdao.findAll()) System.out.println(px);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
