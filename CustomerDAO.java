import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CustomerDAO {

    public int create(Customer c) throws SQLException {
        String sql = "INSERT INTO customers(age, credit_limit, name, city) VALUES (?,?,?,?)";
        try (Connection con = DB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, c.getAge());
            ps.setDouble(2, c.getCreditLimit());
            ps.setString(3, c.getName());
            ps.setString(4, c.getCity());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    int id = rs.getInt(1);
                    c.setId(id);
                    return id;
                }
            }
        }
        return -1;
    }

    public Customer findById(int id) throws SQLException {
        String sql = "SELECT id, age, credit_limit, name, city FROM customers WHERE id=?";
        try (Connection con = DB.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Customer(
                        rs.getInt("id"),
                        rs.getInt("age"),
                        rs.getDouble("credit_limit"),
                        rs.getString("name"),
                        rs.getString("city")
                    );
                }
            }
        }
        return null;
    }

    public List<Customer> findAll() throws SQLException {
        List<Customer> list = new ArrayList<>();
        String sql = "SELECT id, age, credit_limit, name, city FROM customers ORDER BY id";
        try (Connection con = DB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new Customer(
                    rs.getInt("id"),
                    rs.getInt("age"),
                    rs.getDouble("credit_limit"),
                    rs.getString("name"),
                    rs.getString("city")
                ));
            }
        }
        return list;
    }

    public boolean update(Customer c) throws SQLException {
        if (c.getId() == null) throw new IllegalArgumentException("id must not be null");
        String sql = "UPDATE customers SET age=?, credit_limit=?, name=?, city=? WHERE id=?";
        try (Connection con = DB.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, c.getAge());
            ps.setDouble(2, c.getCreditLimit());
            ps.setString(3, c.getName());
            ps.setString(4, c.getCity());
            ps.setInt(5, c.getId());
            return ps.executeUpdate() == 1;
        }
    }

    public boolean delete(int id) throws SQLException {
        try (Connection con = DB.getConnection();
             PreparedStatement ps = con.prepareStatement("DELETE FROM customers WHERE id=?")) {
            ps.setInt(1, id);
            return ps.executeUpdate() == 1;
        }
    }
}
