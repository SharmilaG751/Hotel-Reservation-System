
import java.util.Scanner;
import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== HOTEL RESERVATION SYSTEM =====");
            System.out.println("1. View All Rooms");
            System.out.println("2. Register Customer");
            System.out.println("3. Book Room");
            System.out.println("4. View Reservations");
            System.out.println("5. Cancel Reservation");
            System.out.println("6. Make Payment");
            System.out.println("7. View Payment Details");
            System.out.println("8.Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    Room.viewAllRooms();
                    break;

                case 2:
                    System.out.print("Enter customer name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter email: ");
                    String email = sc.nextLine();

                    System.out.print("Enter phone: ");
                    String phone = sc.nextLine();

                    int customerId =
                        Customer.addCustomer(name, email, phone);

                    if (customerId != -1) {
                        System.out.println("Customer ID: " + customerId);
                    }
                    break;

                case 3:
                    System.out.print("Enter Customer ID: ");
                    int cid = sc.nextInt();

                    System.out.print("Enter Room ID: ");
                    int rid = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Check-in date (YYYY-MM-DD): ");
                    LocalDate checkIn =
                        LocalDate.parse(sc.nextLine());

                    System.out.print("Enter Check-out date (YYYY-MM-DD): ");
                    LocalDate checkOut =
                        LocalDate.parse(sc.nextLine());

                    Reservation.bookRoom(cid, rid, checkIn, checkOut);
                    break;

                case 4:
                    Reservation.viewReservations();
                    break;

                case 5:
                    System.out.print("Enter Reservation ID: ");
                    int reservationId = sc.nextInt();

                    Reservation.cancelReservation(reservationId);
                    break;

                case 6:
                    System.out.print("Enter Reservation ID: ");
                    int paymentId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Payment Method (Cash/UPI/Card): ");
                    String paymentMethod = sc.nextLine();

                    Reservation.makePayment(paymentId, paymentMethod);
                    break;

                case 7:
                    Reservation.viewPayments();
                    break;

                case 8:
                    System.out.println("Thank you!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
