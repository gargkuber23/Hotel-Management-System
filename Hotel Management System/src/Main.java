import dao.*;
import model.*;
import util.DBConnection;

import java.sql.*;
import java.time.LocalDate;
import java.util.*;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try (Connection conn = DBConnection.getConnection()) {
            GuestDAO guestDAO = new GuestDAO();
            RoomDAO roomDAO = new RoomDAO();
            BookingDAO bookingDAO = new BookingDAO();

            int choice;
            do {
                System.out.println("Hotel Management System");
                System.out.println("1. Add Guest");
                System.out.println("2. View Guest");
                System.out.println("3. Add Room");
                System.out.println("4. Book Room");
                System.out.println("5. View All Available Rooms");
                System.out.println("6. View All Guests");
                System.out.println("7. Exit");
                System.out.print("Enter your choice: ");
                choice = scanner.nextInt();
                scanner.nextLine();
                System.out.println();

                switch (choice) {
                    case 1:
                        System.out.print("Enter guest name: ");
                        String name = scanner.nextLine();
                        System.out.print("Enter phone: ");
                        String phone = scanner.nextLine();
                        System.out.print("Enter email: ");
                        String email = scanner.nextLine();
                        System.out.print("Enter address: ");
                        String address = scanner.nextLine();
                        Guest guest = new Guest(0, name, phone, email, address);
                        guestDAO.addGuest(guest);
                        System.out.println("Guest added successfully.");

                        System.out.println("\nEnter 1 for Main Menu");
                        scanner.nextInt();
                        System.out.println();

                        break;

                    case 2:
                        System.out.print("Enter guest ID: ");
                        int guestId = scanner.nextInt();
                        Guest g = guestDAO.getGuest(guestId);
                        if (g != null) {
                            System.out.println("Guest Name: " + g.getName());
                        } else {
                            System.out.println("Guest not found.");
                        }

                        System.out.println("\nEnter 1 for Main Menu");
                        scanner.nextInt();
                        System.out.println();

                        break;

                    case 3:
                        System.out.print("Enter room type: ");
                        String roomType = scanner.nextLine();
                        System.out.print("Enter price per night: ");
                        double price = scanner.nextDouble();
                        Room room = new Room(0, roomType, price, true);
                        roomDAO.addRoom(room);
                        System.out.println("Room added successfully.");

                        System.out.println("\nEnter 1 for Main Menu");
                        scanner.nextInt();
                        System.out.println();

                        break;

                    case 4:
                        System.out.print("Enter guest ID: ");
                        int gId = scanner.nextInt();
                        System.out.print("Enter room ID: ");
                        int rId = scanner.nextInt();
                        System.out.print("Enter check-in date (YYYY-MM-DD): ");
                        LocalDate checkIn = LocalDate.parse(scanner.next());
                        System.out.print("Enter check-out date (YYYY-MM-DD): ");
                        LocalDate checkOut = LocalDate.parse(scanner.next());
                        double totalPrice = 500.00; // Example price calculation
                        Booking booking = new Booking(0, gId, rId, checkIn, checkOut, totalPrice);
                        bookingDAO.addBooking(booking);
                        System.out.println("Room booked successfully.");

                        System.out.println("\nEnter 1 for Main Menu");
                        scanner.nextInt();
                        System.out.println();

                        break;

                    case 5:
                        List<Room> availableRooms = roomDAO.getAllRooms();
                        System.out.println("Available Rooms:");
                        for (Room r : availableRooms) {
                            if (r.isAvailability()) {
                                System.out.println("Room ID: " + r.getRoomId() + ", Type: " + r.getRoomType() + ", Price: " + r.getPricePerNight());
                            }
                        }

                        System.out.println("\nEnter 1 for Main Menu");
                        scanner.nextInt();
                        System.out.println();
                        break;

                    case 6:
                        List<Guest> allGuests = guestDAO.getAllGuests();
                        System.out.println("All Guests:");

                        for (Guest i : allGuests) {
                            System.out.println("Guest ID: " + i.getGuestId() + ", Name: " + i.getName() + ", Phone: " + i.getPhone() + ", Email: " + i.getEmail() + ", Address: " + i.getAddress());
                        }

                        System.out.println("\nEnter 1 for Main Menu");
                        scanner.nextInt();
                        System.out.println();

                        break;

                    case 7:
                        System.out.println("Exiting...");
                        break;

                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            } while (choice != 7);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        finally {
            scanner.close();
        }
    }
}
