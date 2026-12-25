
import java.util.ArrayList;
import java.util.Scanner;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.time.format.DateTimeParseException;

public class Menu {

    private Scanner sc;
    private RoomManager roomManager;
    private BookingManager bookingManager;
    private Payment payment;

    public Menu(RoomManager roomManager,
                BookingManager bookingManager) {

        sc = new Scanner(System.in);
        this.roomManager = roomManager;
        this.bookingManager = bookingManager;
        payment = new Payment();
    }

    public void start() {

        int choice;

        do {
            System.out.println("\n================================");
            System.out.println(" HOTEL ROOM BOOKING SYSTEM");
            System.out.println("================================");
            System.out.println("1. View All Rooms");
            System.out.println("2. Search Available Rooms");
            System.out.println("3. Book a Room");
            System.out.println("4. Cancel Booking");
            System.out.println("5. View Booking Details");
            System.out.println("6. View All Bookings");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {

                    case 1:
                        roomManager.displayAllRooms();
                        break;

                    case 2:
                        searchRooms();
                        break;

                    case 3:
                        bookRoom();
                        break;

                    case 4:
                        cancelBooking();
                        break;

                    case 5:
                        viewBooking();
                        break;

                    case 6:
                        bookingManager.viewAllBookings();
                        break;

                    case 7:
                        System.out.println("Thank you for using our system!");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (NumberFormatException e) {
                choice = 0;
                System.out.println("Please enter a valid number!");
            }

        } while (choice != 7);
    }

    private LocalDate[] getDates() {

        try {
            System.out.print("Enter Check-in Date (YYYY-MM-DD): ");
            LocalDate checkIn = LocalDate.parse(sc.nextLine());

            System.out.print("Enter Check-out Date (YYYY-MM-DD): ");
            LocalDate checkOut = LocalDate.parse(sc.nextLine());

            if (!checkIn.isBefore(checkOut) ||
                    checkIn.isBefore(LocalDate.now())) {

                System.out.println("Invalid dates! Please enter valid future dates.");
                return null;
            }

            return new LocalDate[]{checkIn, checkOut};

        } catch (DateTimeParseException e) {
            System.out.println("Invalid date format!");
            return null;
        }
    }

    private void searchRooms() {

        System.out.println("\nRoom Categories:");
        System.out.println("1. Standard");
        System.out.println("2. Deluxe");
        System.out.println("3. Suite");
        System.out.println("4. All Categories");

        System.out.print("Select Category: ");
        String choice = sc.nextLine();

        String category;

        switch (choice) {
            case "1":
                category = "Standard";
                break;
            case "2":
                category = "Deluxe";
                break;
            case "3":
                category = "Suite";
                break;
            case "4":
                category = "All";
                break;
            default:
                System.out.println("Invalid category!");
                return;
        }

        LocalDate[] dates = getDates();

        if (dates == null) {
            return;
        }

        ArrayList<Room> available =
                bookingManager.searchAvailableRooms(
                        category, dates[0], dates[1]);

        System.out.println("\n--- AVAILABLE ROOMS ---");

        if (available.isEmpty()) {
            System.out.println("No rooms available for selected dates.");
        } else {
            for (Room room : available) {
                room.displayRoom();
                System.out.println("----------------------");
            }
        }
    }

    private void bookRoom() {

        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine().trim();

        if (name.isEmpty() || name.contains("|")) {
            System.out.println("Invalid customer name!");
            return;
        }

        System.out.println("\n1. Standard");
        System.out.println("2. Deluxe");
        System.out.println("3. Suite");

        System.out.print("Select Room Category: ");
        String choice = sc.nextLine();

        String category;

        switch (choice) {
            case "1":
                category = "Standard";
                break;
            case "2":
                category = "Deluxe";
                break;
            case "3":
                category = "Suite";
                break;
            default:
                System.out.println("Invalid category!");
                return;
        }

        LocalDate[] dates = getDates();

        if (dates == null) {
            return;
        }

        ArrayList<Room> available =
                bookingManager.searchAvailableRooms(
                        category, dates[0], dates[1]);

        if (available.isEmpty()) {
            System.out.println("No rooms available!");
            return;
        }

        System.out.println("\nAvailable Rooms:");

        for (Room room : available) {
            room.displayRoom();
            System.out.println("----------------------");
        }

        System.out.print("Enter Room Number to Book: ");

        int roomNumber;

        try {
            roomNumber = Integer.parseInt(sc.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid room number!");
            return;
        }

        Room selectedRoom = null;

        for (Room room : available) {
            if (room.getRoomNumber() == roomNumber) {
                selectedRoom = room;
                break;
            }
        }

        if (selectedRoom == null) {
            System.out.println("Selected room is not available!");
            return;
        }

        long days = ChronoUnit.DAYS.between(dates[0], dates[1]);

        double totalAmount =
                days * selectedRoom.getPricePerNight();

        System.out.println("\n--- BOOKING SUMMARY ---");
        System.out.println("Customer: " + name);
        System.out.println("Room Number: " + roomNumber);
        System.out.println("Category: " + category);
        System.out.println("Number of Nights: " + days);
        System.out.println("Total Amount: Rs." + totalAmount);

        System.out.print("Confirm Booking? (yes/no): ");

        String confirm = sc.nextLine();

        if (!confirm.equalsIgnoreCase("yes")) {
            System.out.println("Booking cancelled by user.");
            return;
        }

        String bookingId = "B" + System.currentTimeMillis();

        Booking booking = new Booking(
                bookingId,
                name,
                roomNumber,
                dates[0],
                dates[1],
                totalAmount,
                "CONFIRMED"
        );

        if (payment.makePayment(totalAmount)) {
            bookingManager.makeBooking(booking);
        }
    }

    private void cancelBooking() {

        System.out.print("Enter Booking ID: ");
        String bookingId = sc.nextLine();

        bookingManager.cancelBooking(bookingId);
    }

    private void viewBooking() {

        System.out.print("Enter Booking ID: ");
        String bookingId = sc.nextLine();

        Booking booking = bookingManager.getBooking(bookingId);

        if (booking != null) {
            booking.displayBooking();
        } else {
            System.out.println("Booking not found!");
        }
    }
}
