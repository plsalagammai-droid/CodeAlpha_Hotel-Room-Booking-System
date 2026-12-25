
import java.util.ArrayList;
import java.time.LocalDate;

public class BookingManager {

    private ArrayList<Booking> bookings;
    private RoomManager roomManager;
    private FileHandler fileHandler;

    public BookingManager(RoomManager roomManager,
                          FileHandler fileHandler) {

        this.roomManager = roomManager;
        this.fileHandler = fileHandler;

        bookings = fileHandler.loadBookings();
    }

    public ArrayList<Room> searchAvailableRooms(
            String category,
            LocalDate checkIn,
            LocalDate checkOut) {

        ArrayList<Room> availableRooms = new ArrayList<>();

        for (Room room : roomManager.getAllRooms()) {

            if (!category.equalsIgnoreCase("All") &&
                    !room.getCategory().equalsIgnoreCase(category)) {
                continue;
            }

            boolean available = true;

            for (Booking booking : bookings) {

                if (booking.getRoomNumber() == room.getRoomNumber()
                        && booking.getStatus().equals("CONFIRMED")) {

                    boolean overlap =
                            checkIn.isBefore(booking.getCheckOut())
                                    && checkOut.isAfter(booking.getCheckIn());

                    if (overlap) {
                        available = false;
                        break;
                    }
                }
            }

            if (available) {
                availableRooms.add(room);
            }
        }

        return availableRooms;
    }

    public boolean makeBooking(Booking booking) {

        for (Booking existing : bookings) {

            if (existing.getRoomNumber() == booking.getRoomNumber()
                    && existing.getStatus().equals("CONFIRMED")) {

                boolean overlap =
                        booking.getCheckIn().isBefore(existing.getCheckOut())
                                && booking.getCheckOut().isAfter(existing.getCheckIn());

                if (overlap) {
                    System.out.println("Room is already booked!");
                    return false;
                }
            }
        }

        bookings.add(booking);
        fileHandler.saveBookings(bookings);

        System.out.println("Booking Successful!");
        System.out.println("Booking ID: " + booking.getBookingId());

        return true;
    }

    public boolean cancelBooking(String bookingId) {

        for (Booking booking : bookings) {

            if (booking.getBookingId().equalsIgnoreCase(bookingId)
                    && booking.getStatus().equals("CONFIRMED")) {

                booking.cancelBooking();

                fileHandler.saveBookings(bookings);

                System.out.println("Booking Cancelled Successfully!");
                return true;
            }
        }

        System.out.println("Booking not found or already cancelled!");
        return false;
    }

    public Booking getBooking(String bookingId) {

        for (Booking booking : bookings) {

            if (booking.getBookingId().equalsIgnoreCase(bookingId)) {
                return booking;
            }
        }

        return null;
    }

    public void viewAllBookings() {

        System.out.println("\n--- ALL BOOKINGS ---");

        if (bookings.isEmpty()) {
            System.out.println("No bookings available.");
            return;
        }

        for (Booking booking : bookings) {
            booking.displayBooking();
        }
    }
}
