
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Date;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Reservation {

    public static void bookRoom(int customerId, int roomId,
                                LocalDate checkIn, LocalDate checkOut) {

        if (!checkOut.isAfter(checkIn)) {
            System.out.println("Invalid check-in and check-out dates!");
            return;
        }

        String roomSql = "SELECT price_per_night FROM Rooms "
                       + "WHERE room_id = ? AND is_available = TRUE";

        String bookingSql = "INSERT INTO Reservations "
                + "(customer_id, room_id, check_in, check_out, total_amount) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DatabaseConnection.getConnection()) {

            double price;

            try (PreparedStatement ps = con.prepareStatement(roomSql)) {
                ps.setInt(1, roomId);

                try (var rs = ps.executeQuery()) {
                    if (!rs.next()) {
                        System.out.println("Room is not available!");
                        return;
                    }

                    price = rs.getDouble("price_per_night");
                }
            }

            long nights = ChronoUnit.DAYS.between(checkIn, checkOut);
            double total = price * nights;

            try (PreparedStatement ps = con.prepareStatement(bookingSql)) {
                ps.setInt(1, customerId);
                ps.setInt(2, roomId);
                ps.setDate(3, Date.valueOf(checkIn));
                ps.setDate(4, Date.valueOf(checkOut));
                ps.setDouble(5, total);

                ps.executeUpdate();
            }

            String updateSql = "UPDATE Rooms SET is_available = FALSE "
                             + "WHERE room_id = ?";

            try (PreparedStatement ps = con.prepareStatement(updateSql)) {
                ps.setInt(1, roomId);
                ps.executeUpdate();
            }

            System.out.println("Room booked successfully!");
            System.out.println("Total Amount: Rs. " + total);

        } catch (SQLException e) {
            System.out.println("Booking failed!");
            e.printStackTrace();
        }
    }
    public static void viewReservations() {

    String sql = "SELECT r.reservation_id, c.customer_name, "
            + "rm.room_number, r.check_in, r.check_out, "
            + "r.total_amount, r.booking_status "
            + "FROM Reservations r "
            + "JOIN Customers c ON r.customer_id = c.customer_id "
            + "JOIN Rooms rm ON r.room_id = rm.room_id";

    try (Connection con = DatabaseConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql);
         java.sql.ResultSet rs = ps.executeQuery()) {

        System.out.println("\n--- RESERVATION DETAILS ---");

        while (rs.next()) {
            System.out.println("Reservation ID: "
                    + rs.getInt("reservation_id"));
            System.out.println("Customer: "
                    + rs.getString("customer_name"));
            System.out.println("Room Number: "
                    + rs.getInt("room_number"));
            System.out.println("Check-in: "
                    + rs.getDate("check_in"));
            System.out.println("Check-out: "
                    + rs.getDate("check_out"));
            System.out.println("Total: Rs. "
                    + rs.getDouble("total_amount"));
            System.out.println("Status: "
                    + rs.getString("booking_status"));
            System.out.println("-------------------------");
        }

    } catch (SQLException e) {
        System.out.println("Error viewing reservations!");
        e.printStackTrace();
    }
}
public static void cancelReservation(int reservationId) {

    String sql = "UPDATE Reservations SET booking_status = 'Cancelled' "
               + "WHERE reservation_id = ? AND booking_status = 'Booked'";

    try (Connection con = DatabaseConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setInt(1, reservationId);

        int result = ps.executeUpdate();

        if (result > 0) {
            System.out.println("Reservation cancelled successfully!");

            String roomSql = "UPDATE Rooms SET is_available = TRUE "
                           + "WHERE room_id = (SELECT room_id FROM Reservations "
                           + "WHERE reservation_id = ?)";

            try (PreparedStatement roomPs = con.prepareStatement(roomSql)) {
                roomPs.setInt(1, reservationId);
                roomPs.executeUpdate();
            }

        } else {
            System.out.println("Reservation not found or already cancelled!");
        }

    } catch (SQLException e) {
        System.out.println("Cancellation failed!");
        e.printStackTrace();
    }
}
public static void makePayment(int reservationId, String paymentMethod) {

    String sql = "INSERT INTO Payments "
               + "(reservation_id, amount, payment_method, payment_status) "
               + "SELECT reservation_id, total_amount, ?, 'Paid' "
               + "FROM Reservations "
               + "WHERE reservation_id = ? AND booking_status = 'Booked'";

    try (Connection con = DatabaseConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setString(1, paymentMethod);
        ps.setInt(2, reservationId);

        int result = ps.executeUpdate();

        if (result > 0) {
            System.out.println("Payment successful!");
        } else {
            System.out.println("Invalid reservation or reservation is cancelled!");
        }

    } catch (SQLException e) {
        System.out.println("Payment failed!");
        e.printStackTrace();
    }
}
public static void viewPayments() {

    String sql = "SELECT * FROM Payments";

    try (Connection con = DatabaseConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql);
         java.sql.ResultSet rs = ps.executeQuery()) {

        System.out.println("\n--- PAYMENT DETAILS ---");

        while (rs.next()) {
            System.out.println("Payment ID: "
                    + rs.getInt("payment_id"));
            System.out.println("Reservation ID: "
                    + rs.getInt("reservation_id"));
            System.out.println("Amount: Rs. "
                    + rs.getDouble("amount"));
            System.out.println("Payment Method: "
                    + rs.getString("payment_method"));
            System.out.println("Payment Status: "
                    + rs.getString("payment_status"));
            System.out.println("-------------------------");
        }

    } catch (SQLException e) {
        System.out.println("Error viewing payments!");
        e.printStackTrace();
    }
}
}
