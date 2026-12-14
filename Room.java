
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Room {

    public static void viewAllRooms() {

        String sql = "SELECT * FROM Rooms";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n--- ROOM DETAILS ---");

            while (rs.next()) {
                System.out.println("Room Number: "
                    + rs.getInt("room_number"));

                System.out.println("Room Type: "
                    + rs.getString("room_type"));

                System.out.println("Price: Rs. "
                    + rs.getDouble("price_per_night"));

                System.out.println("Available: "
                    + rs.getBoolean("is_available"));

                System.out.println("----------------------");
            }

        } catch (SQLException e) {
            System.out.println("Error displaying rooms!");
            e.printStackTrace();
        }
    }
}
