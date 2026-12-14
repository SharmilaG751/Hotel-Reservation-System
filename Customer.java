
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Customer {

    public static int addCustomer(String name, String email, String phone) {

        String sql = "INSERT INTO Customers "
                   + "(customer_name, email, phone) VALUES (?, ?, ?)";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                 sql, PreparedStatement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, phone);

            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    System.out.println("Customer added successfully!");
                    return rs.getInt(1);
                }
            }

        } catch (SQLException e) {
            System.out.println("Customer already exists or database error!");
            e.printStackTrace();
        }

        return -1;
    }
}
