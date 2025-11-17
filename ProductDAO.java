import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductDAO {

    public int create(Product p) throws SQLException {
        String sql = "INSERT INTO products(stock, price, name, category) VALUES (?,?,?,?)";
        try (Connection con = DB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, p.getStock());
            ps.setDouble(2, p.getPrice());
            ps.setString(3, p.getName());
            ps.setString(4, p.getCategory());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    int id = rs.getInt(1);
                    p.setId(id);
                    return id;
                }
            }
        }
        return -1;
    }

    public Product findById(int id) throws SQLException {
        String sql = "SELECT id, stock, price, name, category FROM products WHERE id=?";
        try (Connection con = DB.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Product(
                        rs.getInt("id"),
                        rs.getInt("stock"),
                        rs.getDouble("price"),
                        rs.getString("name"),
                        rs.getString("category")
                    );
                }
            }
        }
        return null;
    }

    public List<Product> findAll() throws SQLException {
        List<Product> list = new ArrayList<>();
        String sql = "SELECT id, stock, price, name, category FROM products ORDER BY id";
        try (Connection con = DB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new Product(
                    rs.getInt("id"),
                    rs.getInt("stock"),
                    rs.getDouble("price"),
                    rs.getString("name"),
                    rs.getString("category")
                ));
            }
        }
        return list;
    }

    public boolean update(Product p) throws SQLException {
        if (p.getId() == null) throw new IllegalArgumentException("id must not be null");
        String sql = "UPDATE products SET stock=?, price=?, name=?, category=? WHERE id=?";
        try (Connection con = DB.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, p.getStock());
            ps.setDouble(2, p.getPrice());
            ps.setString(3, p.getName());
            ps.setString(4, p.getCategory());
            ps.setInt(5, p.getId());
            return ps.executeUpdate() == 1;
        }
    }

    public boolean delete(int id) throws SQLException {
        try (Connection con = DB.getConnection();
             PreparedStatement ps = con.prepareStatement("DELETE FROM products WHERE id=?")) {
            ps.setInt(1, id);
            return ps.executeUpdate() == 1;
        }
    }
}
