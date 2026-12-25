
import java.time.LocalDate;

public class Booking {

    private String bookingId;
    private String customerName;
    private int roomNumber;
    private LocalDate checkIn;
    private LocalDate checkOut;
    private double totalAmount;
    private String status;

    public Booking(String bookingId, String customerName,
                   int roomNumber, LocalDate checkIn,
                   LocalDate checkOut, double totalAmount,
                   String status) {

        this.bookingId = bookingId;
        this.customerName = customerName;
        this.roomNumber = roomNumber;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.totalAmount = totalAmount;
        this.status = status;
    }

    public String getBookingId() {
        return bookingId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public LocalDate getCheckIn() {
        return checkIn;
    }

    public LocalDate getCheckOut() {
        return checkOut;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public String getStatus() {
        return status;
    }

    public void cancelBooking() {
        status = "CANCELLED";
    }

    public void displayBooking() {
        System.out.println("\n--- BOOKING DETAILS ---");
        System.out.println("Booking ID: " + bookingId);
        System.out.println("Customer Name: " + customerName);
        System.out.println("Room Number: " + roomNumber);
        System.out.println("Check-in: " + checkIn);
        System.out.println("Check-out: " + checkOut);
        System.out.println("Total Amount: Rs." + totalAmount);
        System.out.println("Status: " + status);
    }
}
